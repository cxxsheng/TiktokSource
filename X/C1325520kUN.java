package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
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
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kUN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1325520kUN extends AbsAppDownloadEventListener implements IDownloadListener {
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

    public final void LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onIdle: ");
        String str = C1325550kUQ.LIZ;
        String str2 = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currPkgName");
            str = null;
        }
        sb.append(str);
        CrashlyticsWrapper.log("VegaDownloadManager", StringBuilderCache.release(sb));
        Map<String, Boolean> map = C1325550kUQ.LIZLLL;
        String str3 = C1325550kUQ.LIZ;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currPkgName");
        } else {
            str2 = str3;
        }
        map.put(str2, Boolean.FALSE);
        EventBusWrapper.postUseMainThread(C1325560kUR.LIZIZ(C1325550kUQ.LJII));
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onPrepare(DownloadInfo downloadInfo) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPrepare: ");
        String str = C1325550kUQ.LIZ;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currPkgName");
            str = null;
        }
        sb.append(str);
        CrashlyticsWrapper.log("VegaDownloadManager", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onPause(DownloadInfo downloadInfo) {
        CrashlyticsWrapper.log("VegaDownloadManager", "post download paused event");
        EventBusWrapper.postUseMainThread(new VideoCutDownloadStatusChangeEvent(VideoCutDownloadStatusChangeEvent.EventType.DOWNLOAD_PAUSED, downloadInfo, null, 12));
        Map<String, Function0<Unit>> map = C1325550kUQ.LJFF;
        String str = C1325550kUQ.LIZ;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currPkgName");
            str = null;
        }
        Function0 function0 = (Function0) ((LinkedHashMap) map).get(str);
        if (function0 != null) {
            function0.invoke();
        }
        String str2 = C1325550kUQ.LIZ;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currPkgName");
            str2 = null;
        }
        map.put(str2, null);
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onSuccessed(DownloadInfo downloadInfo) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("post download finished event: ");
        String str = C1325550kUQ.LIZ;
        String str2 = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currPkgName");
            str = null;
        }
        sb.append(str);
        CrashlyticsWrapper.log("VegaDownloadManager", StringBuilderCache.release(sb));
        EventBusWrapper.postUseMainThread(new VideoCutDownloadStatusChangeEvent(VideoCutDownloadStatusChangeEvent.EventType.DOWNLOAD_FINISHED, downloadInfo, C1325550kUQ.LJII, 4));
        Map<String, Boolean> map = C1325550kUQ.LJI;
        String str3 = C1325550kUQ.LIZ;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currPkgName");
        } else {
            str2 = str3;
        }
        map.put(str2, Boolean.FALSE);
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onCanceled(DownloadInfo downloadInfo) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("post download canceled event: ");
        String str = C1325550kUQ.LIZ;
        String str2 = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currPkgName");
            str = null;
        }
        sb.append(str);
        CrashlyticsWrapper.log("VegaDownloadManager", StringBuilderCache.release(sb));
        EventBusWrapper.postUseMainThread(C1325560kUR.LIZIZ(C1325550kUQ.LJII));
        String str3 = C1325550kUQ.LIZ;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currPkgName");
            str3 = null;
        }
        C1325660kUb.LIZIZ(str3);
        Map<String, Boolean> map = C1325550kUQ.LJI;
        String str4 = C1325550kUQ.LIZ;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currPkgName");
        } else {
            str2 = str4;
        }
        map.put(str2, Boolean.FALSE);
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onProgress(DownloadInfo downloadInfo) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("post download active event: ");
        String str = C1325550kUQ.LIZ;
        String str2 = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currPkgName");
            str = null;
        }
        sb.append(str);
        CrashlyticsWrapper.log("VegaDownloadManager", StringBuilderCache.release(sb));
        String str3 = C1325550kUQ.LIZ;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currPkgName");
            str3 = null;
        }
        if (C1325660kUb.LJ(str3).length() > 0) {
            Map<String, Boolean> map = C1325550kUQ.LJ;
            String str4 = C1325550kUQ.LIZ;
            if (str4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currPkgName");
                str4 = null;
            }
            map.put(str4, Boolean.FALSE);
            EventBusWrapper.postSticky(C1325560kUR.LIZ(downloadInfo, C1325550kUQ.LJII));
        }
        Map<String, Boolean> map2 = C1325550kUQ.LJI;
        String str5 = C1325550kUQ.LIZ;
        if (str5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currPkgName");
        } else {
            str2 = str5;
        }
        map2.put(str2, Boolean.TRUE);
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onStart(DownloadInfo downloadInfo) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("post download start event: ");
        String str = C1325550kUQ.LIZ;
        String str2 = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currPkgName");
            str = null;
        }
        sb.append(str);
        CrashlyticsWrapper.log("VegaDownloadManager", StringBuilderCache.release(sb));
        Map<String, Boolean> map = C1325550kUQ.LIZJ;
        String str3 = C1325550kUQ.LIZ;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currPkgName");
            str3 = null;
        }
        map.put(str3, Boolean.FALSE);
        EventBusWrapper.postUseMainThread(new VideoCutDownloadStatusChangeEvent(VideoCutDownloadStatusChangeEvent.EventType.DOWNLOAD_START, downloadInfo, C1325550kUQ.LJII, 4));
        if (downloadInfo != null) {
            EventBusWrapper.postUseMainThread(C1325560kUR.LIZ(downloadInfo, C1325550kUQ.LJII));
        }
        Map<String, Boolean> map2 = C1325550kUQ.LJI;
        String str4 = C1325550kUQ.LIZ;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currPkgName");
        } else {
            str2 = str4;
        }
        map2.put(str2, Boolean.TRUE);
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.AbsAppDownloadEventListener, com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
    public final void onAppInstalled(final Context context, final String pkgName) {
        Intrinsics.checkNotNullParameter(pkgName, "pkgName");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "VegaDownloadManager$vegaDownloadListener$1_onAppInstalled");
        transmitHandler.post(new Runnable() { // from class: X.0kUM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("post installed event: ");
                sb.append(pkgName);
                CrashlyticsWrapper.log("VegaDownloadManager", StringBuilderCache.release(sb));
                C1325550kUQ.LIZIZ.put(pkgName, Boolean.FALSE);
                EventBusWrapper.postUseMainThread(new VideoCutDownloadStatusChangeEvent(VideoCutDownloadStatusChangeEvent.EventType.INSTALLED, null, C1325550kUQ.LJII, 4));
                Context context2 = context;
                if (context2 != null) {
                    C1325550kUQ.LIZ(context2, pkgName);
                }
            }
        });
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("post download failed event: ");
        String str = C1325550kUQ.LIZ;
        String str2 = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currPkgName");
            str = null;
        }
        sb.append(str);
        CrashlyticsWrapper.log("VegaDownloadManager", StringBuilderCache.release(sb));
        EventBusWrapper.postUseMainThread(new VideoCutDownloadStatusChangeEvent(VideoCutDownloadStatusChangeEvent.EventType.DOWNLOAD_FAILED, downloadInfo, C1325550kUQ.LJII, 4));
        Map<String, Boolean> map = C1325550kUQ.LJI;
        String str3 = C1325550kUQ.LIZ;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currPkgName");
        } else {
            str2 = str3;
        }
        map.put(str2, Boolean.FALSE);
    }
}
