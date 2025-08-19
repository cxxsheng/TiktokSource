package X;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unbridge.UNBridgeContext;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.PayModule;
import com.minigame.merge.miniapphost.ubasicbase.ucbase.service.UCPay;
import java.util.LinkedHashSet;
import org.json.JSONObject;

/* renamed from: X.0J8A, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0J8A implements C0J8M {
    public final /* synthetic */ JSONObject LIZ;
    public final /* synthetic */ UNBridgeContext LIZIZ;
    public final /* synthetic */ PayModule LIZJ;

    @Override // X.C0J8M
    public final void onLoginFail(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("login be call fail: ");
        sb.append(str);
        BdpLogger.i("PayModule", StringBuilderCache.release(sb));
        this.LIZIZ.callBackFailed(-1, str);
    }

    public C0J8A(PayModule payModule, JSONObject jSONObject, UNBridgeContext uNBridgeContext) {
        this.LIZJ = payModule;
        this.LIZ = jSONObject;
        this.LIZIZ = uNBridgeContext;
    }

    @Override // X.C0J8M
    public final void onLoginSuccess(String str, String str2, String str3, String str4, Boolean bool) {
        try {
            String strOptString = this.LIZ.optString("orderInfo", "");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ucGamePay - orderInfo: ");
            sb.append(strOptString);
            BdpLogger.d("PayModule", StringBuilderCache.release(sb));
            LinkedHashSet<String> linkedHashSet = UCPay.LIZ;
            UCPay.LIZ(this.LIZJ.LIZ, strOptString, new C0J87() { // from class: X.0J8D
                @Override // X.C0J87
                public final void onSuccess(JSONObject jSONObject) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onSuccess, param: ");
                    sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    BdpLogger.d("PayModule", StringBuilderCache.release(sb2));
                    this.LIZ.LIZIZ.callBackResult(jSONObject);
                }

                @Override // X.C0J87
                public final void onFail(int i, String str5, String str6) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onFail, code: ");
                    sb2.append(i);
                    sb2.append(", msg: ");
                    sb2.append(str5);
                    sb2.append(", erroType: ");
                    sb2.append(str6);
                    BdpLogger.e("PayModule", StringBuilderCache.release(sb2));
                    this.LIZ.LIZIZ.callBackFailed(i, str5, str6);
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.sta2.mod1.PayModule$3", "onLoginSuccess", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("json param invalid: ");
            sb2.append(e);
            BdpLogger.e("PayModule", StringBuilderCache.release(sb2));
        }
    }
}
