package X;

import com.GlobalProxyLancet;
import com.bytedance.accountseal.AccountSealConfig;
import com.bytedance.accountseal.BdAccountSeal;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0WBs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C823410WBs {
    public final HashMap<String, InterfaceC823350WBm> LIZ = new HashMap<>();

    public C823410WBs() {
        LIZ(new InterfaceC823350WBm() { // from class: X.0WBw
            @Override // X.InterfaceC823350WBm
            public final String methodName() {
                return "unblock.notifyResult";
            }

            @Override // X.InterfaceC823350WBm
            public final void LIZ(InterfaceC823370WBo listener, C823480WBz parser) throws JSONException {
                int iOptInt;
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                Intrinsics.checkNotNullParameter(listener, "listener");
                Intrinsics.checkNotNullParameter(parser, "parser");
                try {
                    JSONObject jSONObject = new JSONObject(parser.LIZJ);
                    int i = JSONObjectProtectorUtils.getInt(jSONObject, "code");
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("result", i);
                    if (jSONObjectOptJSONObject == null) {
                        iOptInt = i;
                    } else {
                        iOptInt = jSONObjectOptJSONObject.optInt("status_code", i);
                    }
                    jSONObject2.put("status_code", iOptInt);
                    C0WKZ.LIZ("self_unpunish_sdk_result", jSONObject2);
                    if (jSONObjectOptJSONObject == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject)) == null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                    }
                    listener.G0(i, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.acc10.met1.CallNotifyResult", "h", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
        });
        LIZ(new InterfaceC823350WBm() { // from class: X.0WBt
            @Override // X.InterfaceC823350WBm
            public final String methodName() {
                return "unblock.verify";
            }

            @Override // X.InterfaceC823350WBm
            public final void LIZ(InterfaceC823370WBo listener, C823480WBz parser) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                Intrinsics.checkNotNullParameter(parser, "parser");
                try {
                    JSONObject jSONObject = new JSONObject(parser.LIZJ);
                    String vType = JSONObjectProtectorUtils.getString(jSONObject, "verify_type");
                    String strOptString = jSONObject.optString("params", null);
                    String strOptString2 = jSONObject.optString("uid", null);
                    String strOptString3 = jSONObject.optString(Scene.SCENE_SERVICE, "must_use_self_mobile");
                    Intrinsics.checkNotNullExpressionValue(vType, "vType");
                    listener.LJZI(vType, strOptString, strOptString3, strOptString2, parser);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.acc10.met1.CallVerify", "h", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
        });
        LIZ(new InterfaceC823350WBm() { // from class: X.0WBp
            @Override // X.InterfaceC823350WBm
            public final String methodName() {
                return "unblock.showNativeAlert";
            }

            @Override // X.InterfaceC823350WBm
            public final void LIZ(InterfaceC823370WBo listener, C823480WBz parser) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                Intrinsics.checkNotNullParameter(parser, "parser");
                try {
                    listener.H1(parser, new JSONObject(parser.LIZJ));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.acc10.met1.CallDialog", "h", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
        });
        LIZ(new InterfaceC823350WBm() { // from class: X.0WKa
            @Override // X.InterfaceC823350WBm
            public final String methodName() {
                return "unblock.getData";
            }

            /* JADX WARN: Removed duplicated region for block: B:36:0x009f  */
            /* JADX WARN: Removed duplicated region for block: B:40:0x00b0 A[Catch: JSONException -> 0x00ba, TRY_LEAVE, TryCatch #5 {JSONException -> 0x00ba, blocks: (B:38:0x00a5, B:40:0x00b0), top: B:56:0x00a5 }] */
            @Override // X.InterfaceC823350WBm
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(X.InterfaceC823370WBo r18, X.C823480WBz r19) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 215
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C825570WKa.LIZ(X.0WBo, X.0WBz):void");
            }
        });
        LIZ(new InterfaceC823350WBm() { // from class: X.0WBv
            @Override // X.InterfaceC823350WBm
            public final String methodName() {
                return "unblock.pageEnd";
            }

            @Override // X.InterfaceC823350WBm
            public final void LIZ(InterfaceC823370WBo listener, C823480WBz parser) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                Intrinsics.checkNotNullParameter(parser, "parser");
                listener.O();
                try {
                    JSONArray jSONArrayOptJSONArray = new JSONObject(parser.LIZJ).optJSONArray("logs");
                    if (jSONArrayOptJSONArray != null) {
                        C0WKZ.LIZIZ(jSONArrayOptJSONArray);
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.acc10.met1.CallPageEnd", "h", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
        });
        LIZ(new InterfaceC823350WBm() { // from class: X.0WBu
            @Override // X.InterfaceC823350WBm
            public final String methodName() {
                return "unblock.navigateToPage";
            }

            @Override // X.InterfaceC823350WBm
            public final void LIZ(InterfaceC823370WBo listener, C823480WBz parser) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                Intrinsics.checkNotNullParameter(parser, "parser");
                try {
                    String pageType = JSONObjectProtectorUtils.getString(new JSONObject(parser.LIZJ), "page_type");
                    Intrinsics.checkNotNullExpressionValue(pageType, "pageType");
                    listener.LJJII(pageType);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.acc10.met1.CallNavigateToPage", "h", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
        });
        LIZ(new InterfaceC823350WBm() { // from class: X.0WBq
            @Override // X.InterfaceC823350WBm
            public final String methodName() {
                return "unblock.showContent";
            }

            @Override // X.InterfaceC823350WBm
            public final void LIZ(InterfaceC823370WBo listener, C823480WBz parser) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                Intrinsics.checkNotNullParameter(parser, "parser");
                listener.LLLFF();
            }
        });
        LIZ(new InterfaceC823350WBm() { // from class: X.0WC1
            @Override // X.InterfaceC823350WBm
            public final String methodName() {
                return "unblock.getSettings";
            }

            @Override // X.InterfaceC823350WBm
            public final void LIZ(InterfaceC823370WBo listener, C823480WBz parser) throws JSONException {
                JSONObject jSONObject;
                Intrinsics.checkNotNullParameter(listener, "listener");
                Intrinsics.checkNotNullParameter(parser, "parser");
                AccountSealConfig config = BdAccountSeal.INSTANCE.getConfig();
                if (config != null) {
                    jSONObject = config.LJIIIIZZ;
                } else {
                    jSONObject = null;
                }
                Intrinsics.checkNotNull(jSONObject);
                parser.LIZIZ(jSONObject);
            }
        });
        LIZ(new C0WC2());
    }

    public final void LIZ(InterfaceC823350WBm method) {
        Intrinsics.checkNotNullParameter(method, "method");
        this.LIZ.put(method.methodName(), method);
    }
}
