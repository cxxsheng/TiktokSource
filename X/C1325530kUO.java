package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.socialbase.appdownloader.depend.AbsAppDownloadEventListener;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.material.VideoCutDownloadStatusChangeEvent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kUO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1325530kUO extends AbsAppDownloadEventListener implements IDownloadListener {
    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onFirstStart(DownloadInfo downloadInfo) {
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onFirstSuccess(DownloadInfo downloadInfo) {
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onRetry(DownloadInfo downloadInfo, BaseException baseException) {
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onRetryDelay(DownloadInfo downloadInfo, BaseException baseException) {
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onPrepare(DownloadInfo downloadInfo) {
        CrashlyticsWrapper.log("VideoCutDownloadManager", "onPrepare");
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onCanceled(DownloadInfo downloadInfo) {
        CrashlyticsWrapper.log("VideoCutDownloadManager", "post download canceled event");
        EventBusWrapper.post(C1325560kUR.LIZIZ(C1325540kUP.LJIIIIZZ));
        C1325660kUb.LIZIZ("com.lemon.lv");
        C1325540kUP.LJFF = false;
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onPause(DownloadInfo downloadInfo) {
        CrashlyticsWrapper.log("VideoCutDownloadManager", "post download paused event");
        EventBusWrapper.post(new VideoCutDownloadStatusChangeEvent(VideoCutDownloadStatusChangeEvent.EventType.DOWNLOAD_PAUSED, downloadInfo, null, 12));
        Function0<Unit> function0 = C1325540kUP.LJ;
        if (function0 != null) {
            function0.invoke();
        }
        C1325540kUP.LJ = null;
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onSuccessed(DownloadInfo downloadInfo) {
        CrashlyticsWrapper.log("VideoCutDownloadManager", "post download finished event");
        EventBusWrapper.post(new VideoCutDownloadStatusChangeEvent(VideoCutDownloadStatusChangeEvent.EventType.DOWNLOAD_FINISHED, downloadInfo, C1325540kUP.LJIIIIZZ, 4));
        C1325540kUP.LJFF = false;
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onProgress(DownloadInfo downloadInfo) {
        CrashlyticsWrapper.log("VideoCutDownloadManager", "post download active event");
        if (C1325660kUb.LJ("com.lemon.lv").length() > 0) {
            C1325540kUP.LIZLLL = false;
            EventBusWrapper.postSticky(C1325560kUR.LIZ(downloadInfo, C1325540kUP.LJIIIIZZ));
        }
        C1325540kUP.LJFF = true;
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onStart(DownloadInfo downloadInfo) {
        CrashlyticsWrapper.log("VideoCutDownloadManager", "post download start event");
        C1325540kUP.LIZIZ = false;
        EventBusWrapper.post(new VideoCutDownloadStatusChangeEvent(VideoCutDownloadStatusChangeEvent.EventType.DOWNLOAD_START, downloadInfo, C1325540kUP.LJIIIIZZ, 4));
        if (downloadInfo != null) {
            EventBusWrapper.post(C1325560kUR.LIZ(downloadInfo, C1325540kUP.LJIIIIZZ));
        }
        C1325540kUP.LJFF = true;
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.AbsAppDownloadEventListener, com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
    public final void onAppInstalled(final Context context, final String str) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "VideoCutDownloadManager$videoCutDownloadListener$1_onAppInstalled");
        transmitHandler.post(new Runnable() { // from class: X.0kUC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CrashlyticsWrapper.log("VideoCutDownloadManager", "post installed event");
                C1325540kUP.LIZ = false;
                EventBusWrapper.post(new VideoCutDownloadStatusChangeEvent(VideoCutDownloadStatusChangeEvent.EventType.INSTALLED, null, C1325540kUP.LJIIIIZZ, 4));
                if (context != null && Intrinsics.areEqual(str, "com.lemon.lv")) {
                    C1325540kUP.LIZIZ(context);
                }
            }
        });
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
        CrashlyticsWrapper.log("VideoCutDownloadManager", "post download failed event");
        EventBusWrapper.post(new VideoCutDownloadStatusChangeEvent(VideoCutDownloadStatusChangeEvent.EventType.DOWNLOAD_FAILED, downloadInfo, C1325540kUP.LJIIIIZZ, 4));
        C1325540kUP.LJFF = false;
    }
}
