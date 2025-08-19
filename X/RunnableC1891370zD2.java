package X;

import com.GlobalProxyLancet;
import com.bytedance.frameworks.baselib.network.http.parser.StreamParser;
import com.facebook.imagepipeline.exception.BDException;
import com.facebook.net.FrescoTTNetFetcher;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0zD2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class RunnableC1891370zD2 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ C2370641HkJ d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v16, types: [int] */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        final long j;
        HashMap map = new HashMap();
        for (String str : this.a.split("\r\n")) {
            String[] strArrSplit = str.split(": ", 2);
            if (strArrSplit.length == 2) {
                map.put(strArrSplit[0], strArrSplit[1]);
            }
        }
        InterfaceC1891580zDN interfaceC1891580zDN = ((C1891410zD6) this.d.LIZIZ).LIZ;
        if (interfaceC1891580zDN != null) {
            ((C1891360zD1) interfaceC1891580zDN).LIZ.putAll(map);
            map.get("X-Md5");
        }
        C2370691HkO c2370691HkO = this.d.LIZIZ;
        final int i = this.b;
        C2370651HkK c2370651HkK = new C2370651HkK(this);
        int i2 = (int) this.c;
        InterfaceC1891580zDN interfaceC1891580zDN2 = ((C1891410zD6) c2370691HkO).LIZ;
        if (interfaceC1891580zDN2 != null) {
            final C1891360zD1 c1891360zD1 = (C1891360zD1) interfaceC1891580zDN2;
            ?? r0 = 0;
            r0 = 0;
            try {
                try {
                    System.currentTimeMillis();
                    j = i2;
                    r0 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                } catch (Throwable th) {
                    th = th;
                    r0 = c2370651HkK;
                    try {
                        StreamParser.safeClose(r0);
                        throw th;
                    } finally {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                }
            } catch (Exception e) {
                e = e;
                c2370651HkK = r0;
            } catch (Throwable th2) {
                th = th2;
                StreamParser.safeClose(r0);
                throw th;
            }
            if (r0 >= 0) {
                try {
                } catch (Exception e2) {
                    e = e2;
                    c1891360zD1.LIZ(-1, i, e);
                    try {
                        StreamParser.safeClose(c2370651HkK);
                        return;
                    } catch (Throwable th3) {
                        return;
                    }
                }
                if ((c1891360zD1.LIZIZ.LIZLLL <= 0 || i == 206) && j > 0) {
                    c1891360zD1.LIZIZ.LJFF = new Runnable() { // from class: X.0zCz
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws JSONException {
                            try {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("image_size", j);
                                String str2 = (String) c1891360zD1.LIZ.get("X-Md5");
                                C1891360zD1 c1891360zD12 = c1891360zD1;
                                FrescoTTNetFetcher frescoTTNetFetcher = c1891360zD12.LJFF;
                                Map map2 = c1891360zD12.LIZ;
                                C1891310zCw c1891310zCw = c1891360zD12.LIZIZ;
                                frescoTTNetFetcher.getClass();
                                FrescoTTNetFetcher.LJIIIZ(map2, str2, c1891310zCw);
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                C1891360zD1 c1891360zD13 = c1891360zD1;
                                C1891310zCw c1891310zCw2 = c1891360zD13.LIZIZ;
                                c1891310zCw2.LIZIZ = c1891360zD13.LIZJ;
                                c1891310zCw2.LIZJ = jCurrentTimeMillis;
                                C1887030z62 c1887030z62 = new C1887030z62();
                                c1887030z62.LIZIZ = c1891360zD13.LIZLLL;
                                c1887030z62.LIZJ = c1891360zD13.LIZ;
                                jSONObject.put("http_status", i);
                                jSONObject.put("requestId", c1891360zD1.LIZIZ.getId());
                                jSONObject.put("retryCount", c1891360zD1.LIZIZ.LJI);
                                C1891360zD1 c1891360zD14 = c1891360zD1;
                                FrescoTTNetFetcher frescoTTNetFetcher2 = c1891360zD14.LJFF;
                                C1891310zCw c1891310zCw3 = c1891360zD14.LIZIZ;
                                frescoTTNetFetcher2.getClass();
                                FrescoTTNetFetcher.LJIIJJI(jSONObject, c1891310zCw3);
                                C1891360zD1 c1891360zD15 = c1891360zD1;
                                FrescoTTNetFetcher frescoTTNetFetcher3 = c1891360zD15.LJFF;
                                C1891310zCw c1891310zCw4 = c1891360zD15.LIZIZ;
                                long j2 = c1891310zCw4.LIZJ - c1891310zCw4.LIZ;
                                frescoTTNetFetcher3.getClass();
                                FrescoTTNetFetcher.LJIIJ(c1891310zCw4, true, j2);
                                jSONObject.put("netClientType", "MDLClient");
                                InterfaceC1891430zD8 interfaceC1891430zD8 = FrescoTTNetFetcher.LIZIZ;
                                if (interfaceC1891430zD8 != null) {
                                    C1891310zCw c1891310zCw5 = c1891360zD1.LIZIZ;
                                    long j3 = c1891310zCw5.LIZJ;
                                    long j4 = c1891310zCw5.LIZ;
                                    interfaceC1891430zD8.LIZ(j3 - j4, j4, c1887030z62, null, jSONObject);
                                }
                            } catch (JSONException unused) {
                            }
                        }
                    };
                    c1891360zD1.LJ.onResponse(c2370651HkK, (int) j);
                    StreamParser.safeClose(c2370651HkK);
                    return;
                }
            }
            throw new BDException(900001, "data cannot be parsed.");
        }
    }

    public RunnableC1891370zD2(C2370641HkJ c2370641HkJ, String str, int i, int i2, long j) {
        this.d = c2370641HkJ;
        this.a = str;
        this.b = i2;
        this.c = j;
    }
}
