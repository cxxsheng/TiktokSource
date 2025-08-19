package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1A6H, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A6H {
    public final JSONObject LIZ = new JSONObject();
    public final List<C1A6P> LIZIZ = new ArrayList();
    public final C1A6M LIZJ = new C1A6M();
    public final C1A6L LIZLLL = new C1A6L();
    public final C1A6N LJ = new C1A6N();
    public final C1A6I LJFF = new C1A6I();
    public final C1A6K LJI = new C1A6K();
    public final C1A6J LJII = new C1A6J();

    public final String toString() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (!((ArrayList) this.LIZIZ).isEmpty()) {
            JSONArray jSONArray = new JSONArray();
            Iterator it = ((ArrayList) this.LIZIZ).iterator();
            while (it.hasNext()) {
                jSONArray.put(((C1A6P) it.next()).LIZ);
            }
            try {
                jSONObject.put("address_list", jSONArray);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.agent.instrumentation.okhttp3.OkHttpRecord", "fillDnsInfo", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        try {
            this.LIZ.put("dns", jSONObject);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.apm.agent.instrumentation.okhttp3.OkHttpRecord", "fillDnsInfo", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("remote", this.LIZJ.LIZ);
            jSONObject2.put("remote_host", this.LIZJ.LIZIZ);
            jSONObject2.put("remote_port", this.LIZJ.LIZJ);
            jSONObject2.put("socket_reused", this.LIZJ.LIZLLL);
        } catch (JSONException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.apm.agent.instrumentation.okhttp3.OkHttpRecord", "fillSocketInfo", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
        }
        try {
            this.LIZ.put("socket", jSONObject2);
        } catch (JSONException e4) {
            CatcherTrace.reportThrowable(e4, "c.b.apm.agent.instrumentation.okhttp3.OkHttpRecord", "fillSocketInfo", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
        }
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("code", this.LIZLLL.LIZ);
            jSONObject3.put("sent_bytes", this.LIZLLL.LIZIZ);
            jSONObject3.put("received_bytes", this.LIZLLL.LIZJ);
            jSONObject3.put("via_proxy", this.LIZLLL.LIZLLL);
            jSONObject3.put("network_accessed", this.LIZLLL.LJ);
        } catch (JSONException e5) {
            CatcherTrace.reportThrowable(e5, "c.b.apm.agent.instrumentation.okhttp3.OkHttpRecord", "fillResponse", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
        }
        try {
            this.LIZ.put("response", jSONObject3);
        } catch (JSONException e6) {
            CatcherTrace.reportThrowable(e6, "c.b.apm.agent.instrumentation.okhttp3.OkHttpRecord", "fillResponse", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
        }
        JSONObject jSONObject4 = new JSONObject();
        JSONObject jSONObject5 = new JSONObject();
        try {
            jSONObject5.put("duration", this.LJ.LIZIZ);
            jSONObject5.put("request_sent_time", this.LJ.LIZJ);
            jSONObject5.put("response_recv_time", this.LJ.LIZLLL);
            jSONObject5.put("start_time", this.LJ.LIZ);
            jSONObject4.put("request", jSONObject5);
        } catch (JSONException e7) {
            CatcherTrace.reportThrowable(e7, "c.b.apm.agent.instrumentation.okhttp3.OkHttpRecord", "dealTime", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e7);
        }
        JSONObject jSONObject6 = new JSONObject();
        try {
            jSONObject6.put("edge", this.LJFF.LJIIIIZZ);
            jSONObject6.put("ttfb", this.LJFF.LJ);
            jSONObject6.put("rtt", this.LJFF.LJIIJJI);
            jSONObject6.put("inner", this.LJFF.LJIIJ);
            jSONObject6.put("cdn_hit_cache", this.LJFF.LJII);
            jSONObject6.put("origin", this.LJFF.LJIIIZ);
            this.LJFF.getClass();
            jSONObject6.put("proxy", -3);
            jSONObject6.put("dns", this.LJFF.LIZ);
            jSONObject6.put("tcp", this.LJFF.LIZIZ);
            jSONObject6.put("ssl", this.LJFF.LIZJ);
            jSONObject6.put("send", this.LJFF.LIZLLL);
            jSONObject6.put("header_recv", this.LJFF.LJFF);
            jSONObject6.put("body_recv", this.LJFF.LJI);
            jSONObject4.put("detailed_duration", jSONObject6);
        } catch (JSONException e8) {
            CatcherTrace.reportThrowable(e8, "c.b.apm.agent.instrumentation.okhttp3.OkHttpRecord", "dealTime", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e8);
        }
        try {
            this.LIZ.put("timing", jSONObject4);
        } catch (JSONException e9) {
            CatcherTrace.reportThrowable(e9, "c.b.apm.agent.instrumentation.okhttp3.OkHttpRecord", "dealTime", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e9);
        }
        JSONObject jSONObject7 = new JSONObject();
        try {
            this.LJI.getClass();
            jSONObject7.put("libcore", "okhttp");
            jSONObject7.put("version", this.LJI.LIZ);
            jSONObject7.put("is_main_process", this.LJI.LIZIZ);
        } catch (JSONException e10) {
            CatcherTrace.reportThrowable(e10, "c.b.apm.agent.instrumentation.okhttp3.OkHttpRecord", "dealOther", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e10);
        }
        try {
            this.LIZ.put("other", jSONObject7);
        } catch (JSONException e11) {
            CatcherTrace.reportThrowable(e11, "c.b.apm.agent.instrumentation.okhttp3.OkHttpRecord", "dealOther", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e11);
        }
        JSONObject jSONObject8 = new JSONObject();
        try {
            jSONObject8.put("x-tt-content-encoding", this.LJII.LIZLLL);
            jSONObject8.put("x-tt-trace-host", this.LJII.LIZIZ);
            jSONObject8.put("x-tt-trace-id", this.LJII.LIZ);
            jSONObject8.put("x-tt-trace-tag", this.LJII.LIZJ);
            JSONArray jSONArray2 = new JSONArray();
            Iterator it2 = ((ArrayList) this.LJII.LJ).iterator();
            while (it2.hasNext()) {
                jSONArray2.put(it2.next());
            }
            jSONObject8.put("server-timing", jSONArray2);
        } catch (JSONException e12) {
            CatcherTrace.reportThrowable(e12, "c.b.apm.agent.instrumentation.okhttp3.OkHttpRecord", "dealHeader", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e12);
        }
        try {
            this.LIZ.put("header", jSONObject8);
        } catch (JSONException e13) {
            CatcherTrace.reportThrowable(e13, "c.b.apm.agent.instrumentation.okhttp3.OkHttpRecord", "dealHeader", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e13);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.LIZ);
    }
}
