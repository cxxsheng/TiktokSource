package X;

import android.text.TextUtils;
import com.bytedance.frameworks.baselib.network.http.NetworkParams;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.IMetricsCollect;
import com.bytedance.retrofit2.IRequestInfo;
import com.bytedance.ttnet.http.HttpRequestInfo;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.13lU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20146513lU {
    public final Call<?> LIZ;
    public final okhttp3.Call LIZIZ;
    public final C20146813lX LIZJ;
    public C20146713lW LIZLLL;
    public long LJ;
    public long LJFF;
    public boolean LJI;

    public final String LIZJ(Exception exc) {
        C20146713lW c20146713lW;
        String requestLog;
        if (this.LIZ != null && (c20146713lW = this.LIZLLL) != null) {
            try {
                if (c20146713lW.d == null && (exc instanceof CronetIOException)) {
                    requestLog = ((CronetIOException) exc).getRequestLog();
                } else {
                    requestLog = null;
                }
                if (TextUtils.isEmpty(requestLog) && this.LIZLLL.d != null) {
                    Call<?> call = this.LIZ;
                    if (call instanceof IMetricsCollect) {
                        ((IMetricsCollect) call).doCollect();
                        Object extraInfo = this.LIZLLL.d.raw().getExtraInfo();
                        if (extraInfo instanceof HttpRequestInfo) {
                            return ((HttpRequestInfo) extraInfo).requestLog;
                        }
                    }
                }
                return requestLog;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public C20146513lU(Call<?> call, C20146813lX c20146813lX) {
        this.LIZ = call;
        this.LIZJ = c20146813lX;
    }

    public C20146513lU(okhttp3.Call call, C20146813lX c20146813lX) {
        this.LIZIZ = call;
        this.LIZJ = c20146813lX;
    }

    public final void LIZ(int i, Throwable th) {
        C20118113gu c20118113gu;
        C20147113la c20147113la = C20147613lf.LIZ;
        String str = this.LIZJ.LIZ;
        if (str == null) {
            c20147113la.getClass();
            c20118113gu = null;
        } else {
            c20118113gu = c20147113la.LIZIZ.get(str);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C20147413ld c20147413ld = new C20147413ld();
        long j = this.LJ;
        c20147413ld.requestStart = j;
        c20147413ld.responseBack = this.LJFF;
        c20147413ld.requestEnd = jCurrentTimeMillis;
        c20147413ld.LIZJ = i;
        if (c20118113gu != null) {
            c20147413ld.remoteIp = c20118113gu.LJI;
        }
        if (th == null) {
            NetworkParams.monitorApiSample(jCurrentTimeMillis - j, j, this.LIZJ.LIZ, this.LIZLLL.LIZIZ("X-TT-LOGID", ""), c20147413ld);
        } else {
            NetworkParams.monitorApiError(jCurrentTimeMillis - j, j, this.LIZJ.LIZ, this.LIZLLL.LIZIZ("X-TT-LOGID", ""), c20147413ld, th);
        }
    }

    public final void LIZIZ(int i, String str, Throwable th) throws JSONException {
        C20147413ld c20147413ld;
        JSONObject jSONObject;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Call<?> call = this.LIZ;
        if (call instanceof IMetricsCollect) {
            ((IMetricsCollect) call).doCollect();
        }
        Object extraInfo = this.LIZLLL.d.raw().getExtraInfo();
        if (extraInfo instanceof C20147413ld) {
            c20147413ld = (C20147413ld) extraInfo;
            c20147413ld.requestStart = this.LJ;
            c20147413ld.responseBack = this.LJFF;
            c20147413ld.requestEnd = jCurrentTimeMillis;
            c20147413ld.LIZJ = i;
        } else {
            c20147413ld = null;
        }
        if (th == null) {
            long j = this.LJ;
            NetworkParams.monitorApiSample(jCurrentTimeMillis - j, j, this.LIZJ.LIZ, this.LIZLLL.LIZIZ("X-TT-LOGID", ""), c20147413ld);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("api_succeed, from: ");
            sb.append(str);
            sb.append(", cost: ");
            sb.append(jCurrentTimeMillis - this.LJ);
            sb.append(", netInfo: ");
            sb.append(c20147413ld);
            sb.append(", url: ");
            sb.append(this.LIZJ.LIZ);
            C13VE.LJ("HttpCall", StringBuilderCache.release(sb), null);
            return;
        }
        if (c20147413ld == null) {
            Call<?> call2 = this.LIZ;
            if (call2 instanceof IRequestInfo) {
                Object requestInfo = ((IRequestInfo) call2).getRequestInfo();
                if (requestInfo instanceof C20147413ld) {
                    c20147413ld = (C20147413ld) requestInfo;
                    c20147413ld.requestStart = this.LJ;
                    c20147413ld.responseBack = this.LJFF;
                    c20147413ld.requestEnd = jCurrentTimeMillis;
                    c20147413ld.LIZJ = i;
                }
            }
        }
        if (c20147413ld != null && (jSONObject = c20147413ld.extraInfo) != null) {
            String message = th.getMessage();
            TransmitHandler transmitHandler = C20146313lS.LIZ;
            try {
                jSONObject.put("ex", message);
            } catch (JSONException unused) {
            }
        }
        if (c20147413ld != null && (th instanceof CronetIOException)) {
            c20147413ld.requestLog = ((CronetIOException) th).getRequestLog();
        }
        long j2 = this.LJ;
        NetworkParams.monitorApiError(jCurrentTimeMillis - j2, j2, this.LIZJ.LIZ, this.LIZLLL.LIZIZ("X-TT-LOGID", ""), c20147413ld, th);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("api_error, from: ");
        sb2.append(str);
        sb2.append(", cost: ");
        sb2.append(jCurrentTimeMillis - this.LJ);
        sb2.append(", netInfo: ");
        sb2.append(c20147413ld);
        sb2.append(", url: ");
        sb2.append(this.LIZJ.LIZ);
        sb2.append(", error: ");
        sb2.append(th.getMessage());
        C13VE.LIZJ("HttpCall", StringBuilderCache.release(sb2), null);
    }
}
