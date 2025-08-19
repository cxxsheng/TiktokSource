package X;

import android.net.Uri;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.frameworks.baselib.network.http.util.LRUCache;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.facebook.common.util.UriUtil;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoImageRequestOpt;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0zDr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1891880zDr {
    public static volatile C1891880zDr LJFF;
    public volatile LRUCache<String, Retrofit> LIZ = new LRUCache<>(10);
    public volatile List<Interceptor> LIZIZ = new ArrayList(1);
    public volatile int LIZJ;
    public volatile ArrayList<Integer> LIZLLL;
    public volatile ArrayList<Integer> LJ;

    public static C1891880zDr LIZLLL() {
        if (LJFF == null) {
            synchronized (C1891880zDr.class) {
                if (LJFF == null) {
                    LJFF = new C1891880zDr();
                }
            }
        }
        return LJFF;
    }

    public C1891880zDr() {
        ((ArrayList) this.LIZIZ).add(new Interceptor() { // from class: X.0zDq
            /* JADX WARN: Code restructure failed: missing block: B:47:0x00b5, code lost:
            
                return r10;
             */
            @Override // com.bytedance.retrofit2.intercept.Interceptor
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final com.bytedance.retrofit2.SsResponse intercept(com.bytedance.retrofit2.intercept.Interceptor.Chain r13) throws java.lang.Exception {
                /*
                    r12 = this;
                    java.lang.String r9 = "1"
                    java.lang.String r8 = "java/lang/Exception"
                    java.lang.String r7 = "int"
                    java.lang.String r6 = "c.s.a.u.aw.ima.ImageNetRetryManager$1"
                    r5 = 0
                    r4 = 0
                    r2 = -1
                    r3 = r5
                Lc:
                    com.bytedance.retrofit2.client.Request r10 = r13.request()     // Catch: java.lang.Exception -> L69
                    if (r3 != 0) goto L2f
                    java.lang.Object r1 = r10.getExtraInfo()     // Catch: java.lang.Exception -> L69
                    boolean r0 = r1 instanceof X.C1891510zDG     // Catch: java.lang.Exception -> L69
                    if (r0 == 0) goto L28
                    X.0zDG r1 = (X.C1891510zDG) r1     // Catch: java.lang.Exception -> L69
                    java.util.List<android.net.Uri> r5 = r1.LIZ     // Catch: java.lang.Exception -> L25
                    if (r5 == 0) goto L2d
                    int r2 = r5.size()     // Catch: java.lang.Exception -> L25
                    goto L2e
                L25:
                    r10 = move-exception
                    r3 = r1
                    goto L6a
                L28:
                    X.0zDG r1 = new X.0zDG     // Catch: java.lang.Exception -> L69
                    r1.<init>()     // Catch: java.lang.Exception -> L69
                L2d:
                    r2 = 0
                L2e:
                    r3 = r1
                L2f:
                    if (r4 <= 0) goto L3a
                    X.0zDr r0 = r12.a     // Catch: java.lang.Exception -> L69
                    r0.getClass()     // Catch: java.lang.Exception -> L69
                    com.bytedance.retrofit2.client.Request r10 = X.C1891880zDr.LIZ(r13, r4, r5)     // Catch: java.lang.Exception -> L69
                L3a:
                    X.0zDr r0 = r12.a     // Catch: java.lang.Exception -> L69
                    int r0 = r0.LIZJ(r4, r2)     // Catch: java.lang.Exception -> L69
                    long r0 = (long) r0     // Catch: java.lang.Exception -> L69
                    r3.timeout_connect = r0     // Catch: java.lang.Exception -> L69
                    r3.timeout_read = r0     // Catch: java.lang.Exception -> L69
                    r10.setExtraInfo(r3)     // Catch: java.lang.Exception -> L69
                    com.bytedance.retrofit2.SsResponse r10 = r13.proceed(r10)     // Catch: java.lang.Exception -> L69
                    if (r10 == 0) goto Lb5
                    com.bytedance.retrofit2.client.Response r0 = r10.raw()     // Catch: java.lang.Exception -> L64
                    java.lang.Object r1 = r0.getExtraInfo()     // Catch: java.lang.Exception -> L64
                    boolean r0 = r1 instanceof com.bytedance.ttnet.http.HttpRequestInfo     // Catch: java.lang.Exception -> L64
                    if (r0 == 0) goto Lb5
                    com.bytedance.ttnet.http.HttpRequestInfo r1 = (com.bytedance.ttnet.http.HttpRequestInfo) r1     // Catch: java.lang.Exception -> L64
                    org.json.JSONObject r1 = r1.extraInfo     // Catch: java.lang.Exception -> L64
                    java.lang.String r0 = "retryCount"
                    r1.put(r0, r4)     // Catch: java.lang.Exception -> L64
                    goto Lb3
                L64:
                    r0 = move-exception
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r6, r7, r8, r9)     // Catch: java.lang.Exception -> L69
                    goto Lb4
                L69:
                    r10 = move-exception
                L6a:
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r10, r6, r7, r8, r9)
                    X.0zDr r0 = r12.a
                    r0.getClass()
                    java.lang.String r1 = r10.getMessage()
                    java.lang.String r0 = "request canceled"
                    boolean r0 = r0.equals(r1)
                    if (r0 != 0) goto Lb7
                    java.lang.String r0 = "Canceled"
                    boolean r0 = r0.equals(r1)
                    if (r0 != 0) goto Lb7
                    java.lang.String r0 = "network not available"
                    boolean r0 = r0.equals(r1)
                    if (r0 != 0) goto Lb7
                    X.0zDr r11 = r12.a
                    r11.getClass()
                    if (r4 < 0) goto Lb6
                    if (r2 < 0) goto Lb6
                    if (r2 != 0) goto Lb0
                    int r1 = r11.LIZJ
                    r0 = 2
                    if (r1 != r0) goto Lb6
                    java.util.ArrayList<java.lang.Integer> r0 = r11.LJ
                    if (r0 == 0) goto Lb6
                    int r1 = r4 + 1
                    java.util.ArrayList<java.lang.Integer> r0 = r11.LJ
                    int r0 = r0.size()
                    if (r1 >= r0) goto Lb6
                Lac:
                    int r4 = r4 + 1
                    goto Lc
                Lb0:
                    if (r4 >= r2) goto Lb6
                    goto Lac
                Lb3:
                    return r10
                Lb4:
                    return r10
                Lb5:
                    return r10
                Lb6:
                    throw r10
                Lb7:
                    throw r10
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1891870zDq.intercept(com.bytedance.retrofit2.intercept.Interceptor$Chain):com.bytedance.retrofit2.SsResponse");
            }
        });
        C1891840zDn c1891840zDn = (C1891840zDn) ABFrescoImageRequestOpt.LIZIZ.getValue();
        this.LIZJ = c1891840zDn.LIZ();
        ArrayList<Integer> arrayListLIZIZ = c1891840zDn.LIZIZ();
        if (arrayListLIZIZ != null && !arrayListLIZIZ.isEmpty()) {
            this.LIZLLL = arrayListLIZIZ;
        }
        ArrayList<Integer> arrayListLIZJ = c1891840zDn.LIZJ();
        if (arrayListLIZJ != null && !arrayListLIZJ.isEmpty()) {
            this.LJ = arrayListLIZJ;
        }
    }

    public final Object LIZIZ(Class cls, String str) {
        if (StringUtils.isEmpty(str)) {
            return null;
        }
        Retrofit retrofitLIZIZ = this.LIZ.LIZIZ(str);
        if (retrofitLIZIZ == null) {
            retrofitLIZIZ = RetrofitUtils.createSsRetrofit(str, this.LIZIZ, null, null);
            this.LIZ.LIZJ(str, retrofitLIZIZ);
        }
        return RetrofitUtils.createService(retrofitLIZIZ, cls);
    }

    public final int LIZJ(int i, int i2) {
        if (i >= 0 && i2 >= 0) {
            if (i2 == 0) {
                if (this.LIZJ == 2 && this.LJ != null && i < this.LJ.size()) {
                    return this.LJ.get(i).intValue();
                }
            } else if (this.LIZLLL != null) {
                int size = this.LIZLLL.size();
                if (i < size) {
                    return this.LIZLLL.get(i).intValue();
                }
                return this.LIZLLL.get(size - 1).intValue();
            }
        }
        return 0;
    }

    public static Request LIZ(Interceptor.Chain chain, int i, List list) {
        Request request = chain.request();
        if (i > 0 && list != null && list.size() >= i) {
            Uri uri = (Uri) list.get(i - 1);
            if (UriUtil.isNetworkUri(uri)) {
                return new Request(request.getMethod(), uri.toString(), request.getHeaders(), request.getBody(), request.getPriorityLevel(), request.isResponseStreaming(), request.getMaxLength(), request.isAddCommonParam(), request.getExtraInfo());
            }
        }
        return request;
    }
}
