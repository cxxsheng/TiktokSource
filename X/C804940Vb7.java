package X;

import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.platform.onekey.NetworkTypeHelper;
import com.cmic.sso.sdk.auth.AuthnHelper;
import com.cmic.sso.sdk.auth.TokenListener;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import org.json.JSONObject;

/* renamed from: X.0Vb7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C804940Vb7 extends AbstractC804890Vb2 {
    public final C0VYJ LIZIZ;
    public final AuthnHelper LIZJ;

    @Override // X.AbstractC804890Vb2
    public final String LJIILL() {
        return "cm_config";
    }

    public C804940Vb7(InterfaceC804880Vb1 interfaceC804880Vb1, C0VYJ c0vyj) {
        super(interfaceC804880Vb1);
        this.LIZIZ = c0vyj;
        this.LIZJ = AuthnHelper.getInstance(interfaceC804880Vb1.getApplicationContext());
    }

    @Override // X.InterfaceC804870Vb0
    public final void LIZ(final int i, final C0VIV c0viv) {
        if (!LJI()) {
            LJIIJJI("mobile", null, null, i, "one_click_login_token_response", 2, c0viv);
            return;
        }
        if (LJIIIIZZ() && !C441920HEl.LIZJ(LIZLLL())) {
            LJIILLIIL(i, 2, c0viv, null, null, "one_click_login_token_response");
            return;
        }
        if (this.LIZIZ == null) {
            if (c0viv != null) {
                c0viv.LJ(C0V1G.LIZLLL(i, 2, "-3", "sdk_init_error", null));
            }
            LJIIJ("one_click_login_token_response", C0V1G.LIZIZ(LIZLLL(), false, "-3", "sdk_init_error", 0L, null, "china_mobile", null, null, i, c0viv));
            return;
        }
        LJIIJ("one_click_login_token_send", C0V1G.LJ(LIZLLL(), "china_mobile", null, null, i, c0viv));
        final long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            this.LIZJ.setOverTime(LJFF(null));
            AuthnHelper authnHelper = this.LIZJ;
            C0VYJ c0vyj = this.LIZIZ;
            authnHelper.loginAuth(c0vyj.LIZ, c0vyj.LIZIZ, new TokenListener() { // from class: X.0Vb6
                @Override // com.cmic.sso.sdk.auth.TokenListener
                public final void onGetTokenComplete(JSONObject jSONObject) {
                    String strOptString;
                    String str;
                    C804810Vau c804810Vau;
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    if (jSONObject != null) {
                        if ("103000".equals(jSONObject.optString(MiPushCommandMessage.KEY_RESULT_CODE))) {
                            if (jSONObject.has("token")) {
                                String strOptString2 = jSONObject.optString("securityphone");
                                String strOptString3 = jSONObject.optString("token");
                                String strOptString4 = jSONObject.optString("authType");
                                String strOptString5 = jSONObject.optString("openId");
                                String strOptString6 = jSONObject.optString("authTypeDes");
                                int iOptInt = jSONObject.optInt("scripExpiresIn");
                                int iOptInt2 = jSONObject.optInt("tokenExpiresIn");
                                Bundle bundle = new Bundle();
                                bundle.putString("security_phone", strOptString2);
                                bundle.putString("access_token", strOptString3);
                                bundle.putString("net_type", "mobile");
                                bundle.putString("carrier_from", "mobile");
                                bundle.putString("openId", strOptString5);
                                bundle.putString("authType", strOptString4);
                                bundle.putString("authTypeDes", strOptString6);
                                bundle.putString("scripExpiresIn", String.valueOf(iOptInt));
                                bundle.putString("expires_in", String.valueOf(iOptInt2));
                                bundle.putString("expires_time", String.valueOf(System.currentTimeMillis() + (iOptInt2 * 1000)));
                                bundle.putString("raw_result", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                                bundle.putString("carrier_app_id", this.LIZLLL.LIZIZ.LIZ);
                                int iLIZIZ = NetworkTypeHelper.LIZIZ(this.LIZLLL.LIZLLL());
                                AbstractC804820Vav abstractC804820VavLIZ = C804830Vaw.LIZ(iLIZIZ);
                                if (abstractC804820VavLIZ instanceof C804810Vau) {
                                    c804810Vau = (C804810Vau) abstractC804820VavLIZ;
                                } else {
                                    c804810Vau = new C804810Vau(iLIZIZ);
                                }
                                c804810Vau.LIZ = strOptString2;
                                c804810Vau.LJFF = System.currentTimeMillis() + (iOptInt * 1000);
                                C804830Vaw.LIZJ(c804810Vau);
                                this.LIZLLL.LJIILJJIL(new C805000VbD<>(c0viv, bundle));
                                C804940Vb7 c804940Vb7 = this.LIZLLL;
                                c804940Vb7.LJIIJ("one_click_login_token_response", C0V1G.LIZIZ(c804940Vb7.LIZLLL(), true, null, null, jCurrentTimeMillis2, null, "china_mobile", null, null, i, c0viv));
                                return;
                            }
                            strOptString = jSONObject.optString(MiPushCommandMessage.KEY_RESULT_CODE);
                        } else {
                            strOptString = jSONObject.optString(MiPushCommandMessage.KEY_RESULT_CODE);
                            str = "unknown";
                            this.LIZLLL.LJIILIIL(strOptString, str, null, "mobile", null, null, i, 2, System.currentTimeMillis() - jCurrentTimeMillis, jSONObject, c0viv);
                        }
                    } else {
                        strOptString = GeckoXAdapter.INVALID_BUCKET_ID;
                    }
                    str = "invalid_response";
                    this.LIZLLL.LJIILIIL(strOptString, str, null, "mobile", null, null, i, 2, System.currentTimeMillis() - jCurrentTimeMillis, jSONObject, c0viv);
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.ac.pla.onekey.carrier.ChinaMobileService", "getAuthToken", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            LJIILIIL(GeckoXAdapter.INVALID_BUCKET_ID, e.getMessage(), null, "mobile", null, null, i, 2, System.currentTimeMillis() - jCurrentTimeMillis, null, c0viv);
        }
    }

    @Override // X.InterfaceC804870Vb0
    public final void LIZIZ(final int i, final C0VIV c0viv) {
        if (!LJI()) {
            LJIIJJI("mobile", null, null, i, "one_click_validate_token_response", 2, c0viv);
            return;
        }
        if (LJIIIIZZ() && !C441920HEl.LIZJ(LIZLLL())) {
            LJIILLIIL(i, 2, c0viv, null, null, "one_click_validate_token_response");
            return;
        }
        if (this.LIZIZ == null) {
            c0viv.LJ(C0V1G.LIZLLL(i, 2, "-3", "sdk_init_error", null));
            LJIIJ("one_click_validate_token_response", C0V1G.LIZIZ(LIZLLL(), false, "-3", "sdk_init_error", 0L, null, "china_mobile", null, null, i, c0viv));
            return;
        }
        LJIIJ("one_click_validate_token_send", C0V1G.LJ(LIZLLL(), "china_mobile", null, null, i, c0viv));
        final long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            this.LIZJ.setOverTime(LJFF(null));
            AuthnHelper authnHelper = this.LIZJ;
            C0VYJ c0vyj = this.LIZIZ;
            authnHelper.mobileAuth(c0vyj.LIZ, c0vyj.LIZIZ, new TokenListener() { // from class: X.0Vb8
                @Override // com.cmic.sso.sdk.auth.TokenListener
                public final void onGetTokenComplete(JSONObject jSONObject) {
                    String strOptString;
                    String str;
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    if (jSONObject != null) {
                        if ("103000".equals(jSONObject.optString(MiPushCommandMessage.KEY_RESULT_CODE))) {
                            if (jSONObject.has("token")) {
                                String strOptString2 = jSONObject.optString("token");
                                String strOptString3 = jSONObject.optString("authType");
                                String strOptString4 = jSONObject.optString("authTypeDes");
                                int iOptInt = jSONObject.optInt("scripExpiresIn");
                                int iOptInt2 = jSONObject.optInt("tokenExpiresIn");
                                Bundle bundle = new Bundle();
                                bundle.putString("access_token", strOptString2);
                                bundle.putString("net_type", "mobile");
                                bundle.putString("carrier_from", "mobile");
                                bundle.putString("authType", strOptString3);
                                bundle.putString("authTypeDes", strOptString4);
                                bundle.putString("scripExpiresIn", String.valueOf(iOptInt));
                                bundle.putString("expires_in", String.valueOf(iOptInt2));
                                bundle.putString("expires_time", String.valueOf(System.currentTimeMillis() + (iOptInt2 * 1000)));
                                bundle.putString("raw_result", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                                bundle.putString("carrier_app_id", this.LIZLLL.LIZIZ.LIZ);
                                AbstractC804820Vav abstractC804820VavLIZ = C804830Vaw.LIZ(NetworkTypeHelper.LIZIZ(this.LIZLLL.LIZLLL()));
                                if (abstractC804820VavLIZ instanceof C804810Vau) {
                                    C804810Vau c804810Vau = (C804810Vau) abstractC804820VavLIZ;
                                    c804810Vau.LJFF = System.currentTimeMillis() + (iOptInt * 1000);
                                    C804830Vaw.LIZJ(c804810Vau);
                                }
                                this.LIZLLL.LJIILJJIL(new C805000VbD<>(c0viv, bundle));
                                C804940Vb7 c804940Vb7 = this.LIZLLL;
                                c804940Vb7.LJIIJ("one_click_validate_token_response", C0V1G.LIZIZ(c804940Vb7.LIZLLL(), true, null, null, jCurrentTimeMillis2, null, "china_mobile", null, null, i, c0viv));
                                return;
                            }
                            strOptString = jSONObject.optString(MiPushCommandMessage.KEY_RESULT_CODE);
                        } else {
                            strOptString = jSONObject.optString(MiPushCommandMessage.KEY_RESULT_CODE);
                            str = "unknown";
                            this.LIZLLL.LJIILIIL(strOptString, str, null, "mobile", null, null, i, 2, System.currentTimeMillis() - jCurrentTimeMillis, jSONObject, c0viv);
                        }
                    } else {
                        strOptString = GeckoXAdapter.INVALID_BUCKET_ID;
                    }
                    str = "invalid_response";
                    this.LIZLLL.LJIILIIL(strOptString, str, null, "mobile", null, null, i, 2, System.currentTimeMillis() - jCurrentTimeMillis, jSONObject, c0viv);
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.ac.pla.onekey.carrier.ChinaMobileService", "getValidateToken", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            LJIILIIL(GeckoXAdapter.INVALID_BUCKET_ID, e.getMessage(), null, "mobile", null, null, i, 2, System.currentTimeMillis() - jCurrentTimeMillis, null, c0viv);
        }
    }

    @Override // X.InterfaceC804870Vb0
    public final void LIZJ(final String str, final String str2, final int i, final C0VIV c0viv) {
        boolean z = true;
        if (this.LIZIZ == null) {
            if (c0viv != null) {
                c0viv.LJ(C0V1G.LIZLLL(i, 1, "-3", "sdk_init_error", null));
            }
            LJIIJ("one_click_number_request_response", C0V1G.LIZIZ(LIZLLL(), false, "-3", "sdk_init_error", 0L, null, "china_mobile", str, str2, i, c0viv));
            return;
        }
        if (!LJI()) {
            LJIIJJI("mobile", str, str2, i, "one_click_number_request_response", 1, c0viv);
            return;
        }
        if (i != 1 && i != 3) {
            z = false;
        }
        if (LJII(false) && !z) {
            LJIIL("mobile", str, str2, i, c0viv);
            return;
        }
        if (LJIIIIZZ() && !C441920HEl.LIZJ(LIZLLL())) {
            LJIILLIIL(i, 1, c0viv, str, str2, "one_click_number_request_response");
            return;
        }
        LJIIJ("one_click_number_request_send", C0V1G.LJ(LIZLLL(), "china_mobile", str, str2, i, c0viv));
        final long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            this.LIZJ.setOverTime(LJFF(str));
            AuthnHelper authnHelper = this.LIZJ;
            C0VYJ c0vyj = this.LIZIZ;
            authnHelper.getPhoneInfo(c0vyj.LIZ, c0vyj.LIZIZ, new TokenListener() { // from class: X.0VbA
                @Override // com.cmic.sso.sdk.auth.TokenListener
                public final void onGetTokenComplete(JSONObject jSONObject) {
                    String strOptString;
                    String strOptString2;
                    C804810Vau c804810Vau;
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    if (jSONObject != null) {
                        if (jSONObject.has("securityphone")) {
                            String strOptString3 = jSONObject.optString("securityphone");
                            int iOptInt = jSONObject.optInt("scripExpiresIn");
                            int iLIZIZ = NetworkTypeHelper.LIZIZ(this.LJFF.LIZLLL());
                            AbstractC804820Vav abstractC804820VavLIZ = C804830Vaw.LIZ(iLIZIZ);
                            if (abstractC804820VavLIZ instanceof C804810Vau) {
                                c804810Vau = (C804810Vau) abstractC804820VavLIZ;
                            } else {
                                c804810Vau = new C804810Vau(iLIZIZ);
                            }
                            c804810Vau.LIZ = strOptString3;
                            c804810Vau.LJFF = System.currentTimeMillis() + (iOptInt * 1000);
                            c804810Vau.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                            C804830Vaw.LIZJ(c804810Vau);
                            this.LJFF.LJIILJJIL(new C805000VbD<>(c0viv, c804810Vau.LJFF()));
                            C804940Vb7 c804940Vb7 = this.LJFF;
                            c804940Vb7.LJIIJ("one_click_number_request_response", C0V1G.LIZIZ(c804940Vb7.LIZLLL(), true, null, null, jCurrentTimeMillis2, null, "china_mobile", str, str2, i, c0viv));
                            return;
                        }
                        strOptString = jSONObject.optString(MiPushCommandMessage.KEY_RESULT_CODE);
                        strOptString2 = jSONObject.optString("resultDesc");
                    } else {
                        strOptString = GeckoXAdapter.INVALID_BUCKET_ID;
                        strOptString2 = "invalid_response";
                    }
                    this.LJFF.LJIILIIL(strOptString, strOptString2, null, "mobile", str, str2, i, 1, System.currentTimeMillis() - jCurrentTimeMillis, jSONObject, c0viv);
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.ac.pla.onekey.carrier.ChinaMobileService", "gphoi", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            LJIILIIL(GeckoXAdapter.INVALID_BUCKET_ID, e.getMessage(), null, "mobile", str, str2, i, 1, System.currentTimeMillis() - jCurrentTimeMillis, null, c0viv);
        }
    }

    public final void LJIILLIIL(int i, int i2, C0VIV c0viv, String str, String str2, String str3) {
        if (c0viv != null) {
            c0viv.LJ(AbstractC804890Vb2.LJ(i, i2, "-7", "no_read_phone_state_permission_error"));
        }
        LJIIJ(str3, C0V1G.LIZIZ(LIZLLL(), false, "-7", "no_read_phone_state_permission_error", 0L, null, "mobile", str, str2, i, c0viv));
    }
}
