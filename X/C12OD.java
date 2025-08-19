package X;

import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.download.LunaAPKDownloadStatus;
import com.ss.android.ugc.aweme.dsp.download.interceptor.LowSpeedDownloadInterceptor;
import com.ss.android.ugc.aweme.dsp.luna.BaseTaskBuilder;
import com.ss.android.ugc.aweme.dsp.luna.LunaApkInfo;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.12OD, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12OD implements IDownloadListener {
    public final long a = System.currentTimeMillis();
    public final /* synthetic */ BaseTaskBuilder b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ LunaApkInfo e;

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onCanceled(DownloadInfo downloadInfo) {
        IDownloadListener iDownloadListenerLIZIZ = this.b.LIZIZ();
        if (iDownloadListenerLIZIZ != null) {
            iDownloadListenerLIZIZ.onCanceled(downloadInfo);
        }
        C12OC.LJI(LunaAPKDownloadStatus.Canceled, downloadInfo, this.e, Long.valueOf(System.currentTimeMillis() - this.a), null, null, this.b.LJ);
        Iterator<Map.Entry<Object, C12OM>> it = this.b.LIZLLL.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().onCanceled(downloadInfo);
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onFirstStart(DownloadInfo downloadInfo) {
        IDownloadListener iDownloadListenerLIZIZ = this.b.LIZIZ();
        if (iDownloadListenerLIZIZ != null) {
            iDownloadListenerLIZIZ.onFirstStart(downloadInfo);
        }
        if (!this.c && !this.d) {
            C12OC.LJI(LunaAPKDownloadStatus.FirstStart, downloadInfo, this.e, Long.valueOf(System.currentTimeMillis() - this.a), null, null, this.b.LJ);
        }
        Iterator<Map.Entry<Object, C12OM>> it = this.b.LIZLLL.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().onFirstStart(downloadInfo);
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onFirstSuccess(DownloadInfo downloadInfo) {
        IDownloadListener iDownloadListenerLIZIZ = this.b.LIZIZ();
        if (iDownloadListenerLIZIZ != null) {
            iDownloadListenerLIZIZ.onFirstSuccess(downloadInfo);
        }
        if (!this.d) {
            C12OC.LJI(LunaAPKDownloadStatus.FirstSuccess, downloadInfo, this.e, Long.valueOf(System.currentTimeMillis() - this.a), null, null, this.b.LJ);
        }
        Iterator<Map.Entry<Object, C12OM>> it = this.b.LIZLLL.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().onFirstSuccess(downloadInfo);
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onPause(DownloadInfo downloadInfo) {
        if (this.b.LIZJ(-2, downloadInfo)) {
            return;
        }
        IDownloadListener iDownloadListenerLIZIZ = this.b.LIZIZ();
        if (iDownloadListenerLIZIZ != null) {
            iDownloadListenerLIZIZ.onPause(downloadInfo);
        }
        C12OC.LJI(LunaAPKDownloadStatus.Pause, downloadInfo, this.e, Long.valueOf(System.currentTimeMillis() - this.a), null, null, this.b.LJ);
        Iterator<Map.Entry<Object, C12OM>> it = this.b.LIZLLL.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().onPause(downloadInfo);
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onPrepare(DownloadInfo downloadInfo) {
        IDownloadListener iDownloadListenerLIZIZ = this.b.LIZIZ();
        if (iDownloadListenerLIZIZ != null) {
            iDownloadListenerLIZIZ.onPrepare(downloadInfo);
        }
        if (!this.c && !this.d) {
            C12OC.LJI(LunaAPKDownloadStatus.Prepare, downloadInfo, this.e, Long.valueOf(System.currentTimeMillis() - this.a), null, null, this.b.LJ);
        }
        Iterator<Map.Entry<Object, C12OM>> it = this.b.LIZLLL.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().onPrepare(downloadInfo);
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onProgress(DownloadInfo downloadInfo) {
        Integer numValueOf;
        if (this.b.LIZJ(4, downloadInfo)) {
            return;
        }
        IDownloadListener iDownloadListenerLIZIZ = this.b.LIZIZ();
        if (iDownloadListenerLIZIZ != null) {
            iDownloadListenerLIZIZ.onProgress(downloadInfo);
        }
        if (!this.d) {
            LunaAPKDownloadStatus lunaAPKDownloadStatus = LunaAPKDownloadStatus.Progress;
            LunaApkInfo lunaApkInfo = this.e;
            Long lValueOf = Long.valueOf(System.currentTimeMillis() - this.a);
            LowSpeedDownloadInterceptor lowSpeedDownloadInterceptor = (LowSpeedDownloadInterceptor) this.b.LJIIIIZZ.getValue();
            if (lowSpeedDownloadInterceptor != null) {
                numValueOf = Integer.valueOf(lowSpeedDownloadInterceptor.LJFF);
            } else {
                numValueOf = null;
            }
            C12OC.LJI(lunaAPKDownloadStatus, downloadInfo, lunaApkInfo, lValueOf, null, numValueOf, this.b.LJ);
        }
        Iterator<Map.Entry<Object, C12OM>> it = this.b.LIZLLL.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().onProgress(downloadInfo);
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onStart(DownloadInfo downloadInfo) {
        if (this.b.LIZJ(2, downloadInfo)) {
            return;
        }
        IDownloadListener iDownloadListenerLIZIZ = this.b.LIZIZ();
        if (iDownloadListenerLIZIZ != null) {
            iDownloadListenerLIZIZ.onStart(downloadInfo);
        }
        if (!this.c && !this.d) {
            C12OC.LJI(LunaAPKDownloadStatus.Start, downloadInfo, this.e, Long.valueOf(System.currentTimeMillis() - this.a), null, null, this.b.LJ);
        }
        Iterator<Map.Entry<Object, C12OM>> it = this.b.LIZLLL.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().onStart(downloadInfo);
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onSuccessed(DownloadInfo downloadInfo) {
        IDownloadListener iDownloadListenerLIZIZ = this.b.LIZIZ();
        if (iDownloadListenerLIZIZ != null) {
            iDownloadListenerLIZIZ.onSuccessed(downloadInfo);
        }
        if (!this.d) {
            C12OC.LJI(LunaAPKDownloadStatus.Success, downloadInfo, this.e, Long.valueOf(System.currentTimeMillis() - this.a), null, null, this.b.LJ);
        }
        Iterator<Map.Entry<Object, C12OM>> it = this.b.LIZLLL.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().onSuccessed(downloadInfo);
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onRetry(DownloadInfo downloadInfo, BaseException baseException) {
        IDownloadListener iDownloadListenerLIZIZ = this.b.LIZIZ();
        if (iDownloadListenerLIZIZ != null) {
            iDownloadListenerLIZIZ.onRetry(downloadInfo, baseException);
        }
        C12OC.LJI(LunaAPKDownloadStatus.Retry, downloadInfo, this.e, Long.valueOf(System.currentTimeMillis() - this.a), baseException, null, this.b.LJ);
        Iterator<Map.Entry<Object, C12OM>> it = this.b.LIZLLL.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().onRetry(downloadInfo, baseException);
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onRetryDelay(DownloadInfo downloadInfo, BaseException baseException) {
        IDownloadListener iDownloadListenerLIZIZ = this.b.LIZIZ();
        if (iDownloadListenerLIZIZ != null) {
            iDownloadListenerLIZIZ.onRetryDelay(downloadInfo, baseException);
        }
        C12OC.LJI(LunaAPKDownloadStatus.RetryDelay, downloadInfo, this.e, Long.valueOf(System.currentTimeMillis() - this.a), baseException, null, this.b.LJ);
        Iterator<Map.Entry<Object, C12OM>> it = this.b.LIZLLL.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().onRetryDelay(downloadInfo, baseException);
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
        String strValueOf;
        IDownloadListener iDownloadListenerLIZIZ = this.b.LIZIZ();
        if (iDownloadListenerLIZIZ != null) {
            iDownloadListenerLIZIZ.onFailed(downloadInfo, baseException);
        }
        Map<String, Object> map = this.b.LJ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("issue_name", "on_retry");
        if (downloadInfo == null || (strValueOf = String.valueOf(downloadInfo.isAutoResumed() ? 1 : 0)) == null) {
            strValueOf = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_auto_resumed", strValueOf);
        if (baseException != null) {
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            eventMapBuilderNewBuilder.appendParam("throwable_name", baseException.getClass().getSimpleName());
            StackTraceElement[] stackTrace = baseException.getStackTrace();
            Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
            if (stackTrace.length != 0) {
                String className = baseException.getStackTrace()[0].getClassName();
                Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) className, new char[]{'.'}, false, 0, 6, (Object) null);
                if (listSplit$default.size() > 1) {
                    className = (String) CollectionsKt___CollectionsKt.last(listSplit$default);
                }
                eventMapBuilderNewBuilder.appendParam("throwable_from_class", className);
                String fileName = baseException.getStackTrace()[0].getFileName();
                if (fileName == null) {
                    fileName = "unknown";
                }
                eventMapBuilderNewBuilder.appendParam("throwable_from_file", fileName);
                eventMapBuilderNewBuilder.appendParam("throwable_from_method", baseException.getStackTrace()[0].getMethodName());
            }
        }
        if (downloadInfo != null) {
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            C12OC.LIZLLL(downloadInfo, eventMapBuilderNewBuilder);
        }
        if (map != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue().toString());
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("custom_download_issue", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.download.DownloadLogUtils", "com.ss.android.ugc.aweme.dsp.download.DownloadLogUtils", "logDownloadRetry", "(Lcom/ss/android/socialbase/downloader/model/DownloadInfo;Ljava/lang/Throwable;Ljava/util/Map;)V", "0");
        C12OC.LJI(LunaAPKDownloadStatus.Fail, downloadInfo, this.e, Long.valueOf(System.currentTimeMillis() - this.a), baseException, null, this.b.LJ);
        Iterator<Map.Entry<Object, C12OM>> it = this.b.LIZLLL.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().onFailed(downloadInfo, baseException);
        }
    }

    public C12OD(BaseTaskBuilder baseTaskBuilder, boolean z, boolean z2, LunaApkInfo lunaApkInfo) {
        this.b = baseTaskBuilder;
        this.c = z;
        this.d = z2;
        this.e = lunaApkInfo;
    }
}
