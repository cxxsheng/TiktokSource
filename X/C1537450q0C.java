package X;

import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.ng.AnnieBizConfig;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0q0C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1537450q0C extends C1537400q07 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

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
        HybridLogger.LIZIZ("AnnieBusinessLatchService", strRelease, null, null);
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
        HybridLogger.LIZIZ("AnnieBusinessLatchService", strRelease, null, null);
    }

    @Override // X.C1537400q07
    public final void LIZLLL(InterfaceC1527580pkH process, C1537500q0H perfMetric) throws JSONException {
        String str;
        C1429820nCb c1429820nCb;
        Intrinsics.checkNotNullParameter(process, "process");
        Intrinsics.checkNotNullParameter(perfMetric, "perfMetric");
        super.LIZLLL(process, perfMetric);
        HybridLogger.INSTANCE.getClass();
        HybridLogger.LIZIZ("AnnieBusinessLatchService", "onPerfReady", null, null);
        InterfaceC1458630nx4 interfaceC1458630nx4LJZ = ((InterfaceC1482660oZp) Annie.LJIIIZ(InterfaceC1482660oZp.class, "host")).LJZ();
        String str2 = this.LIZ;
        JSONObject jSONObject = perfMetric.LIZIZ;
        JSONObject jSONObject2 = perfMetric.LIZ;
        JSONObject jSONObject3 = perfMetric.LIZJ;
        JSONObject jSONObject4 = new JSONObject();
        AnnieBizConfig annieBizConfig = C1482800oa3.LIZJ.get(this.LIZJ);
        if (annieBizConfig == null || (c1429820nCb = annieBizConfig.LIZIZ) == null || (str = c1429820nCb.LIZ) == null) {
            str = "88888";
        }
        jSONObject4.put("virtual_aid", str);
        interfaceC1458630nx4LJZ.LIZIZ(null, "latch_timeline", str2, jSONObject, jSONObject2, jSONObject3, jSONObject4, 1, this.LIZIZ);
    }

    @Override // X.C1537400q07
    public final void LIZIZ(InterfaceC1527580pkH process, C1537530q0K jsbPromiseMetric) throws JSONException {
        String str;
        Integer num;
        C1429820nCb c1429820nCb;
        String str2;
        C1429820nCb c1429820nCb2;
        Intrinsics.checkNotNullParameter(process, "process");
        Intrinsics.checkNotNullParameter(jsbPromiseMetric, "jsbPromiseMetric");
        super.LIZIZ(process, jsbPromiseMetric);
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onJsbPromiseResult: ");
        sb.append(jsbPromiseMetric.LIZ.get("status_code"));
        String strRelease = StringBuilderCache.release(sb);
        hybridLogger.getClass();
        HybridLogger.LIZIZ("AnnieBusinessLatchService", strRelease, null, null);
        InterfaceC1458630nx4 interfaceC1458630nx4LJZ = ((InterfaceC1482660oZp) Annie.LJIIIZ(InterfaceC1482660oZp.class, "host")).LJZ();
        String str3 = this.LIZ;
        JSONObject jSONObject = jsbPromiseMetric.LIZ;
        JSONObject jSONObject2 = new JSONObject();
        ConcurrentHashMap<String, AnnieBizConfig> concurrentHashMap = C1482800oa3.LIZJ;
        AnnieBizConfig annieBizConfig = concurrentHashMap.get(this.LIZJ);
        String str4 = "88888";
        if (annieBizConfig == null || (c1429820nCb2 = annieBizConfig.LIZIZ) == null || (str = c1429820nCb2.LIZ) == null) {
            str = "88888";
        }
        jSONObject2.put("virtual_aid", str);
        interfaceC1458630nx4LJZ.LIZIZ(null, "latch_jsb_promise", str3, jSONObject, null, null, jSONObject2, 1, this.LIZIZ);
        Object obj = jsbPromiseMetric.LIZ.get("status_code");
        if ((obj instanceof Integer) && (num = (Integer) obj) != null && num.intValue() == 1) {
            InterfaceC1458630nx4 interfaceC1458630nx4LJZ2 = ((InterfaceC1482660oZp) Annie.LJIIIZ(InterfaceC1482660oZp.class, "host")).LJZ();
            String str5 = this.LIZ;
            JSONObject jSONObject3 = jsbPromiseMetric.LIZ;
            JSONObject jSONObject4 = jsbPromiseMetric.LIZIZ;
            JSONObject jSONObject5 = jsbPromiseMetric.LIZJ;
            JSONObject jSONObject6 = new JSONObject();
            AnnieBizConfig annieBizConfig2 = concurrentHashMap.get(this.LIZJ);
            if (annieBizConfig2 != null && (c1429820nCb = annieBizConfig2.LIZIZ) != null && (str2 = c1429820nCb.LIZ) != null) {
                str4 = str2;
            }
            jSONObject6.put("virtual_aid", str4);
            interfaceC1458630nx4LJZ2.LIZIZ(null, "latch_jsb_promise_fail", str5, jSONObject3, jSONObject4, jSONObject5, jSONObject6, 0, this.LIZIZ);
        }
    }

    @Override // X.C1537400q07
    public final void LJ(InterfaceC1527580pkH process, C1537480q0F result) throws JSONException {
        String str;
        String str2;
        C1429820nCb c1429820nCb;
        C1429820nCb c1429820nCb2;
        Intrinsics.checkNotNullParameter(process, "process");
        Intrinsics.checkNotNullParameter(result, "result");
        super.LJ(process, result);
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResult: ");
        sb.append(result.LIZ);
        String strRelease = StringBuilderCache.release(sb);
        hybridLogger.getClass();
        HybridLogger.LIZIZ("AnnieBusinessLatchService", strRelease, null, null);
        InterfaceC1458630nx4 interfaceC1458630nx4LJZ = ((InterfaceC1482660oZp) Annie.LJIIIZ(InterfaceC1482660oZp.class, "host")).LJZ();
        String str3 = this.LIZ;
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
        AnnieBizConfig annieBizConfig = C1482800oa3.LIZJ.get(this.LIZJ);
        if (annieBizConfig == null || (c1429820nCb2 = annieBizConfig.LIZIZ) == null || (str = c1429820nCb2.LIZ) == null) {
            str = "88888";
        }
        jSONObject2.put("virtual_aid", str);
        interfaceC1458630nx4LJZ.LIZIZ(null, "latch_result_all", str3, jSONObject, null, null, jSONObject2, 1, this.LIZIZ);
        if (result.LIZ != 1) {
            InterfaceC1458630nx4 interfaceC1458630nx4LJZ2 = ((InterfaceC1482660oZp) Annie.LJIIIZ(InterfaceC1482660oZp.class, "host")).LJZ();
            String str4 = this.LIZ;
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("status_code", result.LIZ);
            jSONObject3.put("err_msg", result.LIZLLL);
            jSONObject3.put("timeout", result.LJ);
            for (Map.Entry<String, Object> entry2 : result.LJI.entrySet()) {
                jSONObject3.put(entry2.getKey(), entry2.getValue());
            }
            JSONObject jSONObject4 = new JSONObject();
            AnnieBizConfig annieBizConfig2 = C1482800oa3.LIZJ.get(this.LIZJ);
            if (annieBizConfig2 == null || (c1429820nCb = annieBizConfig2.LIZIZ) == null || (str2 = c1429820nCb.LIZ) == null) {
                str2 = "88888";
            }
            jSONObject4.put("virtual_aid", str2);
            interfaceC1458630nx4LJZ2.LIZIZ(null, "latch_result_error", str4, jSONObject3, null, null, jSONObject4, 0, this.LIZIZ);
        }
    }

    public C1537450q0C(String str, String uuid, String mBizKey) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(mBizKey, "mBizKey");
        this.LIZ = str;
        this.LIZIZ = uuid;
        this.LIZJ = mBizKey;
    }
}
