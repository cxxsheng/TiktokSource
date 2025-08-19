package X;

import Y.ACallableS399S0100000_12;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KV4, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KV4 {
    public static final String LIZ;
    public static final String LIZIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C1740710vI2.LIZJ()).getPath());
        sb.append("/im/download/");
        String strRelease = StringBuilderCache.release(sb);
        LIZ = strRelease;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append("downloading/");
        LIZIZ = StringBuilderCache.release(sb2);
    }

    public static boolean LIZIZ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (url.length() == 0) {
            return false;
        }
        return PlatformAbility.LIZIZ.getDownload().LIZLLL(url, LIZIZ);
    }

    public static boolean LIZJ(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        boolean zLIZ = C1900090zR6.LIZ(strRelease);
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("checkFileExists ");
        sb2.append(zLIZ);
        sb2.append(' ');
        sb2.append(strRelease);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
        return zLIZ;
    }

    public static void LIZ(C0KV9 downloadContext, C0KV7 callback) {
        String str;
        Intrinsics.checkNotNullParameter(downloadContext, "downloadContext");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String str2 = downloadContext.LIZJ;
        if (str2 == null || (str = downloadContext.LJII) == null) {
            return;
        }
        String str3 = downloadContext.LJ;
        final C0KV6 c0kv6 = new C0KV6(downloadContext, callback);
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("download getTaskId ");
        sb.append(downloadContext);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        C19586211dJ c19586211dJWith = platformAbility.getDownload().with(str2);
        c19586211dJWith.LIZIZ.savePath(LIZIZ);
        c19586211dJWith.LIZIZ.name(str);
        c19586211dJWith.LJJIJIIJI();
        c19586211dJWith.LIZIZ.mainThreadListener(new IDownloadListener() { // from class: X.0KV5
            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFirstStart(DownloadInfo downloadInfo) {
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFirstSuccess(DownloadInfo downloadInfo) {
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onPrepare(DownloadInfo downloadInfo) {
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onRetry(DownloadInfo downloadInfo, BaseException baseException) {
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onRetryDelay(DownloadInfo downloadInfo, BaseException baseException) {
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onCanceled(DownloadInfo downloadInfo) {
                IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "download onCanceled", null);
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onPause(DownloadInfo downloadInfo) {
                C0KV7 c0kv7 = c0kv6.LJII.get();
                if (c0kv7 != null) {
                    C0KV6 c0kv62 = c0kv6;
                    c0kv7.onPause(c0kv62.LIZIZ, c0kv62.LJI);
                }
                IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "download onPause", null);
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onStart(DownloadInfo downloadInfo) {
                C0KV7 c0kv7 = c0kv6.LJII.get();
                if (c0kv7 != null) {
                    C0KV6 c0kv62 = c0kv6;
                    c0kv7.LIZ(c0kv62.LIZIZ, c0kv62.LJI);
                }
                IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "download onStart", null);
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) {
                ImTask.callInBackground("IMDownloadUtils_onSuccessed", new ACallableS399S0100000_12(c0kv6, 27));
                IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "download onSuccessed", null);
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onProgress(DownloadInfo downloadInfo) {
                int downloadProcess;
                IMModuleTag iMModuleTag2 = IMModuleTag.IM_MEDIA;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("download onProgress ");
                int downloadProcess2 = 0;
                if (downloadInfo != null) {
                    downloadProcess = downloadInfo.getDownloadProcess();
                } else {
                    downloadProcess = 0;
                }
                sb2.append(downloadProcess);
                IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                C0KV7 c0kv7 = c0kv6.LJII.get();
                if (c0kv7 != null) {
                    String str4 = c0kv6.LIZIZ;
                    if (downloadInfo != null) {
                        downloadProcess2 = downloadInfo.getDownloadProcess();
                    }
                    c0kv7.LIZIZ(downloadProcess2, str4, c0kv6.LJI);
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                String message;
                C0KV7 c0kv7 = c0kv6.LJII.get();
                if (c0kv7 != null) {
                    String str4 = c0kv6.LIZIZ;
                    if (baseException != null) {
                        baseException.getMessage();
                    }
                    c0kv7.onFail(str4, c0kv6.LJI);
                }
                IMModuleTag iMModuleTag2 = IMModuleTag.IM_MEDIA;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("download onFailed msg=");
                if (baseException != null) {
                    message = baseException.getMessage();
                } else {
                    message = null;
                }
                sb2.append(message);
                IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
            }
        });
        c19586211dJWith.LIZIZ.monitorScene("im_download_origin_pic_from_im");
        if (str3 != null) {
            c19586211dJWith.LJJIIZI(str3);
        }
        int iLJIILLIIL = c19586211dJWith.LJIILLIIL();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ch-test download start taskId ");
        sb2.append(iLJIILLIIL);
        sb2.append(' ');
        sb2.append(downloadContext);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
        platformAbility.getDownload().restart(iLJIILLIIL);
    }
}
