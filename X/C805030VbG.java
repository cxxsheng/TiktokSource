package X;

import com.GlobalProxyLancet;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeResultModelArguments;
import org.json.JSONObject;

/* renamed from: X.0VbG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C805030VbG implements C0VTK {
    public final /* synthetic */ C805040VbH LIZ;
    public final /* synthetic */ CompletionBlock LIZIZ;
    public final /* synthetic */ long LIZJ;
    public final /* synthetic */ InterfaceC805070VbK LIZLLL;
    public final /* synthetic */ boolean LJ;

    @Override // X.C0VTK
    public final void LIZ(C0VTJ c0vtj) {
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        String strOptString5;
        String strOptString6;
        String strOptString7;
        Integer numValueOf;
        String strOptString8;
        if (c0vtj.LIZ) {
            CompletionBlock completionBlock = this.LIZIZ;
            XBaseModel xBaseModelCreateModel = XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC805060VbJ.class);
            InterfaceC805060VbJ interfaceC805060VbJ = (InterfaceC805060VbJ) xBaseModelCreateModel;
            JSONObject jSONObject = c0vtj.LIZIZ;
            if (jSONObject != null) {
                strOptString = jSONObject.optString("code");
            } else {
                strOptString = null;
            }
            interfaceC805060VbJ.setCode(strOptString);
            JSONObject jSONObject2 = c0vtj.LIZIZ;
            if (jSONObject2 != null) {
                strOptString2 = jSONObject2.optString("platform");
            } else {
                strOptString2 = null;
            }
            interfaceC805060VbJ.setPlatform(strOptString2);
            JSONObject jSONObject3 = c0vtj.LIZIZ;
            if (jSONObject3 != null) {
                strOptString3 = jSONObject3.optString("platform_app_id");
            } else {
                strOptString3 = null;
            }
            interfaceC805060VbJ.setPlatformAppId(strOptString3);
            JSONObject jSONObject4 = c0vtj.LIZIZ;
            if (jSONObject4 != null) {
                strOptString4 = jSONObject4.optString("openid");
            } else {
                strOptString4 = null;
            }
            interfaceC805060VbJ.setOpenId(strOptString4);
            JSONObject jSONObject5 = c0vtj.LIZIZ;
            if (jSONObject5 != null) {
                strOptString5 = jSONObject5.optString("access_token");
            } else {
                strOptString5 = null;
            }
            interfaceC805060VbJ.setAccessToken(strOptString5);
            JSONObject jSONObject6 = c0vtj.LIZIZ;
            if (jSONObject6 != null) {
                strOptString6 = jSONObject6.optString("access_token_secret");
            } else {
                strOptString6 = null;
            }
            interfaceC805060VbJ.setAccessTokenSecret(strOptString6);
            JSONObject jSONObject7 = c0vtj.LIZIZ;
            if (jSONObject7 != null) {
                strOptString7 = jSONObject7.optString("expires_in");
            } else {
                strOptString7 = null;
            }
            interfaceC805060VbJ.setExpiresIn(strOptString7);
            JSONObject jSONObject8 = c0vtj.LIZIZ;
            if (jSONObject8 != null) {
                numValueOf = Integer.valueOf(jSONObject8.optInt("error_code"));
            } else {
                numValueOf = null;
            }
            interfaceC805060VbJ.setErrorCode(numValueOf);
            JSONObject jSONObject9 = c0vtj.LIZIZ;
            if (jSONObject9 != null) {
                strOptString8 = jSONObject9.optString("raw_data");
            } else {
                strOptString8 = null;
            }
            interfaceC805060VbJ.setRawData(strOptString8);
            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateModel, null, 2, null);
            String str = this.LIZ.a;
            long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZJ;
            JSONObject jSONObject10 = new JSONObject();
            jSONObject10.put("platform", this.LIZLLL.getPlatform());
            jSONObject10.put("needRawData", this.LJ);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject10);
            JSONObject jSONObject11 = new JSONObject();
            jSONObject11.put("data", String.valueOf(c0vtj.LIZIZ));
            C804270Va2.LIZIZ(str, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject11), jCurrentTimeMillis, this.LIZLLL.getPlatform(), String.valueOf(this.LJ), 64);
            return;
        }
        this.LIZ.LIZ(this.LIZIZ, this.LIZJ, this.LIZLLL);
    }

    public C805030VbG(C805040VbH c805040VbH, CompletionBlock completionBlock, long j, InterfaceC805070VbK interfaceC805070VbK, boolean z) {
        this.LIZ = c805040VbH;
        this.LIZIZ = completionBlock;
        this.LIZJ = j;
        this.LIZLLL = interfaceC805070VbK;
        this.LJ = z;
    }
}
