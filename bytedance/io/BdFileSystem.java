package bytedance.io;

import X.C1267290iyS;
import X.C1267320iyV;
import android.content.ContentUris;
import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.os.StatFs;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.text.TextUtils;
import bytedance.util.BdFileUtils;
import bytedance.util.DtfsUtils;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes32.dex */
public class BdFileSystem {
    public static final C1267290iyS LIZ = C1267320iyV.LIZ;

    public static long LIZ(StatFs statFs) {
        if (HeliosOptimize.shouldSkip(104015, statFs)) {
            return statFs.getBlockCountLong();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(104015, statFs, objArr)) {
            return statFs.getBlockCountLong();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()J");
        extraInfo.setHashTokenValue(-1276464621);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(104015, "android/os/StatFs", "getBlockCountLong", statFs, objArr, "long", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104015, "android/os/StatFs", "getBlockCountLong", statFs, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Long) resultPreInvoke.getReturnValue()).longValue();
        }
        long blockCountLong = statFs.getBlockCountLong();
        heliosApiHook.postInvoke(104015, "android/os/StatFs", "getBlockCountLong", statFs, objArr, Long.valueOf(blockCountLong), extraInfo, true);
        return blockCountLong;
    }

    public static long LIZIZ(StatFs statFs) {
        if (HeliosOptimize.shouldSkip(104012, statFs)) {
            return statFs.getAvailableBlocksLong();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(104012, statFs, objArr)) {
            return statFs.getAvailableBlocksLong();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()J");
        extraInfo.setHashTokenValue(790620824);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(104012, "android/os/StatFs", "getAvailableBlocksLong", statFs, objArr, "long", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104012, "android/os/StatFs", "getAvailableBlocksLong", statFs, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Long) resultPreInvoke.getReturnValue()).longValue();
        }
        long availableBlocksLong = statFs.getAvailableBlocksLong();
        heliosApiHook.postInvoke(104012, "android/os/StatFs", "getAvailableBlocksLong", statFs, objArr, Long.valueOf(availableBlocksLong), extraInfo, true);
        return availableBlocksLong;
    }

    public static long LJII(Context context) {
        if (Environment.getDataDirectory() != null) {
            try {
                StatFs statFs = new StatFs(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getParent());
                return statFs.getBlockSizeLong() * LIZIZ(statFs);
            } catch (IllegalArgumentException unused) {
            }
        }
        return -1L;
    }

    public static void LJI(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            File file = (File) it.next();
            LIZ.getClass();
            if (C1267290iyS.LIZ(file).isDirectory()) {
                Iterator it2 = new ArrayList(Arrays.asList(C1267290iyS.LIZ(file).listFiles())).iterator();
                while (it2.hasNext()) {
                    File file2 = (File) it2.next();
                    LIZ.getClass();
                    C1267290iyS.LIZ(file2).delete();
                }
            }
            if (!file.isDirectory()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            } else if (file.listFiles().length == 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
        }
    }

    public static boolean isUriExists(Context context, Uri uri) {
        return BdMediaFileSystem.LJIIIZ(context, uri);
    }

    public static ParcelFileDescriptor LJIIIIZZ(Context context, Uri uri) {
        return context.getContentResolver().openFileDescriptor(uri, "r");
    }

    public static void LJ(InputStream inputStream, FileOutputStream fileOutputStream) throws IOException {
        try {
            byte[] bArr = new byte[4096];
            if (inputStream == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Failed to copy input:");
                sb.append(inputStream);
                sb.append("output:");
                sb.append(fileOutputStream);
                throw new IOException(StringBuilderCache.release(sb));
            }
            while (true) {
                int i = inputStream.read(bArr);
                if (i <= 0) {
                    fileOutputStream.flush();
                    fileOutputStream.getFD().sync();
                    return;
                }
                fileOutputStream.write(bArr, 0, i);
            }
        } finally {
            DtfsUtils.LIZ(inputStream);
            DtfsUtils.LIZIZ(fileOutputStream);
        }
    }

    public static void LJFF(InputStream inputStream, OutputStream outputStream) throws IOException {
        try {
            byte[] bArr = new byte[4096];
            if (inputStream == null || outputStream == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Failed to copy input:");
                sb.append(inputStream);
                sb.append("output:");
                sb.append(outputStream);
                throw new IOException(StringBuilderCache.release(sb));
            }
            while (true) {
                int i = inputStream.read(bArr);
                if (i <= 0) {
                    outputStream.flush();
                    return;
                }
                outputStream.write(bArr, 0, i);
            }
        } finally {
            DtfsUtils.LIZ(inputStream);
            DtfsUtils.LIZIZ(outputStream);
        }
    }

    public static void LIZLLL(File file, FileOutputStream fileOutputStream) throws Throwable {
        FileInputStream fileInputStream;
        LIZ.getClass();
        BdFile bdFileLIZ = C1267290iyS.LIZ(file);
        if (bdFileLIZ.exists()) {
            if (bdFileLIZ.length() != -1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("begin to copy from->");
                sb.append(bdFileLIZ);
                sb.append(" to->");
                sb.append(fileOutputStream.getFD());
                StringBuilderCache.release(sb);
                try {
                    byte[] bArr = new byte[4096];
                    fileInputStream = new FileInputStream(bdFileLIZ);
                    while (true) {
                        try {
                            int i = fileInputStream.read(bArr);
                            if (i < 0) {
                                fileOutputStream.flush();
                                fileOutputStream.getFD().sync();
                                DtfsUtils.LIZ(fileInputStream);
                                DtfsUtils.LIZIZ(fileOutputStream);
                                return;
                            }
                            fileOutputStream.write(bArr, 0, i);
                        } catch (Throwable th) {
                            th = th;
                            DtfsUtils.LIZ(fileInputStream);
                            DtfsUtils.LIZIZ(fileOutputStream);
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream = null;
                }
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Failed to copy from->");
                sb2.append(bdFileLIZ);
                sb2.append(" to->");
                sb2.append(fileOutputStream.getFD());
                sb2.append(" fileLen=-1");
                throw new IOException(StringBuilderCache.release(sb2));
            }
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Failed to copy from->");
            sb3.append(bdFileLIZ);
            sb3.append("to->");
            sb3.append(fileOutputStream.getFD());
            sb3.append("because of srcFile not exist");
            throw new FileNotFoundException(StringBuilderCache.release(sb3));
        }
    }

    public static InputStream getInputStream(Context context, Uri uri) {
        Uri contentUri;
        if (uri == null) {
            return null;
        }
        String scheme = uri.getScheme();
        if (!TextUtils.isEmpty(scheme) && !"file".equals(scheme)) {
            if (DocumentsContract.isDocumentUri(context, uri) && TextUtils.equals("com.android.providers.media.documents", uri.getAuthority())) {
                String[] strArrSplit = DocumentsContract.getDocumentId(uri).split(Constants.COLON_SEPARATOR);
                String str = strArrSplit[0];
                if (TextUtils.equals("image", str)) {
                    contentUri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                    if (DtfsUtils.isAndroidQOrLater()) {
                        contentUri = MediaStore.Images.Media.getContentUri("external_primary");
                    }
                } else if (TextUtils.equals(UGCMonitor.TYPE_VIDEO, str)) {
                    contentUri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                    if (DtfsUtils.isAndroidQOrLater()) {
                        contentUri = MediaStore.Video.Media.getContentUri("external_primary");
                    }
                } else if (TextUtils.equals("audio", str)) {
                    contentUri = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                    if (DtfsUtils.isAndroidQOrLater()) {
                        contentUri = MediaStore.Audio.Media.getContentUri("external_primary");
                    }
                } else {
                    contentUri = null;
                }
                if (TextUtils.isEmpty(strArrSplit[1])) {
                    return null;
                }
                return context.getContentResolver().openInputStream(ContentUris.withAppendedId(contentUri, Long.parseLong(strArrSplit[1])));
            }
            if (MiPushMessage.KEY_CONTENT.equals(scheme) && "media".equals(uri.getAuthority())) {
                return context.getContentResolver().openInputStream(uri);
            }
            String strConvertUriToPath = BdFileUtils.convertUriToPath(context, uri);
            if (TextUtils.isEmpty(strConvertUriToPath) || !new File(strConvertUriToPath).exists()) {
                return null;
            }
            return new FileInputStream(new File(strConvertUriToPath));
        }
        return new FileInputStream(uri.getPath());
    }

    public static OutputStream getOutputStream(Context context, Uri uri) {
        Uri contentUri;
        if (uri == null) {
            return null;
        }
        String scheme = uri.getScheme();
        if (!TextUtils.isEmpty(scheme) && !"file".equals(scheme)) {
            if (DocumentsContract.isDocumentUri(context, uri) && TextUtils.equals("com.android.providers.media.documents", uri.getAuthority())) {
                String[] strArrSplit = DocumentsContract.getDocumentId(uri).split(Constants.COLON_SEPARATOR);
                String str = strArrSplit[0];
                if (TextUtils.equals("image", str)) {
                    contentUri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                    if (DtfsUtils.isAndroidQOrLater()) {
                        contentUri = MediaStore.Images.Media.getContentUri("external_primary");
                    }
                } else if (TextUtils.equals(UGCMonitor.TYPE_VIDEO, str)) {
                    contentUri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                    if (DtfsUtils.isAndroidQOrLater()) {
                        contentUri = MediaStore.Video.Media.getContentUri("external_primary");
                    }
                } else if (TextUtils.equals("audio", str)) {
                    contentUri = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                    if (DtfsUtils.isAndroidQOrLater()) {
                        contentUri = MediaStore.Audio.Media.getContentUri("external_primary");
                    }
                } else {
                    contentUri = null;
                }
                if (TextUtils.isEmpty(strArrSplit[1])) {
                    return null;
                }
                return context.getContentResolver().openOutputStream(ContentUris.withAppendedId(contentUri, Long.parseLong(strArrSplit[1])));
            }
            if (MiPushMessage.KEY_CONTENT.equals(scheme) && "media".equals(uri.getAuthority())) {
                return context.getContentResolver().openOutputStream(uri);
            }
            String strConvertUriToPath = BdFileUtils.convertUriToPath(context, uri);
            if (TextUtils.isEmpty(strConvertUriToPath) || !new File(strConvertUriToPath).exists()) {
                return null;
            }
            return new FileOutputStream(new File(strConvertUriToPath));
        }
        return new FileOutputStream(uri.getPath());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.io.FileOutputStream, java.io.OutputStream] */
    public static void LIZJ(File file, File file2) throws Throwable {
        ?? r2;
        LIZ.getClass();
        BdFile bdFileLIZ = C1267290iyS.LIZ(file);
        BdFile bdFileLIZ2 = C1267290iyS.LIZ(file2);
        if (bdFileLIZ.exists()) {
            if (!bdFileLIZ.getCanonicalPath().equals(bdFileLIZ2.getCanonicalPath())) {
                if (bdFileLIZ2.getParentFile() != null && !bdFileLIZ2.getParentFile().exists() && !bdFileLIZ2.getParentFile().mkdirs()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Failed to copy from->");
                    sb.append(bdFileLIZ);
                    sb.append(" to->");
                    sb.append(bdFileLIZ2);
                    sb.append(" because of dest parent mkdir failed");
                    throw new IOException(StringBuilderCache.release(sb));
                }
                if (bdFileLIZ2.exists() && !bdFileLIZ2.canWrite()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Failed to copy from->");
                    sb2.append(bdFileLIZ);
                    sb2.append(" to->");
                    sb2.append(bdFileLIZ2);
                    sb2.append("because of destFile cant write!");
                    throw new IOException(StringBuilderCache.release(sb2));
                }
                if (bdFileLIZ.length() != -1) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("begin to copy from->");
                    sb3.append(bdFileLIZ);
                    sb3.append(" to->");
                    sb3.append(bdFileLIZ2);
                    StringBuilderCache.release(sb3);
                    FileInputStream fileInputStream = null;
                    try {
                        byte[] bArr = new byte[4096];
                        FileInputStream fileInputStream2 = new FileInputStream(bdFileLIZ);
                        try {
                            ?? fileOutputStream = new FileOutputStream(bdFileLIZ2);
                            while (true) {
                                try {
                                    int i = fileInputStream2.read(bArr);
                                    if (i < 0) {
                                        break;
                                    } else {
                                        fileOutputStream.write(bArr, 0, i);
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    fileInputStream = fileOutputStream;
                                    r2 = fileInputStream;
                                    fileInputStream = fileInputStream2;
                                    DtfsUtils.LIZ(fileInputStream);
                                    DtfsUtils.LIZIZ(r2);
                                    throw th;
                                }
                            }
                            fileOutputStream.flush();
                            fileOutputStream.getFD().sync();
                            DtfsUtils.LIZ(fileInputStream2);
                            DtfsUtils.LIZIZ(fileOutputStream);
                            if (bdFileLIZ.length() == bdFileLIZ2.length()) {
                                bdFileLIZ2.setLastModified(bdFileLIZ.lastModified());
                                return;
                            }
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("Failed to copy full contents from->");
                            sb4.append(bdFileLIZ);
                            sb4.append(" to->");
                            sb4.append(bdFileLIZ2);
                            throw new IOException(StringBuilderCache.release(sb4));
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        r2 = 0;
                    }
                } else {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("Failed to copy from->");
                    sb5.append(bdFileLIZ);
                    sb5.append(" to->");
                    sb5.append(bdFileLIZ2);
                    sb5.append(" fileLen=-1");
                    throw new IOException(StringBuilderCache.release(sb5));
                }
            } else {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("Failed to copy same path from->");
                sb6.append(bdFileLIZ);
                sb6.append(" to->");
                sb6.append(bdFileLIZ2);
                throw new IOException(StringBuilderCache.release(sb6));
            }
        } else {
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("Failed to copy from->");
            sb7.append(bdFileLIZ);
            sb7.append("to->");
            sb7.append(bdFileLIZ2);
            sb7.append("because of srcFile not exist");
            throw new FileNotFoundException(StringBuilderCache.release(sb7));
        }
    }
}
