package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.ai.api.engine.AlgorithmPackageInfo;
import com.bytedance.android.live.ai.impl.algomanage.engine.AiEngineImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ZkD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C912500ZkD {
    public static AbstractC912520ZkF LIZ = new AbstractC912520ZkF() { // from class: X.0ZkE
        @Override // X.InterfaceC911670Zis
        public final void LIZJ(String name, InterfaceC912540ZkH callback) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(callback, "callback");
        }

        @Override // X.InterfaceC911670Zis
        public final void LIZ(String businessName, C0UVG inputData, C912420Zk5 taskConfig, final InterfaceC912490ZkC callback) {
            Intrinsics.checkNotNullParameter(businessName, "businessName");
            Intrinsics.checkNotNullParameter(inputData, "inputData");
            Intrinsics.checkNotNullParameter(taskConfig, "taskConfig");
            Intrinsics.checkNotNullParameter(callback, "callback");
            C917870Zss c917870Zss = new C917870Zss(null);
            String strValueOf = String.valueOf(inputData.LIZ);
            Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
            c917870Zss.LIZ = strValueOf;
            C1606010rmm.LIZIZ.action().runPackageByBusinessName(businessName, "", c917870Zss, new InterfaceC952890anM() { // from class: X.0ZkB
                @Override // X.InterfaceC952890anM
                public final void LIZ(int i, String str, JSONObject jSONObject) {
                    String strOptString;
                    String strOptString2;
                    boolean z;
                    JSONObject jSONObject2;
                    String strOptString3 = "";
                    int iOptInt = -100;
                    if (str == null) {
                        strOptString = "";
                        iOptInt = -100;
                    } else {
                        JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("rst");
                        if (jSONObjectOptJSONObject == null) {
                            strOptString = "";
                        } else {
                            iOptInt = jSONObjectOptJSONObject.optInt("code", -100);
                            strOptString = jSONObjectOptJSONObject.optString("message", "");
                            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        }
                    }
                    if (jSONObject == null) {
                        strOptString2 = "";
                    } else {
                        strOptString2 = jSONObject.optString("business_name", "");
                        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                        strOptString3 = jSONObject.optString("business_version", "");
                        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                    }
                    C776120UPv c776120UPv = new C776120UPv(i, iOptInt, strOptString2, strOptString3, strOptString);
                    InterfaceC912490ZkC interfaceC912490ZkC = callback;
                    if (i == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    C912200Zjj c912200Zjj = new C912200Zjj(Integer.valueOf(i), Integer.valueOf(c776120UPv.LIZLLL), c776120UPv.LJ);
                    getClass();
                    try {
                        if (new JSONObject(str).has("rst")) {
                            jSONObject2 = new JSONObject(str).optJSONObject("rst");
                        } else {
                            jSONObject2 = new JSONObject(str);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.alg2.eng.dou59", "buoutd", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        jSONObject2 = null;
                    }
                    interfaceC912490ZkC.LIZ(z, c912200Zjj, new C912190Zji(jSONObject2), new AlgorithmPackageInfo(c776120UPv.LIZIZ, c776120UPv.LIZJ, 4), false);
                }
            });
        }
    };

    public static InterfaceC911670Zis LIZ() {
        if (!C911510Zic.LIZ.getValue().isMiniEngineEnable()) {
            LIZ = new AiEngineImpl();
        }
        return LIZ;
    }
}
