package X;

import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0q0B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1537440q0B extends C1537400q07 {
    public final String LIZ;
    public final String LIZIZ;

    @Override // X.C1537400q07
    public final void LIZ(InterfaceC1527580pkH process, C1537280pzv jsError) {
        Intrinsics.checkNotNullParameter(process, "process");
        Intrinsics.checkNotNullParameter(jsError, "jsError");
        super.LIZ(process, jsError);
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onJSError：");
        sb.append(jsError);
        String strRelease = StringBuilderCache.release(sb);
        hybridLogger.getClass();
        HybridLogger.LIZIZ("AnnieXLatchService", strRelease, null, null);
    }

    @Override // X.C1537400q07
    public final void LIZJ(InterfaceC1527580pkH process, C1537080pzb logModel) {
        Intrinsics.checkNotNullParameter(process, "process");
        Intrinsics.checkNotNullParameter(logModel, "logModel");
        super.LIZJ(process, logModel);
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("logModel：");
        sb.append(logModel);
        String strRelease = StringBuilderCache.release(sb);
        hybridLogger.getClass();
        HybridLogger.LIZIZ("AnnieXLatchService", strRelease, null, null);
    }

    @Override // X.C1537400q07
    public final void LIZLLL(InterfaceC1527580pkH process, C1537500q0H perfMetric) throws JSONException {
        Intrinsics.checkNotNullParameter(process, "process");
        Intrinsics.checkNotNullParameter(perfMetric, "perfMetric");
        super.LIZLLL(process, perfMetric);
        HybridLogger.INSTANCE.getClass();
        HybridLogger.LIZIZ("AnnieXLatchService", "onPerfReady", null, null);
        C1483420ob3 c1483420ob3 = C1483420ob3.LIZ;
        String str = this.LIZ;
        JSONObject jSONObject = perfMetric.LIZIZ;
        JSONObject jSONObject2 = perfMetric.LIZ;
        JSONObject jSONObject3 = perfMetric.LIZJ;
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("virtual_aid", "88888");
        String str2 = this.LIZIZ;
        c1483420ob3.getClass();
        C1483420ob3.LIZIZ("latch_timeline", str, jSONObject, jSONObject2, jSONObject3, jSONObject4, 1, str2);
    }

    @Override // X.C1537400q07
    public final void LIZIZ(InterfaceC1527580pkH process, C1537530q0K jsbPromiseMetric) throws JSONException {
        Integer num;
        Intrinsics.checkNotNullParameter(process, "process");
        Intrinsics.checkNotNullParameter(jsbPromiseMetric, "jsbPromiseMetric");
        super.LIZIZ(process, jsbPromiseMetric);
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onJsbPromiseResult: ");
        sb.append(jsbPromiseMetric.LIZ.get("status_code"));
        String strRelease = StringBuilderCache.release(sb);
        hybridLogger.getClass();
        HybridLogger.LIZIZ("AnnieXLatchService", strRelease, null, null);
        C1483420ob3 c1483420ob3 = C1483420ob3.LIZ;
        String str = this.LIZ;
        JSONObject jSONObject = jsbPromiseMetric.LIZ;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("virtual_aid", "88888");
        String str2 = this.LIZIZ;
        c1483420ob3.getClass();
        C1483420ob3.LIZIZ("latch_jsb_promise", str, jSONObject, null, null, jSONObject2, 1, str2);
        Object obj = jsbPromiseMetric.LIZ.get("status_code");
        if ((obj instanceof Integer) && (num = (Integer) obj) != null && num.intValue() == 1) {
            String str3 = this.LIZ;
            JSONObject jSONObject3 = jsbPromiseMetric.LIZ;
            JSONObject jSONObject4 = jsbPromiseMetric.LIZIZ;
            JSONObject jSONObject5 = jsbPromiseMetric.LIZJ;
            JSONObject jSONObject6 = new JSONObject();
            jSONObject6.put("virtual_aid", "88888");
            C1483420ob3.LIZIZ("latch_jsb_promise_fail", str3, jSONObject3, jSONObject4, jSONObject5, jSONObject6, 0, this.LIZIZ);
        }
    }

    @Override // X.C1537400q07
    public final void LJ(InterfaceC1527580pkH process, C1537480q0F result) throws JSONException {
        Intrinsics.checkNotNullParameter(process, "process");
        Intrinsics.checkNotNullParameter(result, "result");
        super.LJ(process, result);
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResult: ");
        sb.append(result.LIZ);
        String strRelease = StringBuilderCache.release(sb);
        hybridLogger.getClass();
        HybridLogger.LIZIZ("AnnieXLatchService", strRelease, null, null);
        C1483420ob3 c1483420ob3 = C1483420ob3.LIZ;
        String str = this.LIZ;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("cached", result.LIZIZ);
        jSONObject.put("status_code", result.LIZ);
        jSONObject.put("transfer_type", result.LIZJ);
        jSONObject.put("err_msg", result.LIZLLL);
        jSONObject.put("timeout", result.LJ);
        jSONObject.put("engine_type", result.LJFF);
        for (Map.Entry<String, Object> entry : result.LJI.entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("virtual_aid", "88888");
        String str2 = this.LIZIZ;
        c1483420ob3.getClass();
        C1483420ob3.LIZIZ("latch_result_all", str, jSONObject, null, null, jSONObject2, 1, str2);
        if (result.LIZ != 1) {
            C1483420ob3 c1483420ob32 = C1483420ob3.LIZ;
            String str3 = this.LIZ;
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("status_code", result.LIZ);
            jSONObject3.put("err_msg", result.LIZLLL);
            jSONObject3.put("timeout", result.LJ);
            for (Map.Entry<String, Object> entry2 : result.LJI.entrySet()) {
                jSONObject3.put(entry2.getKey(), entry2.getValue());
            }
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("virtual_aid", "88888");
            String str4 = this.LIZIZ;
            c1483420ob32.getClass();
            C1483420ob3.LIZIZ("latch_result_error", str3, jSONObject3, null, null, jSONObject4, 0, str4);
        }
    }

    public C1537440q0B(String str, String uuid, String mBizKey) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(mBizKey, "mBizKey");
        this.LIZ = str;
        this.LIZIZ = uuid;
    }
}
