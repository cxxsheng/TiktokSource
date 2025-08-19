package X;

import Y.ACallableS431S0100000_44;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Header;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.net.CommonApi;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18ka, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21414918ka implements InterfaceC1506370pC4 {
    public final JsMsg LIZ;
    public final TransmitHandler LIZIZ;
    public final IESJsBridge LIZJ;
    public final InterfaceC1506450pCC LIZLLL;
    public final InterfaceC1507720pEF LJ;
    public C803810VYi LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;
    public JSONObject LJIIIZ;
    public JSONObject LJIIJ;
    public List<Header> LJIIL;
    public String LJIILIIL;
    public final CommonApi LJIIJJI = (CommonApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(CommonApi.class);
    public Exception LJIILJJIL = null;
    public final ACallableS431S0100000_44 LJIILL = new ACallableS431S0100000_44(this, 25);
    public final ACallableS431S0100000_44 LJIILLIIL = new ACallableS431S0100000_44(this, 26);
    public final ACallableS431S0100000_44 LJIIZILJ = new ACallableS431S0100000_44(this, 27);
    public final ACallableS431S0100000_44 LJIJ = new ACallableS431S0100000_44(this, 28);

    @Override // X.InterfaceC1506370pC4
    public final void execute() {
        JsMsg jsMsg = this.LIZ;
        this.LJI = jsMsg.callback_id;
        JSONObject jSONObject = jsMsg.params;
        this.LJII = jSONObject.optString("url", "");
        this.LJIIIIZZ = jSONObject.optString("method", FetchV3Method.METHOD_GET);
        this.LJIIIZ = jSONObject.optJSONObject("params");
        this.LJIIJ = jSONObject.optJSONObject("data");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("header");
        if (jSONObjectOptJSONObject != null) {
            this.LJIIL = new ArrayList();
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String strOptString = jSONObjectOptJSONObject.optString(next);
                if (!TextUtils.isEmpty(strOptString)) {
                    ((ArrayList) this.LJIIL).add(new Header(next, strOptString));
                    if ("content-type".equalsIgnoreCase(next)) {
                        this.LJIILIIL = strOptString;
                    }
                }
            }
        }
        this.LJFF = new C803810VYi();
        if (FetchV3Method.METHOD_GET.equalsIgnoreCase(this.LJIIIIZZ)) {
            C1008460cEz.LIZIZ().LIZ(this.LIZIZ, this.LJIILL, 25);
            return;
        }
        if ("post".equalsIgnoreCase(this.LJIIIIZZ)) {
            C1008460cEz.LIZIZ().LIZ(this.LIZIZ, this.LJIILLIIL, 32);
        } else if ("put".equalsIgnoreCase(this.LJIIIIZZ)) {
            C1008460cEz.LIZIZ().LIZ(this.LIZIZ, this.LJIIZILJ, 33);
        } else {
            if (!"delete".equalsIgnoreCase(this.LJIIIIZZ)) {
                return;
            }
            C1008460cEz.LIZIZ().LIZ(this.LIZIZ, this.LJIJ, 34);
        }
    }

    public final String LIZJ(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Header header = (Header) it.next();
            if ("x-tt-logid".equals(header.getName().toLowerCase())) {
                return header.getValue();
            }
        }
        return "";
    }

    public final String LIZIZ(String str) {
        if (NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            ArrayList arrayList = new ArrayList();
            if (!C619602Nb.LIZ(this.LJIIL)) {
                Iterator it = ((ArrayList) this.LJIIL).iterator();
                while (it.hasNext()) {
                    Header header = (Header) it.next();
                    arrayList.add(new Header(header.getName(), header.getValue()));
                }
            }
            return (String) Api.LJIIIIZZ(this.LJIIJJI.doDelete(str, 0, arrayList).execute().body(), C535690Ksu.LIZ, null, str);
        }
        throw new IOException();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZ(java.lang.String r6, org.json.JSONObject r7) {
        /*
            r5 = this;
            X.0nU4 r4 = new X.0nU4
            r4.<init>(r6)
            if (r7 == 0) goto L21
            java.util.Iterator r2 = r7.keys()
        Lb:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L21
            java.lang.Object r1 = r2.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r0 = ""
            java.lang.String r0 = r7.optString(r1, r0)
            r4.LIZLLL(r1, r0)
            goto Lb
        L21:
            X.0VYi r0 = r5.LJFF
            if (r0 == 0) goto L5f
            java.util.Map r1 = r0.LIZ()
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L5f
            java.util.Set r0 = r1.entrySet()
            java.util.Iterator r3 = r0.iterator()
        L37:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L5f
            java.lang.Object r0 = r3.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r2 = r0.getKey()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r1 = r0.getValue()
            java.lang.String r1 = (java.lang.String) r1
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L37
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L37
            r4.LIZLLL(r2, r1)
            goto L37
        L5f:
            java.util.List<X.1HuM> r1 = r4.LIZ
            java.lang.String r2 = "request_tag_from"
            if (r1 == 0) goto L8a
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L8a
            java.util.Iterator r1 = r1.iterator()
        L71:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L8a
            java.lang.Object r0 = r1.next()
            X.1HuM r0 = (X.C2376871HuM) r0
            java.lang.String r0 = r0.a
            boolean r0 = r2.equalsIgnoreCase(r0)
            if (r0 == 0) goto L71
        L85:
            java.lang.String r0 = r4.LJ()
            return r0
        L8a:
            java.lang.String r0 = "h5"
            r4.LIZLLL(r2, r0)
            goto L85
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21414918ka.LIZ(java.lang.String, org.json.JSONObject):java.lang.String");
    }

    public final void LIZLLL(int i, String str, String str2, JSONObject jSONObject) {
        try {
            jSONObject.put("code", 0);
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errCode", i);
                jSONObject2.put("message", str);
                jSONObject2.put("prompts", str2);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.web.j.fet1.pro19", "seres1incompar2", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            jSONObject.put("response", jSONObject2);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.web.j.fet1.pro19", "res1ertfroendwra1", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }

    public C21414918ka(JsMsg jsMsg, JSONObject jSONObject, IESJsBridge iESJsBridge, InterfaceC1506450pCC interfaceC1506450pCC, InterfaceC1507720pEF interfaceC1507720pEF) {
        this.LIZ = jsMsg;
        this.LIZJ = iESJsBridge;
        this.LIZLLL = interfaceC1506450pCC;
        this.LJ = interfaceC1507720pEF;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), new Handler.Callback() { // from class: X.18kb
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    return LIZ(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final boolean LIZ(Message message) {
                JSONObject jSONObjectOptJSONObject;
                int i = message.what;
                if (i == 25 || i == 32 || i == 33 || i == 34) {
                    Object obj = message.obj;
                    if (obj == null) {
                        return true;
                    }
                    try {
                        JSONObject jSONObject2 = (JSONObject) obj;
                        C21414918ka c21414918ka = this.a;
                        if (c21414918ka.LJ != null) {
                            C1552090qNo c1552090qNo = new C1552090qNo(c21414918ka.LJIIIIZZ, c21414918ka.LIZ(c21414918ka.LJII, c21414918ka.LJIIIZ), this.a.LJIIJ);
                            if (jSONObject2 != null && jSONObject2.has("response")) {
                                jSONObjectOptJSONObject = jSONObject2.optJSONObject("response");
                            } else {
                                jSONObjectOptJSONObject = null;
                            }
                            C21414918ka c21414918ka2 = this.a;
                            c21414918ka2.LJ.LIZ(c1552090qNo, new C1552080qNn(c21414918ka2.LJIILJJIL, jSONObjectOptJSONObject));
                        }
                        C21414918ka c21414918ka3 = this.a;
                        if (c21414918ka3.LIZJ != null && !TextUtils.isEmpty(c21414918ka3.LJI)) {
                            C21414918ka c21414918ka4 = this.a;
                            c21414918ka4.LIZJ.invokeJsCallback(c21414918ka4.LJI, jSONObject2);
                            return false;
                        }
                        InterfaceC1506450pCC interfaceC1506450pCC2 = this.a.LIZLLL;
                        if (interfaceC1506450pCC2 != null) {
                            interfaceC1506450pCC2.LIZ(jSONObject2);
                            return false;
                        }
                        return false;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.web.j.fet1.ProxySendJsRequestHelper$5", "com_ss_android_ugc_aweme_web_jsbridge_fetch_ProxySendJsRequestHelper$5_fork_by_async_handleMessage", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return false;
                    }
                }
                return false;
            }
        });
        QmiHandler.setName2(transmitHandler, "ProxySendJsRequestHelper_<init>_mHandler");
        this.LIZIZ = transmitHandler;
    }
}
