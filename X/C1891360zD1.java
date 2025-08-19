package X;

import com.GlobalProxyLancet;
import com.facebook.imagepipeline.producers.NetworkFetcher;
import com.facebook.net.FrescoTTNetFetcher;
import com.facebook.net.RetryInterceptManager;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0zD1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1891360zD1 implements InterfaceC1891580zDN {
    public final /* synthetic */ Map LIZ;
    public final /* synthetic */ C1891310zCw LIZIZ;
    public final /* synthetic */ long LIZJ;
    public final /* synthetic */ String LIZLLL;
    public final /* synthetic */ NetworkFetcher.Callback LJ;
    public final /* synthetic */ FrescoTTNetFetcher LJFF;

    public final void LIZ(int i, int i2, Exception exc) throws JSONException {
        int i3;
        if (i >= 0) {
            int i4 = this.LIZIZ.LJI;
            RetryInterceptManager retryInterceptManagerLIZJ = RetryInterceptManager.LIZJ();
            synchronized (retryInterceptManagerLIZJ) {
                i3 = retryInterceptManagerLIZJ.LIZ;
            }
            if (i4 < i3) {
                C1891310zCw c1891310zCw = this.LIZIZ;
                c1891310zCw.LJI++;
                this.LJFF.LIZIZ(c1891310zCw, this.LJ);
                return;
            }
        }
        C1891310zCw c1891310zCw2 = this.LIZIZ;
        long j = c1891310zCw2.LIZ;
        long jCurrentTimeMillis = c1891310zCw2.LIZJ - j;
        if (jCurrentTimeMillis <= 0) {
            jCurrentTimeMillis = System.currentTimeMillis() - this.LIZIZ.LIZ;
        }
        C1887030z62 c1887030z62 = new C1887030z62();
        c1887030z62.LIZIZ = this.LIZLLL;
        if (FrescoTTNetFetcher.LIZIZ != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("requestId", this.LIZIZ.getId());
                jSONObject.put("retryCount", this.LIZIZ.LJI);
                jSONObject.put("http_status", i2);
                jSONObject.put("netClientType", "MDLClient");
                FrescoTTNetFetcher.LIZIZ.LIZIZ(jCurrentTimeMillis, j, c1887030z62, null, exc, jSONObject);
            } catch (JSONException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        try {
            NetworkFetcher.Callback callback = this.LJ;
            if (callback != null) {
                callback.onFailure(exc);
            }
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public C1891360zD1(FrescoTTNetFetcher frescoTTNetFetcher, Map map, C1891310zCw c1891310zCw, long j, String str, NetworkFetcher.Callback callback) {
        this.LJFF = frescoTTNetFetcher;
        this.LIZ = map;
        this.LIZIZ = c1891310zCw;
        this.LIZJ = j;
        this.LIZLLL = str;
        this.LJ = callback;
    }
}
