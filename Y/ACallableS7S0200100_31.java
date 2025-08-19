package Y;

import X.C1530300pof;
import X.C1563960qgx;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.prefetchv2.INetworkExecutor;
import com.bytedance.ies.bullet.prefetchv2.PrefetchException;
import com.bytedance.ies.bullet.prefetchv2.PrefetchRequest;
import com.bytedance.ies.bullet.prefetchv2.PrefetchRequestConfig;
import com.bytedance.ies.bullet.prefetchv2.PrefetchResult;
import com.bytedance.ies.bullet.prefetchv2.PrefetchTask;
import com.bytedance.ies.bullet.prefetchv2.PrefetchV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import com.ss.android.ugc.aweme.scanhandler.LifeServiceScanRedirectHandler;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class ACallableS7S0200100_31 implements Callable {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS7S0200100_31 aCallableS7S0200100_31) {
        LifeServiceScanRedirectHandler lifeServiceScanRedirectHandler = (LifeServiceScanRedirectHandler) aCallableS7S0200100_31.l0;
        lifeServiceScanRedirectHandler.checkOfflineRedirect(aCallableS7S0200100_31.j2, (ScanResult) aCallableS7S0200100_31.l1, lifeServiceScanRedirectHandler.response);
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS7S0200100_31 aCallableS7S0200100_31) {
        Unit unit;
        PrefetchResult prefetchResult;
        PrefetchTask prefetchTask;
        PrefetchTask.Callback callback;
        JSONObject jSONObject;
        try {
            try {
                System.currentTimeMillis();
                prefetchResult = new PrefetchResult();
                INetworkExecutor.HttpResponse httpResponse = (INetworkExecutor.HttpResponse) aCallableS7S0200100_31.l1;
                PrefetchTask prefetchTask2 = (PrefetchTask) aCallableS7S0200100_31.l0;
                long j = aCallableS7S0200100_31.j2;
                prefetchResult.LIZ = Integer.valueOf(httpResponse.LIZLLL);
                prefetchResult.LIZIZ = httpResponse.LIZJ;
                try {
                    prefetchTask2.getClass();
                    String strLIZIZ = PrefetchTask.LIZIZ(httpResponse);
                    if (strLIZIZ != null) {
                        jSONObject = new JSONObject(strLIZIZ);
                    } else {
                        jSONObject = new JSONObject();
                    }
                    prefetchResult.LIZJ = jSONObject;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.bul.pre19.PrefetchTask$run$2$onRequestSucceed$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                }
                prefetchResult.LIZLLL = Long.valueOf(j);
                PrefetchRequestConfig prefetchRequestConfig = prefetchTask2.LIZIZ;
                prefetchResult.LJ = prefetchRequestConfig.LJI;
                prefetchResult.LJFF = prefetchRequestConfig.LJII;
                prefetchResult.LJI = prefetchRequestConfig.LJIIIIZZ;
                String str = prefetchTask2.LIZLLL.LIZIZ;
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                prefetchResult.LJII = str;
                C1530300pof.LIZ("Prefetch成功: " + ((PrefetchTask) aCallableS7S0200100_31.l0).LIZJ.LJIIJJI);
                C1563960qgx prefetchCache$anniex_release = PrefetchV2.INSTANCE.getPrefetchCache$anniex_release();
                if (prefetchCache$anniex_release != null) {
                    prefetchCache$anniex_release.LIZJ(((PrefetchTask) aCallableS7S0200100_31.l0).LIZJ, prefetchResult);
                }
                prefetchTask = (PrefetchTask) aCallableS7S0200100_31.l0;
                callback = prefetchTask.LJ;
            } finally {
                ((PrefetchTask) aCallableS7S0200100_31.l0).LIZ();
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.bul.pre19.PrefetchTask$run$2$onRequestSucceed$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            PrefetchTask prefetchTask3 = (PrefetchTask) aCallableS7S0200100_31.l0;
            PrefetchTask.Callback callback2 = prefetchTask3.LJ;
            if (callback2 != null) {
                PrefetchRequest prefetchRequest = prefetchTask3.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("请求结果处理异常: ");
                sb.append(e2.getMessage());
                callback2.onFailure(prefetchRequest, new PrefetchException(StringBuilderCache.release(sb)));
                unit = Unit.INSTANCE;
            }
        }
        if (callback != null) {
            callback.onSuccess(prefetchTask.LIZJ, prefetchResult);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        return unit;
    }

    public ACallableS7S0200100_31(Object obj, Object obj2, long j, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.j2 = j;
    }
}
