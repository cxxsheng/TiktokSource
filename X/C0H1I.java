package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.optimizer.live.sdk.base.LiveSDKManager;
import com.ss.optimizer.live.sdk.dns.DnsOptimizer;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* renamed from: X.0H1I, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H1I implements Callable<C0H12> {
    @Override // java.util.concurrent.Callable
    public final C0H12 call() {
        String strCreateLocalDnsPostResult = DnsOptimizer.createLocalDnsPostResult();
        C0H1J c0h1jHttpApi = LiveSDKManager.inst().httpApi();
        c0h1jHttpApi.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c0h1jHttpApi.LIZ);
        sb.append("/video/live/qos/v2/ipSettings");
        String strLIZ = C0H1J.LIZ(StringBuilderCache.release(sb), c0h1jHttpApi.LIZJ);
        strCreateLocalDnsPostResult.toString();
        return new C0H12(new JSONObject(c0h1jHttpApi.LIZIZ.executePost(strLIZ, strCreateLocalDnsPostResult.getBytes("UTF-8"), "gzip", "application/json; charset=utf-8")));
    }
}
