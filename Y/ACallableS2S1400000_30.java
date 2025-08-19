package Y;

import X.C1438310nQI;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.service.network.AnnieResponse;
import com.bytedance.android.annie.service.network.IAnnieNetworkService;
import com.bytedance.android.annie.service.prefetch.PrefetchNetworkExecutorImpl;
import com.bytedance.android.annie.service.protobuf.IExternalProtobufDecoder;
import com.bytedance.android.live.network.api.INetworkService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.model.HttpResponse;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class ACallableS2S1400000_30 implements Callable {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;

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

    public static final Object call$0(ACallableS2S1400000_30 aCallableS2S1400000_30) {
        boolean z;
        PrefetchNetworkExecutorImpl prefetchNetworkExecutorImpl = (PrefetchNetworkExecutorImpl) aCallableS2S1400000_30.l1;
        IAnnieNetworkService iAnnieNetworkService = (IAnnieNetworkService) Annie.LJIIIZ(IAnnieNetworkService.class, "host");
        String str = aCallableS2S1400000_30.s0;
        PrefetchNetworkExecutorImpl prefetchNetworkExecutorImpl2 = (PrefetchNetworkExecutorImpl) aCallableS2S1400000_30.l1;
        Map map = (Map) aCallableS2S1400000_30.l2;
        Map map2 = (Map) aCallableS2S1400000_30.l3;
        if (((IExternalProtobufDecoder) aCallableS2S1400000_30.l4) == null) {
            z = true;
        } else {
            z = false;
        }
        AnnieResponse annieResponseExecute = iAnnieNetworkService.get(str, PrefetchNetworkExecutorImpl.LIZIZ(prefetchNetworkExecutorImpl2.LIZ(map, z, map2))).execute();
        Intrinsics.checkNotNullExpressionValue(annieResponseExecute, "getService(IAnnieNetwork…               .execute()");
        String str2 = aCallableS2S1400000_30.s0;
        Map map3 = (Map) aCallableS2S1400000_30.l3;
        IExternalProtobufDecoder iExternalProtobufDecoder = (IExternalProtobufDecoder) aCallableS2S1400000_30.l4;
        prefetchNetworkExecutorImpl.getClass();
        return PrefetchNetworkExecutorImpl.LIZJ(annieResponseExecute, str2, map3, iExternalProtobufDecoder);
    }

    public static final Object call$1(ACallableS2S1400000_30 aCallableS2S1400000_30) {
        boolean z;
        com.bytedance.android.live.browser.jsbridge.prefetch.PrefetchNetworkExecutorImpl prefetchNetworkExecutorImpl = (com.bytedance.android.live.browser.jsbridge.prefetch.PrefetchNetworkExecutorImpl) aCallableS2S1400000_30.l1;
        INetworkService iNetworkService = (INetworkService) ServiceManager.LJIIJ(INetworkService.class);
        String str = aCallableS2S1400000_30.s0;
        com.bytedance.android.live.browser.jsbridge.prefetch.PrefetchNetworkExecutorImpl prefetchNetworkExecutorImpl2 = (com.bytedance.android.live.browser.jsbridge.prefetch.PrefetchNetworkExecutorImpl) aCallableS2S1400000_30.l1;
        Map map = (Map) aCallableS2S1400000_30.l2;
        Map map2 = (Map) aCallableS2S1400000_30.l3;
        if (((C1438310nQI) aCallableS2S1400000_30.l4) == null) {
            z = true;
        } else {
            z = false;
        }
        HttpResponse httpResponseLIZ = iNetworkService.get(str, com.bytedance.android.live.browser.jsbridge.prefetch.PrefetchNetworkExecutorImpl.LIZIZ(prefetchNetworkExecutorImpl2.LIZ(map, z, map2))).LIZ();
        Intrinsics.checkNotNullExpressionValue(httpResponseLIZ, "execute(...)");
        String str2 = aCallableS2S1400000_30.s0;
        Map map3 = (Map) aCallableS2S1400000_30.l3;
        C1438310nQI c1438310nQI = (C1438310nQI) aCallableS2S1400000_30.l4;
        prefetchNetworkExecutorImpl.getClass();
        return com.bytedance.android.live.browser.jsbridge.prefetch.PrefetchNetworkExecutorImpl.LIZJ(httpResponseLIZ, str2, map3, c1438310nQI);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACallableS2S1400000_30(Object obj, PrefetchNetworkExecutorImpl prefetchNetworkExecutorImpl, String str, Map<String, String> map, Map<String, String> map2, IExternalProtobufDecoder iExternalProtobufDecoder) {
        this.$t = iExternalProtobufDecoder;
        this.l1 = obj;
        this.s0 = prefetchNetworkExecutorImpl;
        this.l2 = str;
        this.l3 = map;
        this.l4 = map2;
    }
}
