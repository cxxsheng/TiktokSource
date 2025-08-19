package X;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import cn.com.chinatelecom.account.api.CtAuth;
import cn.com.chinatelecom.account.api.CtSetting;
import cn.com.chinatelecom.account.api.ResultListener;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.platform.onekey.NetworkTypeHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Vax, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C804840Vax implements InterfaceC799770VIu, InterfaceC804880Vb1 {
    public final Map<String, InterfaceC804870Vb0> LIZ;
    public final Context LIZIZ;
    public final C0VY3 LIZJ;
    public final InterfaceC804650Vae LIZLLL;
    public InterfaceC804870Vb0 LJ;
    public final C804850Vay LJFF;
    public final TransmitHandler LJI;

    @Override // X.InterfaceC804880Vb1
    public final Context getApplicationContext() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC804880Vb1
    public final C0VY3 getConfig() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC804880Vb1
    public final TransmitHandler getHandler() {
        return this.LJI;
    }

    @Override // X.InterfaceC804880Vb1
    public final C804860Vaz getSetting() {
        if (C804860Vaz.LIZIZ == null) {
            synchronized (C804860Vaz.class) {
                if (C804860Vaz.LIZIZ == null) {
                    C804860Vaz.LIZIZ = new C804860Vaz();
                }
            }
        }
        return C804860Vaz.LIZIZ;
    }

    @Override // X.InterfaceC799770VIu
    public final int LJII() throws JSONException {
        int iLIZLLL = NetworkTypeHelper.LIZLLL(this.LIZIZ);
        Context context = this.LIZIZ;
        JSONObject jSONObjectLIZ = C0V1G.LIZ(context);
        try {
            jSONObjectLIZ.put("network", C441920HEl.LIZIZ(iLIZLLL));
            jSONObjectLIZ.put("network_log", NetworkTypeHelper.LIZJ(NetworkTypeHelper.LJ(context)));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.ac.pla.onekey.OnekeyDataHelper", "generateGetNetStatusEvent", "org/json/JSONException", ProfileManager.VERSION);
        }
        onEvent("one_click_network_response", jSONObjectLIZ);
        return iLIZLLL;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x011b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // X.InterfaceC799770VIu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getCarrier() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 448
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C804840Vax.getCarrier():java.lang.String");
    }

    @Override // X.InterfaceC799770VIu
    public final void LJI(C0VIV c0viv) throws JSONException {
        LIZLLL(null, false, c0viv);
    }

    public final InterfaceC804870Vb0 LJIIIIZZ(String str) {
        InterfaceC804870Vb0 interfaceC804870Vb0 = (InterfaceC804870Vb0) ((HashMap) this.LIZ).get(str);
        InterfaceC804870Vb0 interfaceC804870Vb02 = interfaceC804870Vb0;
        if (interfaceC804870Vb0 == null) {
            C804850Vay c804850Vay = this.LJFF;
            c804850Vay.LIZIZ = str;
            interfaceC804870Vb02 = c804850Vay;
        }
        this.LJ = interfaceC804870Vb02;
        return interfaceC804870Vb02;
    }

    @Override // X.InterfaceC799770VIu
    public final void LIZIZ(C0VIV c0viv) throws JSONException {
        Bundle bundleLJI;
        String strLIZJ = NetworkTypeHelper.LIZJ(NetworkTypeHelper.LJ(this.LIZIZ));
        String carrier = getCarrier();
        int iLJII = LJII();
        AbstractC804820Vav abstractC804820VavLIZIZ = C804830Vaw.LIZIZ(this.LIZIZ);
        if (abstractC804820VavLIZIZ != null && (bundleLJI = abstractC804820VavLIZIZ.LJI()) != null) {
            c0viv.LIZ(bundleLJI);
            onEvent("one_click_validate_token_response", C0V1G.LIZIZ(this.LIZIZ, true, null, null, 0L, null, C0V1G.LIZJ(carrier), null, strLIZJ, iLJII, c0viv));
        } else {
            LJIIIIZZ(carrier).LIZIZ(iLJII, c0viv);
        }
    }

    @Override // X.InterfaceC799770VIu
    public final void LJ(C0VIV c0viv) throws JSONException {
        Bundle bundleLJ;
        String strLIZJ = NetworkTypeHelper.LIZJ(NetworkTypeHelper.LJ(this.LIZIZ));
        String carrier = getCarrier();
        int iLJII = LJII();
        AbstractC804820Vav abstractC804820VavLIZIZ = C804830Vaw.LIZIZ(this.LIZIZ);
        if (abstractC804820VavLIZIZ != null && (bundleLJ = abstractC804820VavLIZIZ.LJ()) != null) {
            if (c0viv != null) {
                c0viv.LIZ(bundleLJ);
            }
            onEvent("one_click_login_token_response", C0V1G.LIZIZ(this.LIZIZ, true, null, null, 0L, null, C0V1G.LIZJ(carrier), null, strLIZJ, iLJII, c0viv));
            return;
        }
        LJIIIIZZ(carrier).LIZ(iLJII, c0viv);
    }

    @Override // X.InterfaceC799770VIu
    public final void LIZJ(String str, C0VIV c0viv) throws JSONException {
        LIZLLL(str, false, c0viv);
    }

    @Override // X.InterfaceC804880Vb1
    public void onEvent(String str, JSONObject jSONObject) {
        InterfaceC804650Vae interfaceC804650Vae = this.LIZLLL;
        if (interfaceC804650Vae != null) {
            interfaceC804650Vae.onEvent(str, jSONObject);
        }
    }

    public C804840Vax(Context context, C0VY3 c0vy3) {
        HashMap map = new HashMap();
        this.LIZ = map;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "OnekeyLoginServiceImpl_<init>_mHandler");
        this.LJI = transmitHandler;
        this.LIZIZ = context.getApplicationContext();
        this.LIZJ = c0vy3;
        InterfaceC804650Vae interfaceC804650Vae = c0vy3.LIZ;
        this.LIZLLL = interfaceC804650Vae;
        this.LJFF = new C804850Vay(this);
        map.put("mobile", new C804940Vb7(this, c0vy3.LIZIZ));
        final C0VYK c0vyk = c0vy3.LIZJ;
        map.put("telecom", new AbstractC804890Vb2(this, c0vyk) { // from class: X.0Vb9
            public final C0VYK LIZIZ;

            @Override // X.AbstractC804890Vb2
            public final String LJIILL() {
                return "ct_config";
            }

            {
                this.LIZIZ = c0vyk;
                c0vyk.getClass();
                CtAuth.getInstance().init(LIZLLL(), c0vyk.LIZ, c0vyk.LIZIZ, null);
            }

            @Override // X.InterfaceC804870Vb0
            public final void LIZ(int i, C0VIV c0viv) {
                if (!LJI()) {
                    LJIIJJI("telecom", null, null, i, "one_click_login_token_response", 2, c0viv);
                } else {
                    LJIILLIIL("one_click_login_token_response", null, null, i, c0viv);
                }
            }

            @Override // X.InterfaceC804870Vb0
            public final void LIZIZ(int i, C0VIV c0viv) {
                if (!LJI()) {
                    LJIIJJI("telecom", null, null, i, "one_click_validate_token_response", 2, c0viv);
                } else {
                    LJIILLIIL("one_click_validate_token_response", null, null, i, c0viv);
                }
            }

            @Override // X.InterfaceC804870Vb0
            public final void LIZJ(String str, String str2, int i, C0VIV c0viv) {
                boolean z;
                if (!LJI()) {
                    LJIIJJI("telecom", str, str2, i, "one_click_number_request_response", 1, c0viv);
                    return;
                }
                if (i != 1 && i != 3) {
                    z = false;
                } else {
                    z = true;
                }
                if (LJII(true) && !z) {
                    LJIIL("telecom", str, str2, i, c0viv);
                } else {
                    LJIILLIIL("one_click_number_request_response", str, str2, i, c0viv);
                }
            }

            public final void LJIILLIIL(final String str, String str2, String str3, int i, final C0VIV c0viv) {
                String str4;
                String str5;
                int i2;
                C0V1B c0v1bLIZLLL;
                if (this.LIZIZ == null) {
                    if (c0viv != null) {
                        if (str.equals("one_click_number_request_response")) {
                            c0v1bLIZLLL = C0V1G.LIZLLL(i, 1, "-3", "sdk_init_error", null);
                        } else {
                            c0v1bLIZLLL = C0V1G.LIZLLL(i, 2, "-3", "sdk_init_error", null);
                        }
                        c0viv.LJ(c0v1bLIZLLL);
                    }
                    LJIIJ(str, C0V1G.LIZIZ(LIZLLL(), false, "-3", "sdk_init_error", 0L, null, "china_telecom", str2, str3, i, c0viv));
                    return;
                }
                if (str.equals("one_click_number_request_response")) {
                    str4 = str2;
                    str5 = str3;
                    i2 = i;
                    LJIIJ("one_click_number_request_send", C0V1G.LJ(LIZLLL(), "china_telecom", str4, str5, i2, c0viv));
                } else if (str.equals("one_click_validate_token_response")) {
                    str4 = str2;
                    str5 = str3;
                    i2 = i;
                    LJIIJ("one_click_validate_token_send", C0V1G.LJ(LIZLLL(), "china_telecom", str4, str5, i2, c0viv));
                } else {
                    str4 = str2;
                    str5 = str3;
                    i2 = i;
                    LJIIJ("one_click_login_token_send", C0V1G.LJ(LIZLLL(), "china_telecom", str4, str5, i2, c0viv));
                }
                int iLJFF = (int) LJFF(str4);
                final long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    final String str6 = str4;
                    final String str7 = str5;
                    final int i3 = i2;
                    CtAuth.getInstance().requestPreLogin(new CtSetting(iLJFF, iLJFF, iLJFF), new ResultListener() { // from class: X.0Vb4
                        /* JADX WARN: Removed duplicated region for block: B:37:0x0105  */
                        /* JADX WARN: Removed duplicated region for block: B:39:0x0125  */
                        @Override // cn.com.chinatelecom.account.api.ResultListener
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void onResult(java.lang.String r25) {
                            /*
                                Method dump skipped, instructions count: 325
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C804910Vb4.onResult(java.lang.String):void");
                        }
                    });
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.sd.ac.pla.onekey.carrier.ChinaTelecomService", "getCtInfo", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    if ("one_click_number_request_response".equals(str)) {
                        LJIILIIL(GeckoXAdapter.INVALID_BUCKET_ID, e.getMessage(), null, "telecom_v2", str4, str5, i2, 1, System.currentTimeMillis() - jCurrentTimeMillis, null, c0viv);
                    } else {
                        LJIILIIL(GeckoXAdapter.INVALID_BUCKET_ID, e.getMessage(), null, "telecom_v2", str4, str5, i2, 2, System.currentTimeMillis() - jCurrentTimeMillis, null, c0viv);
                    }
                }
            }
        });
        map.put("unicom", new C804920Vb5(this, c0vy3.LIZLLL));
        NetworkTypeHelper.LIZ = interfaceC804650Vae;
        if (!C441940HEn.LIZIZ) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SIM_STATE_CHANGED");
            if (C441940HEn.LIZ == null) {
                C441940HEn.LIZ = new C441940HEn();
            }
            try {
                if (Build.VERSION.SDK_INT >= 26) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, C441940HEn.LIZ, intentFilter, 0);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, C441940HEn.LIZ, intentFilter);
                }
                C441940HEn.LIZIZ = true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.ac.pla.onekey.SimStateReceive", "reg", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        C441930HEm.LIZ(context);
    }

    @Override // X.InterfaceC799770VIu
    public final void LIZLLL(String str, boolean z, C0VIV c0viv) throws JSONException {
        boolean zOptBoolean;
        AbstractC804820Vav abstractC804820VavLIZIZ;
        Bundle bundleLJFF;
        NetworkTypeHelper.NetworkType networkTypeLJ = NetworkTypeHelper.LJ(this.LIZIZ);
        JSONObject jSONObjectLIZ = getSetting().LIZ("global_config");
        if (jSONObjectLIZ == null) {
            zOptBoolean = false;
        } else {
            zOptBoolean = jSONObjectLIZ.optBoolean("request_above_4g");
        }
        String strLIZJ = NetworkTypeHelper.LIZJ(networkTypeLJ);
        String carrier = getCarrier();
        int iLJII = LJII();
        if (zOptBoolean && networkTypeLJ.getValue() < NetworkTypeHelper.NetworkType.WIFI.getValue()) {
            if (c0viv != null) {
                c0viv.LJ(C0V1G.LIZLLL(iLJII, 1, "-8", "weak_network_error", null));
            }
            onEvent("one_click_number_request_response", C0V1G.LIZIZ(this.LIZIZ, false, "-8", "weak_network_error", 0L, null, C0V1G.LIZJ(carrier), str, strLIZJ, iLJII, c0viv));
        } else {
            if (!z && (abstractC804820VavLIZIZ = C804830Vaw.LIZIZ(this.LIZIZ)) != null && (bundleLJFF = abstractC804820VavLIZIZ.LJFF()) != null) {
                if (c0viv != null) {
                    c0viv.LIZ(bundleLJFF);
                }
                onEvent("one_click_number_request_response", C0V1G.LIZIZ(this.LIZIZ, true, null, null, 0L, null, C0V1G.LIZJ(abstractC804820VavLIZIZ.LIZIZ()), str, strLIZJ, iLJII, c0viv));
                return;
            }
            LJIIIIZZ(carrier).LIZJ(str, strLIZJ, iLJII, c0viv);
        }
    }
}
