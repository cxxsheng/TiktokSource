package X;

import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.shopping.mall.homepage.card.common.ToolsKt;
import com.bytedance.android.shopping.mall.homepage.pagecard.monitor.DynamicParamsPerformanceBean;
import com.bytedance.android.shopping.mall.homepage.pagecard.monitor.LoadPerformanceBean;
import com.bytedance.apm.logging.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0MvS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C588230MvS {
    public static final /* synthetic */ int LIZJ = 0;
    public final LoadPerformanceBean LIZ = new LoadPerformanceBean();
    public final DynamicParamsPerformanceBean LIZIZ = new DynamicParamsPerformanceBean();

    static {
        new Object() { // from class: X.0MvV
        };
    }

    public final void LIZIZ() throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportLoadPerformanceLog \n  ");
        sb.append(ToolsKt.LJJIIZ(this.LIZ));
        Logger.d("PageCardMonitor", StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "LOAD_PERFORMANCE_LOG");
        jSONObject.put("detail", ECHybridGsonUtilKt.toJSONObject(this.LIZ));
        C589050Mwm.LIZ.getClass();
        C589050Mwm.LIZ(jSONObject);
    }

    public final void LIZ(boolean z, boolean z2) throws JSONException {
        Long l;
        this.LIZIZ.setTPullDynamicParamsFinish(Long.valueOf(System.currentTimeMillis()));
        DynamicParamsPerformanceBean dynamicParamsPerformanceBean = this.LIZIZ;
        Long l2 = 1L;
        if (z) {
            l = l2;
        } else {
            l = 2L;
        }
        dynamicParamsPerformanceBean.setResult(l);
        DynamicParamsPerformanceBean dynamicParamsPerformanceBean2 = this.LIZIZ;
        if (!z2) {
            l2 = 2L;
        }
        dynamicParamsPerformanceBean2.setUseWhiteBoard(l2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportDynamicParamsPerformanceLog \n  ");
        sb.append(ToolsKt.LJJIIZ(this.LIZIZ));
        Logger.d("PageCardMonitor", StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "DYNAMIC_PARAMS_PERFORMANCE_LOG");
        jSONObject.put("detail", ECHybridGsonUtilKt.toJSONObject(this.LIZIZ));
        jSONObject.put("isWhiteBoard", this.LIZIZ.getUseWhiteBoard());
        C589050Mwm.LIZ.getClass();
        C589050Mwm.LIZ(jSONObject);
    }
}
