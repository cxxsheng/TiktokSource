package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.network.exception.ApiException;
import com.bytedance.android.gamecp.base.network.exception.ApiServerException;
import com.bytedance.android.gamecp.base.network.exception.CustomApiServerException;
import com.bytedance.android.gamecp.base.network.exception.NetworkErrorException;
import com.bytedance.android.gamecp.common.monitor.LiveTracingMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.client.Response;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12L4, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12L4 implements C12LC {
    public final C12LA LIZ = new C12LA();
    public final long LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final List<String> LJ;
    public C19786312Mw<String, List<String>> LJFF;

    @Override // X.C12LC
    public final void LIZ(Request request, Exception exc) {
        C12L7 c12l7Acquire = this.LIZ.acquire();
        C12LF c12lf = new C12LF();
        c12lf.LIZ = -1;
        if (exc instanceof CustomApiServerException) {
            CustomApiServerException customApiServerException = (CustomApiServerException) exc;
            c12lf.LIZ = customApiServerException.getErrorCode();
            customApiServerException.getXTtLogId();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CustomApiServerException(");
            sb.append(customApiServerException.getErrorMsg());
            sb.append(")");
            c12lf.LIZIZ = StringBuilderCache.release(sb);
        } else if (exc instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) exc;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ApiServerException(");
            sb2.append(apiServerException.getErrorMsg());
            sb2.append(")");
            c12lf.LIZIZ = StringBuilderCache.release(sb2);
            c12lf.LIZ = apiServerException.getErrorCode();
        } else if (exc instanceof ApiException) {
            ApiException apiException = (ApiException) exc;
            c12lf.LIZ = apiException.getErrorCode();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("ApiException(");
            sb3.append(apiException.getMessage());
            sb3.append(")");
            c12lf.LIZIZ = StringBuilderCache.release(sb3);
        } else if (exc instanceof NetworkErrorException) {
            NetworkErrorException networkErrorException = (NetworkErrorException) exc;
            c12lf.LIZ = networkErrorException.getStatusCode();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("NetworkErrorException(");
            sb4.append(networkErrorException.getMessage());
            sb4.append(")");
            c12lf.LIZIZ = StringBuilderCache.release(sb4);
        } else if (exc instanceof IOException) {
            c12lf.LIZ = 103;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("IOException(");
            sb5.append(exc.getMessage());
            sb5.append(")");
            c12lf.LIZIZ = StringBuilderCache.release(sb5);
        } else {
            c12lf.LIZIZ = exc.getMessage();
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("");
        sb6.append(c12lf.LIZ);
        c12l7Acquire.LIZIZ = StringBuilderCache.release(sb6);
        c12l7Acquire.LIZJ = c12lf.LIZIZ;
        c12l7Acquire.LIZ = request.getPath();
        c12l7Acquire.LJFF = System.currentTimeMillis();
        String string = c12l7Acquire.toString();
        C19786312Mw<String, List<String>> c19786312Mw = this.LJFF;
        if (c19786312Mw != null) {
            c19786312Mw.LIZ(string);
        }
        this.LIZ.release(c12l7Acquire);
    }

    @Override // X.C12LC
    public final void LIZIZ(long j, SsResponse ssResponse, Request request) {
        String strRelease;
        for (String str : this.LJ) {
            if (str != null && request.getPath() != null && request.getPath().startsWith(str)) {
                return;
            }
        }
        Response responseRaw = ssResponse.raw();
        if (responseRaw != null && request != null) {
            C12L7 c12l7Acquire = this.LIZ.acquire();
            c12l7Acquire.LJ = j;
            if (responseRaw.getStatus() == 200) {
                strRelease = "0";
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("http-");
                sb.append(responseRaw.getStatus());
                strRelease = StringBuilderCache.release(sb);
            }
            c12l7Acquire.LIZIZ = strRelease;
            List<Header> headers = responseRaw.getHeaders();
            if (headers != null && !headers.isEmpty()) {
                Iterator<Header> it = headers.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Header next = it.next();
                    if (next != null && "x-tt-Logid".equalsIgnoreCase(next.getName())) {
                        c12l7Acquire.LIZLLL = next.getValue();
                        break;
                    }
                }
            }
            c12l7Acquire.LIZ = request.getPath();
            Object objBody = ssResponse.body();
            if (objBody instanceof C19759312Cm) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("");
                sb2.append(((C19759312Cm) objBody).LIZ);
                c12l7Acquire.LIZIZ = StringBuilderCache.release(sb2);
            } else if (objBody instanceof C12J1) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("");
                sb3.append(((C12J1) objBody).LIZ);
                c12l7Acquire.LIZIZ = StringBuilderCache.release(sb3);
            }
            if (objBody instanceof C12J2) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("");
                sb4.append(((C12J2) objBody).LIZ);
                c12l7Acquire.LIZIZ = StringBuilderCache.release(sb4);
            }
            String string = c12l7Acquire.toString();
            C19786312Mw<String, List<String>> c19786312Mw = this.LJFF;
            if (c19786312Mw != null) {
                c19786312Mw.LIZ(string);
            }
            this.LIZ.release(c12l7Acquire);
        }
    }

    public C12L4(long j, long j2, long j3, List<String> list) {
        this.LJ = list;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = j3;
        this.LJFF = new C19786312Mw<>(j, new C12LG() { // from class: X.12L5
            @Override // X.C12LG
            public final boolean accept(Object obj) throws JSONException {
                C12L4 c12l4 = this.LIZ;
                List list2 = (List) obj;
                c12l4.getClass();
                boolean z = false;
                if (list2.size() < c12l4.LIZLLL) {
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
                    C1EWE.LIZIZ(4, "tracing_monitor_interceptor", StringBuilderCache.release(sb));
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
                        jSONObject3.put("interval", String.valueOf(c12l4.LIZIZ));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.g.com.n.biz.im.mon.apm.det39", "up", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("upload network logs failed; err=");
                        sb2.append(e.getMessage());
                        C1EWE.LIZIZ(5, "tracing_monitor_interceptor", StringBuilderCache.release(sb2));
                    }
                    LiveTracingMonitor.LIZJ("ttlive_network_apm", LiveTracingMonitor.EventModule.NETWORK, jSONObject3, jSONObject2, jSONObject);
                }
                return true;
            }
        }, new InterfaceC19786612Mz() { // from class: X.12LB
            @Override // X.InterfaceC19786612Mz
            public final Object LIZ(Object obj, Object obj2) {
                C12L4 c12l4 = this.LIZ;
                List linkedList = (List) obj2;
                c12l4.getClass();
                if (linkedList == null) {
                    linkedList = new LinkedList();
                }
                if (linkedList.size() <= c12l4.LIZJ) {
                    linkedList.add(obj);
                }
                return linkedList;
            }
        });
    }
}
