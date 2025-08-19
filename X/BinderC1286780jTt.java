package X;

import com.bytedance.apm.thread.AsyncEventManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jTt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class BinderC1286780jTt extends AbstractBinderC1286840jTz {
    @Override // X.InterfaceC1286950jUA
    public final void LJI(String str) {
        if (C1284350jPy.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initCustomMetricBizTrafficStats ");
            sb.append(str);
            C1284320jPv.LIZLLL("APM-Traffic-Detail", StringBuilderCache.release(sb));
        }
        C1287080jUN.LIZ.LJI(str);
    }

    @Override // X.InterfaceC1286950jUA
    public final void LJII(String str) {
        if (C1284350jPy.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stopMetric ");
            sb.append(str);
            C1284320jPv.LIZLLL("APM-Traffic-Detail", StringBuilderCache.release(sb));
        }
        C1286340jTB.LIZ.LJII(str);
    }

    @Override // X.InterfaceC1286950jUA
    public final void LJLIL(String str) {
        if (C1284350jPy.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("httpImageApiTrafficStats ");
            sb.append(str);
            C1284320jPv.LIZLLL("APM-Traffic-Detail", StringBuilderCache.release(sb));
        }
        try {
            final JSONObject jSONObject = new JSONObject(str);
            AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0jUE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1287080jUN.LIZ.LJIIIZ(jSONObject);
                }
            });
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm6.tra6.TrafficTransportService$1", "httpImageApiTrafficStats", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC1286950jUA
    public final void LJIILL(String str, boolean z) {
        if (C1284350jPy.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startMetric ");
            sb.append(str);
            sb.append(", ");
            sb.append(z);
            C1284320jPv.LIZLLL("APM-Traffic-Detail", StringBuilderCache.release(sb));
        }
        C1286340jTB.LIZ.LJIILL(str, z);
    }

    @Override // X.InterfaceC1286950jUA
    public final void LJJIIZ(final String str, String str2) {
        if (C1284350jPy.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("httpApiTrafficStats ");
            sb.append(str);
            sb.append(", ");
            sb.append(str2);
            C1284320jPv.LIZLLL("APM-Traffic-Detail", StringBuilderCache.release(sb));
        }
        try {
            final JSONObject jSONObject = new JSONObject(str2);
            AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0jUF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1287080jUN.LIZ.LIZ(str, jSONObject);
                }
            });
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm6.tra6.TrafficTransportService$1", "httpApiTrafficStats", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC1286950jUA
    public final void LIZJ(long j, String str, String str2) {
        C1287080jUN.LIZ.LIZJ(j, str, str2);
    }

    @Override // X.InterfaceC1286950jUA
    public final void LLILL(long j, String str, String str2, String str3, String str4, String str5) {
        JSONObject jSONObject;
        if (C1284350jPy.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("trafficStats ");
            sb.append(j);
            sb.append(", ");
            sb.append(str);
            sb.append(", ");
            sb.append(str2);
            sb.append(", ");
            sb.append(str3);
            sb.append(", ");
            sb.append(str4);
            sb.append(", ");
            sb.append(str5);
            C1284320jPv.LIZLLL("APM-Traffic-Detail", StringBuilderCache.release(sb));
        }
        JSONObject jSONObject2 = null;
        try {
            jSONObject = new JSONObject(str4);
        } catch (JSONException e) {
            e = e;
            jSONObject = null;
        }
        try {
            jSONObject2 = new JSONObject(str5);
        } catch (JSONException e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.b.apm6.tra6.TrafficTransportService$1", "trafficStats", "org/json/JSONException", ProfileManager.VERSION);
            C1287080jUN.LIZ.LIZIZ(j, str, str2, str3, jSONObject, jSONObject2);
        }
        C1287080jUN.LIZ.LIZIZ(j, str, str2, str3, jSONObject, jSONObject2);
    }
}
