package cn.ever.cloud.android.runtime;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.FileUtils;
import cn.ever.cloud.android.services.task.entity.PauseCancellationException;
import cn.ever.cloud.android.services.upload.UploadMedia;
import cn.ever.cloud.android.services.upload.UploadSandboxEnv;
import cn.ever.cloud.utils.DigestUtils;
import cn.ever.cloud.utils.IdGenerator;
import cn.ever.cloud.utils.LogHelper;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import java.util.concurrent.CancellationException;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SandboxManager {
    public final String cacheFolderPath;
    public final Context context;
    public final DigestHasher hasher;

    private final void cleanSandboxUploadTempFile(UploadSandboxEnv uploadSandboxEnv) {
        if (uploadSandboxEnv.getCopyToSandbox()) {
            try {
                boolean zCom_ss_android_ugc_aweme_lancet_FileLancet_delete = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(uploadSandboxEnv.getSandboxPath()));
                LogHelper logHelper = LogHelper.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("delete sandbox upload temp file? answer: ");
                sb.append(zCom_ss_android_ugc_aweme_lancet_FileLancet_delete);
                logHelper.i("SandboxManager", StringBuilderCache.release(sb));
            } catch (Exception e) {
                LogHelper logHelper2 = LogHelper.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("delete sandbox upload temp file occur err. ");
                sb2.append(e.getMessage());
                logHelper2.i("SandboxManager", StringBuilderCache.release(sb2));
            }
        }
    }

    private final void cleanOriginUploadFile(UploadMedia uploadMedia) {
        boolean z;
        LogHelper logHelper = LogHelper.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("delete origin file? answer: ");
        sb.append(uploadMedia.getDeleteOnEnd());
        logHelper.i("SandboxManager", StringBuilderCache.release(sb));
        if (uploadMedia.getDeleteOnEnd()) {
            String path = uploadMedia.getPath();
            if (path != null && path.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                try {
                    boolean zCom_ss_android_ugc_aweme_lancet_FileLancet_delete = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(uploadMedia.getPath()));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("delete file success: ");
                    sb2.append(zCom_ss_android_ugc_aweme_lancet_FileLancet_delete);
                    logHelper.i("SandboxManager", StringBuilderCache.release(sb2));
                    return;
                } catch (Exception e) {
                    LogHelper logHelper2 = LogHelper.INSTANCE;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("delete occur error: ");
                    sb3.append(e.getMessage());
                    logHelper2.e("SandboxManager", StringBuilderCache.release(sb3));
                    return;
                }
            }
            String uri = uploadMedia.getUri();
            if (uri != null && uri.length() != 0) {
                try {
                    boolean zCom_ss_android_ugc_aweme_lancet_FileLancet_delete2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(uploadMedia.getUri()));
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("delete file success: ");
                    sb4.append(zCom_ss_android_ugc_aweme_lancet_FileLancet_delete2);
                    logHelper.i("SandboxManager", StringBuilderCache.release(sb4));
                    return;
                } catch (Exception e2) {
                    LogHelper logHelper3 = LogHelper.INSTANCE;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("delete occur error: ");
                    sb5.append(e2.getMessage());
                    logHelper3.e("SandboxManager", StringBuilderCache.release(sb5));
                    return;
                }
            }
            logHelper.e("SandboxManager", "path or uri is empty, skip delete origin file");
        }
    }

    public final UploadSandboxEnv prepareUploadSandbox(UploadMedia uploadMedia) throws IOException {
        Uri uri;
        Intrinsics.checkNotNullParameter(uploadMedia, "uploadMedia");
        ContentResolver contentResolver = this.context.getContentResolver();
        long jGen = IdGenerator.INSTANCE.gen(0);
        File file = new File(this.cacheFolderPath);
        if (!file.exists()) {
            file.mkdirs();
        }
        if (file.isDirectory()) {
            String str = this.cacheFolderPath;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(jGen);
            sb.append(".temp");
            File file2 = new File(str, StringBuilderCache.release(sb));
            if (!file2.exists() || (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2) && file2.createNewFile())) {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                if (Build.VERSION.SDK_INT >= 29) {
                    String path = uploadMedia.getPath();
                    if (path != null && path.length() != 0) {
                        copyFile(new File(uploadMedia.getPath()), file2);
                    } else {
                        String uri2 = uploadMedia.getUri();
                        if (uri2 != null && (uri = Uri.parse(uri2)) != null) {
                            InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
                            if (inputStreamOpenInputStream != null) {
                                try {
                                    FileUtils.copy(inputStreamOpenInputStream, fileOutputStream);
                                    CloseableKt.closeFinally(inputStreamOpenInputStream, null);
                                } finally {
                                }
                            } else {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("open input stream failed. uri=");
                                sb2.append(uri);
                                throw new FileNotFoundException(StringBuilderCache.release(sb2));
                            }
                        } else {
                            throw new NullPointerException("UploadMedia.uri must not null in Android Q+, please use uri when import EcMedia for uriOrPath >= Android Q");
                        }
                    }
                } else {
                    String path2 = uploadMedia.getPath();
                    if (path2 != null && path2.length() != 0) {
                        copyFile(new File(uploadMedia.getPath()), file2);
                    } else {
                        throw new NullPointerException("UploadMedia.path must not null in Android Q-, please use absolutePath when import EcMedia for uriOrPath < Android Q");
                    }
                }
                try {
                    DigestHasher digestHasher = this.hasher;
                    String absolutePath = file2.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath, "uploadFile.absolutePath");
                    DigestUtils.HashResult orNull = digestHasher.hashMd5AndCrc(absolutePath).getOrNull();
                    CloseableKt.closeFinally(fileOutputStream, null);
                    if (orNull != null) {
                        String absolutePath2 = file2.getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath2, "uploadFile.absolutePath");
                        String str2 = orNull.md5;
                        Intrinsics.checkNotNullExpressionValue(str2, "hashMd5AndCrc.md5");
                        Long l = orNull.crc;
                        Intrinsics.checkNotNullExpressionValue(l, "hashMd5AndCrc.crc");
                        return new UploadSandboxEnv(absolutePath2, str2, l.longValue(), file2.length(), true);
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("calculate md5 and crc failed! path: ");
                    sb3.append(file2.getAbsolutePath());
                    throw new NullPointerException(StringBuilderCache.release(sb3));
                } finally {
                }
            } else {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("delete sandbox file failed or create sandbox file failed, ");
                sb4.append(file2.getAbsolutePath());
                throw new IllegalStateException(StringBuilderCache.release(sb4));
            }
        } else {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("cacheFolderPath must be directory path, ");
            sb5.append(this.cacheFolderPath);
            throw new IllegalArgumentException(StringBuilderCache.release(sb5));
        }
    }

    private final void copyFile(File file, File file2) throws IOException {
        if (!file2.exists()) {
            file2.createNewFile();
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileChannel channel = fileInputStream.getChannel();
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    FileChannel fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_getChannel(fileOutputStream);
                    try {
                        channel.transferTo(0L, channel.size(), fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel);
                        CloseableKt.closeFinally(fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel, null);
                        CloseableKt.closeFinally(fileOutputStream, null);
                        CloseableKt.closeFinally(channel, null);
                        CloseableKt.closeFinally(fileInputStream, null);
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        } finally {
        }
    }

    public SandboxManager(Context context, String cacheFolderPath, DigestHasher hasher) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cacheFolderPath, "cacheFolderPath");
        Intrinsics.checkNotNullParameter(hasher, "hasher");
        this.context = context;
        this.cacheFolderPath = cacheFolderPath;
        this.hasher = hasher;
    }

    public final void cleanUploadSandbox(UploadSandboxEnv env, UploadMedia media, Throwable th) {
        Intrinsics.checkNotNullParameter(env, "env");
        Intrinsics.checkNotNullParameter(media, "media");
        cleanSandboxUploadTempFile(env);
        if (th != null) {
            if (th instanceof PauseCancellationException) {
                LogHelper.INSTANCE.i("SandboxManager", "delete origin file skip by PauseCancellationException");
                return;
            }
            if (th instanceof CancellationException) {
                cleanOriginUploadFile(media);
                return;
            }
            LogHelper logHelper = LogHelper.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("delete origin file skip by occur error, ");
            sb.append(th.getMessage());
            logHelper.i("SandboxManager", StringBuilderCache.release(sb));
        }
    }
}
