package X;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.cloudgame.CGDownloadMediaType;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.gamecp.cloudgame_impl.utils.FileUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.122c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197323122c {
    public final String LIZ;
    public final CGDownloadMediaType LIZIZ;
    public final TokenCert LIZJ;
    public Integer LIZLLL;
    public volatile boolean LJ;
    public InterfaceC197322122b LJFF;

    public final void LIZJ() {
        String str;
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(HostProxy.getHostService().getHostContext().getAppContext());
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir == null) {
            LIZIZ(2, "savePath is null", null);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(UUID.randomUUID());
        int i = C0PIC.LIZ[this.LIZIZ.ordinal()];
        if (i != 1) {
            if (i == 2) {
                str = ".jpg";
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            str = ".mp4";
        }
        sb.append(str);
        final String strRelease = StringBuilderCache.release(sb);
        InterfaceC197322122b interfaceC197322122b = this.LJFF;
        if (interfaceC197322122b != null) {
            interfaceC197322122b.LIZ();
        }
        DownloadTask downloadTaskWith = BaseDownloader.with(C826900WPd.LIZLLL());
        downloadTaskWith.url(this.LIZ);
        downloadTaskWith.monitorScene("game_xplay_save_video_to_album");
        downloadTaskWith.name(strRelease);
        downloadTaskWith.savePath(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getAbsolutePath());
        downloadTaskWith.retryCount(3);
        downloadTaskWith.mainThreadListener(new AbsDownloadListener() { // from class: X.122a
            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onProgress(DownloadInfo downloadInfo) {
                int curBytes;
                super.onProgress(downloadInfo);
                if (downloadInfo == null) {
                    return;
                }
                if (downloadInfo.getTotalBytes() <= 0) {
                    curBytes = 0;
                } else {
                    curBytes = (int) ((downloadInfo.getCurBytes() / downloadInfo.getTotalBytes()) * 100);
                }
                float totalBytes = (downloadInfo.getTotalBytes() - downloadInfo.getCurBytes()) / 1048576.0f;
                InterfaceC197322122b interfaceC197322122b2 = this.a.LJFF;
                if (interfaceC197322122b2 != null) {
                    interfaceC197322122b2.onProgress(curBytes, totalBytes);
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) {
                super.onSuccessed(downloadInfo);
                this.a.LJ = true;
                final C197323122c c197323122c = this.a;
                final String str2 = strRelease;
                if (downloadInfo == null) {
                    c197323122c.LIZIZ(2, "has save to cache, but entity is null", null);
                    return;
                }
                c197323122c.getClass();
                final String targetFilePath = downloadInfo.getTargetFilePath();
                try {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("copyFromCacheToAlbum, fileName=");
                    sb2.append(str2);
                    sb2.append(", sourceFilePath=");
                    sb2.append(downloadInfo.getSavePath());
                    sb2.append('/');
                    sb2.append(downloadInfo.getName());
                    C197347123a.LIZLLL("DownloadMediaTask", StringBuilderCache.release(sb2));
                    final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    TTExecutors.getNormalExecutor().submit(new Runnable() { // from class: X.122Z
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Finally extract failed */
                        /* JADX WARN: Type inference failed for: r0v24, types: [T, android.os.ParcelFileDescriptor] */
                        @Override // java.lang.Runnable
                        public final void run() {
                            Throwable thM1869exceptionOrNullimpl;
                            StringBuilder sb3;
                            Uri uriLIZ;
                            Object objCreateFailure = null;
                            try {
                                uriLIZ = c197323122c.LIZ(str2);
                            } catch (Throwable th) {
                                try {
                                    CatcherTrace.reportThrowable(th, "c.b.g.cl.ut.DownloadMediaTask$copyFromCacheToAlbum$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                    c197323122c.LIZIZ(3, "video copy err, e=" + th.getMessage(), targetFilePath);
                                    try {
                                        ParcelFileDescriptor parcelFileDescriptor = objectRef.element;
                                        if (parcelFileDescriptor != null) {
                                            parcelFileDescriptor.close();
                                            objCreateFailure = Unit.INSTANCE;
                                        }
                                        Result.m1866constructorimpl(objCreateFailure);
                                    } catch (Throwable th2) {
                                        CatcherTrace.reportThrowable(th2, "c.b.g.cl.ut.DownloadMediaTask$copyFromCacheToAlbum$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                        objCreateFailure = ResultKt.createFailure(th2);
                                        Result.m1866constructorimpl(objCreateFailure);
                                    }
                                    thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                                    if (thM1869exceptionOrNullimpl != null) {
                                        sb3 = new StringBuilder("descriptor close err, e=");
                                    } else {
                                        return;
                                    }
                                } catch (Throwable th3) {
                                    try {
                                        ParcelFileDescriptor parcelFileDescriptor2 = objectRef.element;
                                        if (parcelFileDescriptor2 != null) {
                                            parcelFileDescriptor2.close();
                                            objCreateFailure = Unit.INSTANCE;
                                        }
                                        Result.m1866constructorimpl(objCreateFailure);
                                    } catch (Throwable th4) {
                                        CatcherTrace.reportThrowable(th4, "c.b.g.cl.ut.DownloadMediaTask$copyFromCacheToAlbum$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                        objCreateFailure = ResultKt.createFailure(th4);
                                        Result.m1866constructorimpl(objCreateFailure);
                                    }
                                    Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(objCreateFailure);
                                    if (thM1869exceptionOrNullimpl2 != null) {
                                        C197347123a.LIZ("DownloadMediaTask", "descriptor close err, e=" + thM1869exceptionOrNullimpl2.getMessage());
                                        throw th3;
                                    }
                                    throw th3;
                                }
                            }
                            if (uriLIZ == null) {
                                c197323122c.LIZIZ(2, "mediaUri is null", targetFilePath);
                                try {
                                    ParcelFileDescriptor parcelFileDescriptor3 = objectRef.element;
                                    if (parcelFileDescriptor3 != null) {
                                        parcelFileDescriptor3.close();
                                        objCreateFailure = Unit.INSTANCE;
                                    }
                                    Result.m1866constructorimpl(objCreateFailure);
                                } catch (Throwable th5) {
                                    CatcherTrace.reportThrowable(th5, "c.b.g.cl.ut.DownloadMediaTask$copyFromCacheToAlbum$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                    objCreateFailure = ResultKt.createFailure(th5);
                                    Result.m1866constructorimpl(objCreateFailure);
                                }
                                Throwable thM1869exceptionOrNullimpl3 = Result.m1869exceptionOrNullimpl(objCreateFailure);
                                if (thM1869exceptionOrNullimpl3 != null) {
                                    C197347123a.LIZ("DownloadMediaTask", "descriptor close err, e=" + thM1869exceptionOrNullimpl3.getMessage());
                                    return;
                                }
                                return;
                            }
                            Ref.ObjectRef<ParcelFileDescriptor> objectRef2 = objectRef;
                            c197323122c.getClass();
                            objectRef2.element = HostProxy.getHostService().getHostContext().getAppContext().getContentResolver().openFileDescriptor(uriLIZ, "w");
                            ParcelFileDescriptor parcelFileDescriptor4 = objectRef.element;
                            if (parcelFileDescriptor4 == null) {
                                c197323122c.LIZIZ(2, "openFileDescriptor, parcel descriptor is null", targetFilePath);
                                try {
                                    ParcelFileDescriptor parcelFileDescriptor5 = objectRef.element;
                                    if (parcelFileDescriptor5 != null) {
                                        parcelFileDescriptor5.close();
                                        objCreateFailure = Unit.INSTANCE;
                                    }
                                    Result.m1866constructorimpl(objCreateFailure);
                                } catch (Throwable th6) {
                                    CatcherTrace.reportThrowable(th6, "c.b.g.cl.ut.DownloadMediaTask$copyFromCacheToAlbum$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                    objCreateFailure = ResultKt.createFailure(th6);
                                    Result.m1866constructorimpl(objCreateFailure);
                                }
                                Throwable thM1869exceptionOrNullimpl4 = Result.m1869exceptionOrNullimpl(objCreateFailure);
                                if (thM1869exceptionOrNullimpl4 != null) {
                                    C197347123a.LIZ("DownloadMediaTask", "descriptor close err, e=" + thM1869exceptionOrNullimpl4.getMessage());
                                    return;
                                }
                                return;
                            }
                            FileDescriptor fileDescriptor = parcelFileDescriptor4.getFileDescriptor();
                            if (fileDescriptor == null) {
                                c197323122c.LIZIZ(2, "openFileDescriptor, file descriptor is null", targetFilePath);
                                try {
                                    ParcelFileDescriptor parcelFileDescriptor6 = objectRef.element;
                                    if (parcelFileDescriptor6 != null) {
                                        parcelFileDescriptor6.close();
                                        objCreateFailure = Unit.INSTANCE;
                                    }
                                    Result.m1866constructorimpl(objCreateFailure);
                                } catch (Throwable th7) {
                                    CatcherTrace.reportThrowable(th7, "c.b.g.cl.ut.DownloadMediaTask$copyFromCacheToAlbum$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                    objCreateFailure = ResultKt.createFailure(th7);
                                    Result.m1866constructorimpl(objCreateFailure);
                                }
                                Throwable thM1869exceptionOrNullimpl5 = Result.m1869exceptionOrNullimpl(objCreateFailure);
                                if (thM1869exceptionOrNullimpl5 != null) {
                                    C197347123a.LIZ("DownloadMediaTask", "descriptor close err, e=" + thM1869exceptionOrNullimpl5.getMessage());
                                    return;
                                }
                                return;
                            }
                            FileInputStream fileInputStream = new FileInputStream(targetFilePath);
                            FileOutputStream fileOutputStream = new FileOutputStream(fileDescriptor);
                            C197347123a.LIZLLL("DownloadMediaTask", "copy from " + fileInputStream + " to " + fileOutputStream);
                            if (FileUtils.LIZ(fileInputStream, fileOutputStream)) {
                                c197323122c.getClass();
                                if (Build.VERSION.SDK_INT <= 28) {
                                    Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
                                    intent.setData(uriLIZ);
                                    HostProxy.getHostService().getHostContext().getAppContext().sendBroadcast(intent);
                                }
                                C197323122c c197323122c2 = c197323122c;
                                String str3 = targetFilePath;
                                c197323122c2.getClass();
                                FileUtils.LIZIZ(str3);
                                InterfaceC197322122b interfaceC197322122b2 = c197323122c2.LJFF;
                                if (interfaceC197322122b2 != null) {
                                    interfaceC197322122b2.onSuccess();
                                }
                            } else {
                                c197323122c.LIZIZ(3, "video copy fail", targetFilePath);
                            }
                            try {
                                ParcelFileDescriptor parcelFileDescriptor7 = objectRef.element;
                                if (parcelFileDescriptor7 != null) {
                                    parcelFileDescriptor7.close();
                                    objCreateFailure = Unit.INSTANCE;
                                }
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th8) {
                                CatcherTrace.reportThrowable(th8, "c.b.g.cl.ut.DownloadMediaTask$copyFromCacheToAlbum$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th8);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                            if (thM1869exceptionOrNullimpl != null) {
                                sb3 = new StringBuilder("descriptor close err, e=");
                                sb3.append(thM1869exceptionOrNullimpl.getMessage());
                                C197347123a.LIZ("DownloadMediaTask", sb3.toString());
                            }
                        }
                    });
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.g.cl.ut.DownloadMediaTask", "copyFromCacheToAlbum", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("cache to album err, e=");
                    sb3.append(th.getMessage());
                    c197323122c.LIZIZ(2, StringBuilderCache.release(sb3), targetFilePath);
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                String message;
                super.onFailed(downloadInfo, baseException);
                C197323122c c197323122c = this.a;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("download failed, e=");
                if (baseException != null) {
                    message = baseException.getMessage();
                } else {
                    message = null;
                }
                sb2.append(message);
                c197323122c.LIZIZ(3, StringBuilderCache.release(sb2), null);
            }
        });
        this.LIZLLL = Integer.valueOf(downloadTaskWith.download());
    }

    public final void LIZLLL(FragmentActivity fragmentActivity) {
        boolean z;
        String str;
        if (fragmentActivity == null) {
            LIZIZ(2, "activity is null", null);
            return;
        }
        if (Build.VERSION.SDK_INT <= 28) {
            z = true;
        } else {
            z = false;
        }
        if (z && !C197308121n.LIZJ(fragmentActivity, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            final ALambdaS870S0100000_39 aLambdaS870S0100000_39 = new ALambdaS870S0100000_39(this, 355);
            final ALambdaS870S0100000_39 aLambdaS870S0100000_392 = new ALambdaS870S0100000_39(this, 356);
            int i = C0PIC.LIZ[this.LIZIZ.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    str = "你还没有开启存储权限，开启后即可保存图片";
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                str = "你还没有开启存储权限，开启后即可下载录像";
            }
            C837280WmB c837280WmB = new C837280WmB("开启存储权限", str, "继续", "以后再说");
            TokenCert tokenCert = C828650WVw.LIZ;
            C19717611yV c19717611yV = new C19717611yV(fragmentActivity);
            c19717611yV.LIZJ = c837280WmB;
            c19717611yV.LIZ(new InterfaceC2273531Ds4() { // from class: X.0Ud4
                @Override // X.InterfaceC2273531Ds4
                public final void LIZ(String... permissions) {
                    Intrinsics.checkNotNullParameter(permissions, "permissions");
                    aLambdaS870S0100000_392.invoke();
                }

                @Override // X.InterfaceC2273531Ds4
                public final void LIZJ(String... permissions) {
                    Intrinsics.checkNotNullParameter(permissions, "permissions");
                    aLambdaS870S0100000_39.invoke();
                }
            }, this.LIZJ, "android.permission.WRITE_EXTERNAL_STORAGE");
            return;
        }
        LIZJ();
    }

    public final Uri LIZ(String str) {
        C0PMF c0pmfLIZJ;
        if (Build.VERSION.SDK_INT >= 29) {
            InterfaceC197469127s interfaceC197469127sLLIILII = HostProxy.getHostService().getCloudGameService().LLIILII();
            if (interfaceC197469127sLLIILII != null && (c0pmfLIZJ = interfaceC197469127sLLIILII.LIZJ()) != null) {
                return c0pmfLIZJ.LIZ(this.LIZIZ, str);
            }
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath());
        sb.append('/');
        sb.append(Environment.DIRECTORY_DCIM);
        String strRelease = StringBuilderCache.release(sb);
        File file = new File(strRelease);
        if (!file.exists()) {
            file.mkdirs();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append('/');
        sb2.append(str);
        Uri uriFromFile = Uri.fromFile(new File(StringBuilderCache.release(sb2)));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("createUri: destName=");
        sb3.append(str);
        sb3.append(", destPath=");
        sb3.append(strRelease);
        sb3.append('/');
        sb3.append(str);
        C197347123a.LIZLLL("DownloadMediaTask", StringBuilderCache.release(sb3));
        return uriFromFile;
    }

    public final void LIZIZ(int i, String str, String str2) {
        FileUtils.LIZIZ(str2);
        InterfaceC197322122b interfaceC197322122b = this.LJFF;
        if (interfaceC197322122b != null) {
            interfaceC197322122b.onFail(i, str);
        }
    }

    public C197323122c(String url, CGDownloadMediaType mediaType, TokenCert cert) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(cert, "cert");
        this.LIZ = url;
        this.LIZIZ = mediaType;
        this.LIZJ = cert;
    }
}
