package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.ss.android.account.TTAccountInit;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0VF9, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VF9 implements InterfaceC795370V1w {
    public static volatile C0VF9 LIZIZ;
    public final Context LIZ;

    public C0VF9() {
        new HashMap();
        new HashMap();
        this.LIZ = TTAccountInit.getConfig().getApplicationContext();
    }

    public static InterfaceC795370V1w LJII() {
        if (LIZIZ == null) {
            synchronized (C0VF9.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C0VF9();
                }
            }
        }
        return LIZIZ;
    }

    @Override // X.InterfaceC795370V1w
    public final void LIZ(String str, final C795320V1r c795320V1r) {
        final Context context = this.LIZ;
        C801200VOh c801200VOhLIZIZ = C0V2N.LIZIZ(str, null, null, null, null, null);
        c801200VOhLIZIZ.LIZ = C0VT7.LIZ("/2/user/info/");
        final C801210VOi c801210VOiLIZLLL = c801200VOhLIZIZ.LIZLLL();
        new C0VRO<C795340V1t>(context, c801210VOiLIZLLL, c795320V1r) { // from class: X.0VF8
            public static final /* synthetic */ int LJIILL = 0;
            public final C798900VFl LJIILJJIL = new C0V2U() { // from class: X.0VFl
            };

            @Override // X.C0VRO
            public void onSendEvent(C795340V1t c795340V1t) {
                C0VRW.onEvent("2_user_info", this.LIZIZ.LIZ("platform"), null, c795340V1t, this.LJ);
            }

            @Override // X.C0VRO
            public final void LJII(JSONObject jSONObject, JSONObject jSONObject2) {
                C0V2T.LIZIZ(this.LJIILJJIL, jSONObject);
            }

            @Override // X.C0VRO
            public final void LJIIIZ(JSONObject jSONObject, JSONObject jSONObject2) {
                this.LJIILJJIL.LJ = C0V2W.LIZ(jSONObject);
            }

            @Override // X.C0VRO
            public final BaseApiResponse LJIIL(boolean z, C801250VOm c801250VOm) {
                C795340V1t c795340V1tLIZ = C0V2T.LIZ(this.LJIILJJIL, z, 0);
                if (z) {
                    c795340V1tLIZ.LIZ = this.LJIILJJIL.LJ;
                    return c795340V1tLIZ;
                }
                C798900VFl c798900VFl = this.LJIILJJIL;
                c795340V1tLIZ.error = c798900VFl.LIZ;
                c795340V1tLIZ.errorMsg = c798900VFl.LIZIZ;
                return c795340V1tLIZ;
            }
        }.LJIIJJI();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0VFZ] */
    @Override // X.InterfaceC795370V1w
    public final void LJFF(String str, int i, String str2, final C0VSW c0vsw) {
        final Context context = this.LIZ;
        if (C0VRY.LIZ()) {
            c0vsw = new C0VFZ(c0vsw);
        }
        C801200VOh c801200VOh = new C801200VOh();
        HashMap map = new HashMap();
        map.put("platform", str);
        if (i != -1) {
            map.put("verify_type", String.valueOf(i));
        }
        if (!TextUtils.isEmpty(str2)) {
            map.put("verified_ticket", str2);
        }
        c801200VOh.LJFF(map);
        c801200VOh.LIZ = C0VT7.LIZ("/passport/auth/unbind/");
        final C801210VOi c801210VOiLJII = c801200VOh.LJII();
        new C0VRO<BaseApiResponse>(context, c801210VOiLJII, c0vsw) { // from class: X.0VFC
            public static final /* synthetic */ int LJIILL = 0;
            public final C798830VFe LJIILJJIL = new C798830VFe();

            @Override // X.C0VRO
            public void onSendEvent(BaseApiResponse baseApiResponse) {
                C0VRW.onEvent("passport_oauth_unbind_click", this.LIZIZ.LIZ("platform"), "auth_unbind", baseApiResponse, this.LJ);
            }

            @Override // X.C0VRO
            public final void LJIIIZ(JSONObject jSONObject, JSONObject jSONObject2) {
                this.LJIILJJIL.LJ = jSONObject;
            }

            @Override // X.C0VRO
            public final void LJII(JSONObject jSONObject, JSONObject jSONObject2) {
                C0V2N.LIZ(this.LJIILJJIL, jSONObject);
                this.LJIILJJIL.LJ = jSONObject2;
            }

            @Override // X.C0VRO
            public final BaseApiResponse LJIIL(boolean z, C801250VOm c801250VOm) {
                BaseApiResponse baseApiResponse = new BaseApiResponse(z, 2);
                if (!z) {
                    C798830VFe c798830VFe = this.LJIILJJIL;
                    baseApiResponse.error = c798830VFe.LIZ;
                    baseApiResponse.errorMsg = c798830VFe.LIZIZ;
                }
                baseApiResponse.result = this.LJIILJJIL.LJ;
                return baseApiResponse;
            }
        }.LJIIJJI();
    }

    public final void LJIIIZ(String str, String str2, String str3, Map map, C793600Uxv c793600Uxv) {
        C798920VFn.LIZ = 6;
        C798920VFn.LIZIZ = str3;
        Context context = this.LIZ;
        C801200VOh c801200VOhLIZIZ = C0V2N.LIZIZ(str3, null, null, str, str2, map);
        c801200VOhLIZIZ.LIZ = C0VT7.LIZ("/passport/auth/share_login/");
        new C798690VEq(context, c801200VOhLIZIZ.LJII(), c793600Uxv).LJIIJJI();
    }

    @Override // X.InterfaceC795370V1w
    public final void LIZJ(String str, String str2, String str3, long j, Map map, AbsApiCall<C795340V1t> absApiCall) {
        C798920VFn.LIZ = 6;
        C798920VFn.LIZIZ = str2;
        Context context = this.LIZ;
        C801200VOh c801200VOhLIZIZ = C0V2N.LIZIZ(str2, str3, String.valueOf(j), null, str, map);
        c801200VOhLIZIZ.LIZ = C0VT7.LIZ("/passport/auth/login/");
        c801200VOhLIZIZ.LIZJ();
        new C798690VEq(context, c801200VOhLIZIZ.LJII(), absApiCall).LJIIJJI();
    }

    @Override // X.InterfaceC795370V1w
    public final void LJI(String str, String str2, String str3, long j, Map map, AbsApiCall<C795340V1t> absApiCall) {
        C798920VFn.LIZ = 6;
        C798920VFn.LIZIZ = str2;
        Context context = this.LIZ;
        C801200VOh c801200VOhLIZIZ = C0V2N.LIZIZ(str2, null, String.valueOf(j), str3, str, map);
        c801200VOhLIZIZ.LIZ = C0VT7.LIZ("/passport/auth/login/");
        c801200VOhLIZIZ.LIZJ();
        new C798690VEq(context, c801200VOhLIZIZ.LJII(), absApiCall).LJIIJJI();
    }

    public final void LJIIJ(String str, String str2, String str3, long j, Map map, C795220V1h c795220V1h) {
        C798920VFn.LIZ = 6;
        C798920VFn.LIZIZ = str2;
        Context context = this.LIZ;
        C801200VOh c801200VOhLIZIZ = C0V2N.LIZIZ(str2, null, String.valueOf(j), null, str, map);
        if (!TextUtils.isEmpty(str3)) {
            c801200VOhLIZIZ.LJ("access_token_secret", str3);
        }
        c801200VOhLIZIZ.LIZ = C0VT7.LIZ("/passport/auth/login/");
        c801200VOhLIZIZ.LIZJ();
        new C798690VEq(context, c801200VOhLIZIZ.LJII(), c795220V1h).LJIIJJI();
    }

    @Override // X.InterfaceC795370V1w
    public final void LIZIZ(final String str, final String str2, final String str3, final long j, final Map map, final AbstractC795330V1s abstractC795330V1s) {
        C0VRX.LIZ();
        if (C0VRX.LJJIFFI) {
            Context context = this.LIZ;
            AbsApiCall<C798960VFr> absApiCall = new AbsApiCall<C798960VFr>() { // from class: X.0VFX
                @Override // com.bytedance.sdk.account.api.call.AbsApiCall
                public final void onResponse(BaseApiResponse baseApiResponse) {
                    String str4 = ((C798960VFr) baseApiResponse).LIZ;
                    C0VFA.LJIILL(this.i.LIZ, abstractC795330V1s, str, str2, str3, String.valueOf(j), str4, map).LJIIJJI();
                }
            };
            C801200VOh c801200VOh = new C801200VOh();
            c801200VOh.LIZ = C0VT7.LIZ("/passport/auth/get_state/");
            new C798970VFs(context, c801200VOh.LIZLLL(), absApiCall).LJIIJJI();
            return;
        }
        C0VFA.LJIILL(this.LIZ, abstractC795330V1s, str, str2, str3, String.valueOf(j), null, map).LJIIJJI();
    }

    @Override // X.InterfaceC795370V1w
    public final void LJ(final String str, final String str2, final String str3, final long j, final Map map, final AbstractC795330V1s abstractC795330V1s) {
        C0VRX.LIZ();
        if (C0VRX.LJJIFFI) {
            Context context = this.LIZ;
            AbsApiCall<C798960VFr> absApiCall = new AbsApiCall<C798960VFr>() { // from class: X.0VFY
                @Override // com.bytedance.sdk.account.api.call.AbsApiCall
                public final void onResponse(BaseApiResponse baseApiResponse) {
                    String str4 = ((C798960VFr) baseApiResponse).LIZ;
                    C0VFA.LJIILJJIL(this.i.LIZ, abstractC795330V1s, str, str2, str3, String.valueOf(j), str4, map).LJIIJJI();
                }
            };
            C801200VOh c801200VOh = new C801200VOh();
            c801200VOh.LIZ = C0VT7.LIZ("/passport/auth/get_state/");
            new C798970VFs(context, c801200VOh.LIZLLL(), absApiCall).LJIIJJI();
            return;
        }
        C0VFA.LJIILJJIL(this.LIZ, abstractC795330V1s, str, str2, str3, String.valueOf(j), null, map).LJIIJJI();
    }

    public final void LJIIIIZZ(String str, String str2, String str3, String str4, String str5, Map map, C799040VFz c799040VFz) {
        C798920VFn.LIZ = 8;
        C798920VFn.LIZIZ = "share_login";
        Context context = this.LIZ;
        C801200VOh c801200VOh = new C801200VOh();
        c801200VOh.LJ("client_aid", str);
        c801200VOh.LJ("client_package", str2);
        c801200VOh.LJ("client_signature", str3);
        c801200VOh.LJ("token", str4);
        c801200VOh.LJ("token_verifier", str5);
        c801200VOh.LJFF(map);
        c801200VOh.LIZ = C0VT7.LIZ("/passport/auth/share_login/");
        new C798690VEq(context, c801200VOh.LJII(), c799040VFz).LJIIJJI();
    }

    @Override // X.InterfaceC795370V1w
    public final void LIZLLL(String str, String str2, String str3, String str4, String str5, long j, Map map, final C0V2C c0v2c) {
        final Context context = this.LIZ;
        C801200VOh c801200VOhLIZIZ = C0V2N.LIZIZ(str2, str4, String.valueOf(j), str3, str, map);
        c801200VOhLIZIZ.LJ("access_token_secret", str5);
        c801200VOhLIZIZ.LIZ = C0VT7.LIZ("/passport/auth/authorize/");
        final C801210VOi c801210VOiLJII = c801200VOhLIZIZ.LJII();
        new C0VRO<C0V2D>(context, c801210VOiLJII, c0v2c) { // from class: X.0VFB
            public static final /* synthetic */ int LJIILL = 0;
            public final C798850VFg LJIILJJIL = new C798850VFg();

            @Override // X.C0VRO
            public void onSendEvent(C0V2D c0v2d) {
                C0VRW.onEvent("passport_auth_authorize", this.LIZIZ.LIZ("platform"), null, c0v2d, this.LJ);
            }

            @Override // X.C0VRO
            public final void LJII(JSONObject jSONObject, JSONObject jSONObject2) {
                C0V2N.LIZ(this.LJIILJJIL, jSONObject);
            }

            @Override // X.C0VRO
            public final void LJIIIZ(JSONObject jSONObject, JSONObject jSONObject2) {
                this.LJIILJJIL.LJ = jSONObject2.optString("token");
            }

            @Override // X.C0VRO
            public final BaseApiResponse LJIIL(boolean z, C801250VOm c801250VOm) {
                C0V2D c0v2d = new C0V2D(z);
                if (z) {
                    c0v2d.LIZ = this.LJIILJJIL.LJ;
                    return c0v2d;
                }
                C798850VFg c798850VFg = this.LJIILJJIL;
                c0v2d.errorMsg = c798850VFg.LIZIZ;
                c0v2d.error = c798850VFg.LIZ;
                return c0v2d;
            }
        }.LJIIJJI();
    }
}
