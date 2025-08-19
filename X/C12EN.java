package X;

import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import java.util.Map;

/* renamed from: X.12EN, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12EN implements C12EO {
    public static final C12EN LIZ = new C12EN();

    @Override // X.C12EO
    public final void LIZJ(Map<String, ? extends Object> map) {
    }

    @Override // X.C12EO
    public final void LIZIZ(DownloadInfo downloadInfo, Map<String, ? extends Object> map) {
        Object obj;
        if (downloadInfo != null && downloadInfo.isSuccessByCache()) {
            return;
        }
        String str = null;
        if (map != null) {
            obj = map.get("GROUP_ID");
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            str = (String) obj;
        }
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend == null) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_success", 1);
        eventMapBuilderNewBuilder.appendParam("group_id", str);
        iAppLogDepend.onEventV3Map("front_gif_layer_load_result", eventMapBuilderNewBuilder.builder());
    }

    @Override // X.C12EO
    public final void LIZ(DownloadInfo downloadInfo, BaseException baseException, Map<String, ? extends Object> map) {
        Object obj;
        String str;
        String strRelease;
        if (downloadInfo != null && downloadInfo.isSuccessByCache()) {
            return;
        }
        Boolean boolValueOf = null;
        if (map != null) {
            obj = map.get("GROUP_ID");
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        if (baseException == null || (strRelease = baseException.getErrorMessage()) == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("download onFailed:: by cache=");
            if (downloadInfo != null) {
                boolValueOf = Boolean.valueOf(downloadInfo.isSuccessByCache());
            }
            sb.append(boolValueOf);
            strRelease = StringBuilderCache.release(sb);
        }
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend == null) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_success", 0);
        eventMapBuilderNewBuilder.appendParam("reason_for_failure", strRelease);
        eventMapBuilderNewBuilder.appendParam("group_id", str);
        iAppLogDepend.onEventV3Map("front_gif_layer_load_result", eventMapBuilderNewBuilder.builder());
    }
}
