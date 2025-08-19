package X;

import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0KfG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public class C527230KfG implements IDownloadListener {
    public final String a;

    public C527230KfG(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.a = tag;
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public void onCanceled(DownloadInfo entity) throws JSONException {
        Intrinsics.checkNotNullParameter(entity, "entity");
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DownloadListener.onCanceled -> ");
        sb.append(entity);
        CrashlyticsWrapper.log(str, StringBuilderCache.release(sb));
        LIZIZ(entity, null, 6);
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onFirstStart(DownloadInfo entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DownloadListener.onFirstStart -> ");
        sb.append(entity);
        CrashlyticsWrapper.log(str, StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onFirstSuccess(DownloadInfo entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DownloadListener.onFirstSuccess -> ");
        sb.append(entity);
        CrashlyticsWrapper.log(str, StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onPause(DownloadInfo entity) throws JSONException {
        Intrinsics.checkNotNullParameter(entity, "entity");
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DownloadListener.onPause -> ");
        sb.append(entity);
        CrashlyticsWrapper.log(str, StringBuilderCache.release(sb));
        LIZIZ(entity, null, 4);
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onPrepare(DownloadInfo entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DownloadListener.onPrepare -> ");
        sb.append(entity);
        CrashlyticsWrapper.log(str, StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onProgress(DownloadInfo entity) throws JSONException {
        Intrinsics.checkNotNullParameter(entity, "entity");
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DownloadListener.onProgress -> ");
        sb.append(entity);
        CrashlyticsWrapper.log(str, StringBuilderCache.release(sb));
        LIZIZ(entity, null, 2);
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onStart(DownloadInfo entity) throws JSONException {
        Intrinsics.checkNotNullParameter(entity, "entity");
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DownloadListener.onStart -> ");
        sb.append(entity);
        CrashlyticsWrapper.log(str, StringBuilderCache.release(sb));
        LIZIZ(entity, null, 1);
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public void onSuccessed(DownloadInfo entity) throws JSONException {
        Intrinsics.checkNotNullParameter(entity, "entity");
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DownloadListener.onSuccessed -> ");
        sb.append(entity);
        CrashlyticsWrapper.log(str, StringBuilderCache.release(sb));
        LIZIZ(entity, null, 3);
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onFailed(DownloadInfo entity, BaseException baseException) throws JSONException {
        String message;
        Intrinsics.checkNotNullParameter(entity, "entity");
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DownloadListener.onFailed -> DownloadInfo=");
        sb.append(entity);
        sb.append(", exception=");
        if (baseException != null) {
            message = baseException.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        CrashlyticsWrapper.log(str, StringBuilderCache.release(sb));
        LIZIZ(entity, baseException, 5);
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onRetry(DownloadInfo entity, BaseException baseException) {
        String message;
        Intrinsics.checkNotNullParameter(entity, "entity");
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DownloadListener.onRetry -> DownloadInfo=");
        sb.append(entity);
        sb.append(", exception=");
        if (baseException != null) {
            message = baseException.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        CrashlyticsWrapper.log(str, StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onRetryDelay(DownloadInfo entity, BaseException baseException) {
        String message;
        Intrinsics.checkNotNullParameter(entity, "entity");
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DownloadListener.onRetryDelay -> DownloadInfo=");
        sb.append(entity);
        sb.append(", exception=");
        if (baseException != null) {
            message = baseException.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        CrashlyticsWrapper.log(str, StringBuilderCache.release(sb));
    }

    public static void LIZIZ(DownloadInfo downloadInfo, BaseException baseException, int i) throws JSONException {
        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
        int id = downloadInfo.getId();
        int downloadProcess = downloadInfo.getDownloadProcess();
        String targetFilePath = downloadInfo.getTargetFilePath();
        Intrinsics.checkNotNullExpressionValue(targetFilePath, "getTargetFilePath(...)");
        LIZ(i, id, downloadProcess, targetFilePath, baseException);
    }

    public static void LIZ(int i, int i2, int i3, String filePath, BaseException baseException) throws JSONException {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("eventType", i);
        JSONObject jSONObjectPut = new JSONObject().put("downloadId", i2).put("progress", i3).put("filePath", filePath);
        if (baseException != null) {
            jSONObjectPut.put("errorCode", baseException.getErrorCode());
            jSONObjectPut.put("errorMessage", baseException.getErrorMessage());
        }
        jSONObject.put("data", jSONObjectPut);
        EventCenter.enqueueEvent(new Event("classroom_file_download", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
    }
}
