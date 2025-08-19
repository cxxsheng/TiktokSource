package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.client.Response;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12LJ, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12LJ implements C12MZ {
    public final C12LI LIZ = new C12LI();
    public final long LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final List<String> LJ;
    public C19786412Mx<String, List<String>> LJFF;

    @Override // X.C12MZ
    public final void LIZ(Request request, Exception exc) {
        C12LH c12lhAcquire = this.LIZ.acquire();
        C1624730sGy c1624730sGyLIZ = C1624840sH9.LIZ(exc);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(c1624730sGyLIZ.LIZ);
        c12lhAcquire.LIZIZ = StringBuilderCache.release(sb);
        c12lhAcquire.LIZJ = c1624730sGyLIZ.LIZJ;
        c12lhAcquire.LIZ = request.getPath();
        c12lhAcquire.LJFF = System.currentTimeMillis();
        String string = c12lhAcquire.toString();
        C19786412Mx<String, List<String>> c19786412Mx = this.LJFF;
        if (c19786412Mx != null) {
            c19786412Mx.LIZ(string);
        }
        this.LIZ.release(c12lhAcquire);
    }

    @Override // X.C12MZ
    public final void LIZIZ(long j, SsResponse ssResponse, Request request) {
        String strRelease;
        for (String str : this.LJ) {
            if (str != null && request.getPath() != null && request.getPath().startsWith(str)) {
                return;
            }
        }
        Response responseRaw = ssResponse.raw();
        if (responseRaw != null && request != null) {
            C12LH c12lhAcquire = this.LIZ.acquire();
            c12lhAcquire.LJ = j;
            if (responseRaw.getStatus() == 200) {
                strRelease = "0";
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("http-");
                sb.append(responseRaw.getStatus());
                strRelease = StringBuilderCache.release(sb);
            }
            c12lhAcquire.LIZIZ = strRelease;
            List<Header> headers = responseRaw.getHeaders();
            if (headers != null && !headers.isEmpty()) {
                Iterator<Header> it = headers.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Header next = it.next();
                    if (next != null && "x-tt-Logid".equalsIgnoreCase(next.getName())) {
                        c12lhAcquire.LIZLLL = next.getValue();
                        break;
                    }
                }
            }
            c12lhAcquire.LIZ = request.getPath();
            Object objBody = ssResponse.body();
            if (objBody instanceof C1430760nE7) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("");
                sb2.append(((C1430760nE7) objBody).statusCode);
                c12lhAcquire.LIZIZ = StringBuilderCache.release(sb2);
            } else if (objBody instanceof C288390BBy) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("");
                sb3.append(((C288390BBy) objBody).LIZ);
                c12lhAcquire.LIZIZ = StringBuilderCache.release(sb3);
            }
            if (objBody instanceof C1449230nhu) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("");
                sb4.append(((C1449230nhu) objBody).LIZ);
                c12lhAcquire.LIZIZ = StringBuilderCache.release(sb4);
            }
            String string = c12lhAcquire.toString();
            C19786412Mx<String, List<String>> c19786412Mx = this.LJFF;
            if (c19786412Mx != null) {
                c19786412Mx.LIZ(string);
            }
            this.LIZ.release(c12lhAcquire);
        }
    }

    public C12LJ(long j, long j2, long j3, List<String> list) {
        this.LJ = list;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = j3;
        this.LJFF = new C19786412Mx<>(j, new C12LM() { // from class: X.12LK
            @Override // X.C12LM
            public final boolean accept(Object obj) throws JSONException {
                C12LJ c12lj = this.LIZ;
                List list2 = (List) obj;
                c12lj.getClass();
                boolean z = false;
                if (list2.size() < c12lj.LIZLLL) {
                    return false;
                }
                if (!list2.isEmpty()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("update net work events; size=");
                    sb.append(list2.size());
                    sb.append(", isMainThread=");
                    if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
                        z = true;
                    }
                    sb.append(z);
                    ALogger.i("tracing_monitor_interceptor", StringBuilderCache.release(sb));
                    int size = list2.size();
                    JSONArray jSONArray = new JSONArray();
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        jSONArray.put(it.next());
                    }
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    JSONObject jSONObject3 = new JSONObject();
                    try {
                        jSONObject.put("network_log", jSONArray);
                        jSONObject2.put("count", size);
                        jSONObject3.put("interval", String.valueOf(c12lj.LIZIZ));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.n.im.mon.apm.det39", "up", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("upload network logs failed; err=");
                        sb2.append(e.getMessage());
                        ALogger.w("tracing_monitor_interceptor", StringBuilderCache.release(sb2));
                    }
                    LiveTracingMonitor.LJ("ttlive_network_apm", LiveTracingMonitor.EventModule.NETWORK, jSONObject3, jSONObject2, jSONObject);
                }
                return true;
            }
        }, new C12N0() { // from class: X.12LL
            @Override // X.C12N0
            public final Object LIZ(Object obj, Object obj2) {
                C12LJ c12lj = this.LIZ;
                List linkedList = (List) obj2;
                c12lj.getClass();
                if (linkedList == null) {
                    linkedList = new LinkedList();
                }
                if (linkedList.size() <= c12lj.LIZJ) {
                    linkedList.add(obj);
                }
                return linkedList;
            }
        });
    }
}
