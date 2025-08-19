package X;

import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.data.DitoPageInfo;
import com.bytedance.locallife.dito.log.ReportType;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0zmg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public abstract class AbstractC1913470zmg {
    public boolean LIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return true;
    }

    public void LJFF(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C1916390zrO.LIZ.e("dito_log", "not impl reportDecodeDiff");
    }

    public void LJI(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C1916390zrO.LIZ.e("dito_log", "not impl reportDecodeResult");
    }

    public void LJII(C1913500zmj error) {
        Intrinsics.checkNotNullParameter(error, "error");
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("immediatelyReport no impl,error:");
        sb.append(error);
        c1916390zrO.e("dito_log", StringBuilderCache.release(sb));
    }

    public void LJIIIIZZ(C1913500zmj error) {
        Intrinsics.checkNotNullParameter(error, "error");
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("staticsReport no impl,error:");
        sb.append(error);
        c1916390zrO.e("dito_log", StringBuilderCache.release(sb));
    }

    public void LJIIJJI(C1913500zmj error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (error.LIZ.LIZIZ() == ReportType.WARNING) {
            C1916390zrO.LIZ.w("dito_log", String.valueOf(error));
        } else {
            C1916390zrO.LIZ.e("dito_log", String.valueOf(error));
        }
    }

    public void LIZIZ(DitoViewModel ditoViewModel, C1909880zgt ditoParams) {
        Intrinsics.checkNotNullParameter(ditoParams, "ditoParams");
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ditoPageCreateReport no impl,ditoParams:");
        sb.append(ditoViewModel);
        c1916390zrO.e("dito_log", StringBuilderCache.release(sb));
    }

    public void LIZJ(DitoFragment ditoFragment, C1909880zgt ditoParams) {
        Intrinsics.checkNotNullParameter(ditoParams, "ditoParams");
        Intrinsics.checkNotNullParameter(ditoFragment, "ditoFragment");
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ditoPageDestroyReport no impl,ditoFragment:");
        sb.append(ditoFragment);
        c1916390zrO.e("dito_log", StringBuilderCache.release(sb));
    }

    public void LJIIJ(Map<String, Integer> params, String str, DitoPageInfo ditoPageInfo) {
        Intrinsics.checkNotNullParameter(params, "params");
        C1916390zrO.LIZ.e("dito_log", "not impl reportViewCreateEvent");
    }

    public void LIZLLL(String str, String str2, DitoPageInfo ditoPageInfo) {
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ditoPageWillShowReport no impl, scene:");
        sb.append(str);
        sb.append(" bizCode=");
        sb.append(str2);
        c1916390zrO.e("dito_log", StringBuilderCache.release(sb));
    }

    public void LJ(Map category, Map metrics, C1913680zn1 stats, DitoViewModel ditoViewModel) {
        Map<String, String> mapEmptyMap;
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        Intrinsics.checkNotNullParameter(stats, "stats");
        if (ditoViewModel != null) {
            DitoPageInfo ditoPageInfo = ditoViewModel.f;
            if (ditoPageInfo == null || (mapEmptyMap = ditoPageInfo.getGlobalTrackParamsStrMap()) == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            ((HashMap) category).putAll(mapEmptyMap);
        }
    }

    public void LJIIIZ(String eventName, Map<String, String> params, Object obj, DitoViewModel ditoViewModel) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportEvent,eventName");
        sb.append(eventName);
        sb.append(",params:");
        sb.append(params);
        c1916390zrO.d("dito_log", StringBuilderCache.release(sb));
    }
}
