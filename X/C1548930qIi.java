package X;

import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.android.monitor.HybridMonitor;
import com.bytedance.android.monitor.lynx.LynxMonitor;
import com.bytedance.android.monitorV2.lynx.LynxViewMonitor;
import com.lynx.tasm.LynxView;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qIi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1548930qIi {
    public static final C1548930qIi LIZ = new C1548930qIi();
    public static final boolean LIZIZ;

    static {
        Boolean boolLIZ = AnnieConfigSettingKeys.LIVE_HYBRID_USE_MONITOR_SAMPLE_RATE.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        LIZIZ = boolLIZ.booleanValue();
    }

    public final void LIZIZ(LynxView lynxView, String str, String str2, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, int i) {
        LynxViewMonitor.Companion.getINSTANCE().getClass();
        LynxViewMonitor.LJ(lynxView, str, str2, jSONObject, jSONObject2, jSONObject3, jSONObject4, i);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, kotlin.Unit] */
    public final void LIZ(LynxView lynxView, String str, String str2, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, boolean z) {
        boolean z2;
        JSONObject jSONObject5 = jSONObject4;
        String templateUrl = str2;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (C1153804Wn.LIZ.getValue().booleanValue()) {
                HybridMonitor hybridMonitor = HybridMonitor.getInstance();
                C1GXQ c1gxq = new C1GXQ(str);
                c1gxq.LIZIZ = "webcast";
                if (templateUrl != null && templateUrl.length() != 0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    if (lynxView != null) {
                        templateUrl = lynxView.getTemplateUrl();
                    } else {
                        templateUrl = null;
                    }
                }
                c1gxq.LIZ = templateUrl;
                c1gxq.LIZLLL = jSONObject;
                c1gxq.LJ = jSONObject2;
                c1gxq.LJFF = jSONObject3;
                if (jSONObject5 == null) {
                    jSONObject5 = new JSONObject();
                }
                c1gxq.LJII = jSONObject5;
                c1gxq.LJIIIZ = z;
                c1gxq.LJIIJ = null;
                hybridMonitor.customReport(c1gxq.LIZ());
            } else {
                LynxMonitor.LJIIIIZZ.LJIIIIZZ(lynxView, str, templateUrl, jSONObject, jSONObject2, jSONObject3, null, jSONObject5, z);
            }
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }
}
