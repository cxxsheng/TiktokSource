package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0VFA, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VFA extends C0VRO<C795340V1t> {
    public final C798840VFf LJIILJJIL;

    @Override // X.C0VRO
    public void onSendEvent(C795340V1t c795340V1t) {
        String str;
        if (!TextUtils.isEmpty(c795340V1t.mRequestUrl)) {
            if (c795340V1t.mRequestUrl.contains(C0VT7.LIZ("/passport/auth/bind_with_mobile/"))) {
                str = "passport_oauth_bind_with_mobile_click";
            } else {
                str = "passport_oauth_bind_click";
            }
            C0VRW.onEvent(str, this.LIZIZ.LIZ("platform"), "auth_bind", c795340V1t, this.LJ);
        }
    }

    @Override // X.C0VRO
    public final void LJIIIZ(JSONObject jSONObject, JSONObject jSONObject2) {
        this.LJIILJJIL.LJ = C0V2W.LIZ(jSONObject);
        this.LJIILJJIL.LJIIIIZZ = jSONObject;
    }

    @Override // X.C0VRO
    public final void LJII(JSONObject jSONObject, JSONObject jSONObject2) {
        C0V2T.LIZIZ(this.LJIILJJIL, jSONObject);
        C798840VFf c798840VFf = this.LJIILJJIL;
        c798840VFf.LJIIIIZZ = jSONObject2;
        c798840VFf.LIZJ = jSONObject.optString("profile_key");
        C798840VFf c798840VFf2 = this.LJIILJJIL;
        jSONObject.optString("shark_ticket");
        c798840VFf2.getClass();
    }

    @Override // X.C0VRO
    public final BaseApiResponse LJIIL(boolean z, C801250VOm c801250VOm) {
        C795340V1t c795340V1tLIZ = C0V2T.LIZ(this.LJIILJJIL, z, 0);
        if (z) {
            c795340V1tLIZ.LIZ = this.LJIILJJIL.LJ;
        } else {
            C798840VFf c798840VFf = this.LJIILJJIL;
            c795340V1tLIZ.error = c798840VFf.LIZ;
            c795340V1tLIZ.errorMsg = c798840VFf.LIZIZ;
            c795340V1tLIZ.LIZLLL = c798840VFf.LIZJ;
        }
        c795340V1tLIZ.result = this.LJIILJJIL.LJIIIIZZ;
        return c795340V1tLIZ;
    }

    public C0VFA(Context context, C801210VOi c801210VOi, AbsApiCall<C795340V1t> absApiCall) {
        super(context, c801210VOi, absApiCall);
        this.LJIILJJIL = new C798840VFf();
    }

    public static C0VFA LJIILJJIL(Context context, AbsApiCall absApiCall, String str, String str2, String str3, String str4, String str5, Map map) {
        C801200VOh c801200VOhLIZIZ = C0V2N.LIZIZ(str2, str3, str4, null, str, map);
        c801200VOhLIZIZ.LIZ = C0VT7.LIZ("/passport/auth/bind/");
        c801200VOhLIZIZ.LIZ(str5);
        return new C0VFA(context, c801200VOhLIZIZ.LJII(), absApiCall);
    }

    public static C0VFA LJIILL(Context context, AbsApiCall absApiCall, String str, String str2, String str3, String str4, String str5, Map map) {
        C801200VOh c801200VOhLIZIZ = C0V2N.LIZIZ(str2, null, str4, str3, str, map);
        c801200VOhLIZIZ.LIZ = C0VT7.LIZ("/passport/auth/bind/");
        c801200VOhLIZIZ.LIZ(str5);
        return new C0VFA(context, c801200VOhLIZIZ.LJII(), absApiCall);
    }
}
