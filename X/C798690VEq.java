package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import org.json.JSONObject;

/* renamed from: X.0VEq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C798690VEq extends C0VRO<C795340V1t> {
    public static final /* synthetic */ int LJIILL = 0;
    public final C0V2V LJIILJJIL;

    @Override // X.C0VRO
    public void onSendEvent(C795340V1t c795340V1t) {
        String str;
        if (!TextUtils.isEmpty(c795340V1t.mRequestUrl)) {
            if (c795340V1t.mRequestUrl.contains(C0VT7.LIZ("/passport/auth/bind_with_mobile_login/"))) {
                str = "passport_auth_bind_with_mobile_login_click";
            } else if (c795340V1t.mRequestUrl.contains(C0VT7.LIZ("/passport/auth/share_login/"))) {
                str = "passport_auth_share_login";
            } else {
                str = "passport_oauth_login_click";
            }
            C0VRW.onEvent(str, this.LIZIZ.LIZ("platform"), "login", c795340V1t, this.LJ);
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
        C0V2V c0v2v = this.LJIILJJIL;
        c0v2v.LJIIIIZZ = jSONObject2;
        c0v2v.LIZJ = jSONObject.optString("profile_key");
        C0V2V c0v2v2 = this.LJIILJJIL;
        jSONObject.optString("shark_ticket");
        c0v2v2.getClass();
    }

    @Override // X.C0VRO
    public final BaseApiResponse LJIIL(boolean z, C801250VOm c801250VOm) {
        C795340V1t c795340V1t = new C795340V1t(z, 1);
        if (z) {
            c795340V1t.LIZ = this.LJIILJJIL.LJ;
        } else {
            C0V2V c0v2v = this.LJIILJJIL;
            c795340V1t.error = c0v2v.LIZ;
            c795340V1t.errorMsg = c0v2v.LIZIZ;
            c795340V1t.LIZLLL = c0v2v.LIZJ;
        }
        c795340V1t.result = this.LJIILJJIL.LJIIIIZZ;
        return c795340V1t;
    }

    public C798690VEq(Context context, C801210VOi c801210VOi, AbsApiCall<C795340V1t> absApiCall) {
        super(context, c801210VOi, absApiCall);
        this.LJIILJJIL = new C0V2V();
    }
}
