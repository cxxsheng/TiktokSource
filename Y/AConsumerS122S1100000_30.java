package Y;

import X.C1481360oXj;
import X.C1481410oXo;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.tools.prefetch.INetworkExecutor;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.functions.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class AConsumerS122S1100000_30 implements Consumer {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
        }
    }

    public static final void accept$2(AConsumerS122S1100000_30 aConsumerS122S1100000_30, Object obj) {
        C1481360oXj c1481360oXj = (C1481360oXj) aConsumerS122S1100000_30.l1;
        c1481360oXj.LIZIZ.start(aConsumerS122S1100000_30.s0, new C1481410oXo(c1481360oXj), c1481360oXj.LIZJ, c1481360oXj.LJFF);
    }

    public static final void accept$0(AConsumerS122S1100000_30 aConsumerS122S1100000_30, Object obj) {
        INetworkExecutor.HttpResponse response = (INetworkExecutor.HttpResponse) obj;
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("succeed: ");
        sb.append(aConsumerS122S1100000_30.s0);
        hybridLogger.i("PrefetchNetwork", StringBuilderCache.release(sb), null, null);
        INetworkExecutor.Callback callback = (INetworkExecutor.Callback) aConsumerS122S1100000_30.l1;
        Intrinsics.checkNotNullExpressionValue(response, "response");
        callback.onRequestSucceed(response);
    }

    public static final void accept$1(AConsumerS122S1100000_30 aConsumerS122S1100000_30, Object obj) {
        Throwable throwable = (Throwable) obj;
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Failed: ");
        sb.append(aConsumerS122S1100000_30.s0);
        hybridLogger.i("PrefetchNetwork", StringBuilderCache.release(sb), null, null);
        INetworkExecutor.Callback callback = (INetworkExecutor.Callback) aConsumerS122S1100000_30.l1;
        Intrinsics.checkNotNullExpressionValue(throwable, "throwable");
        callback.onRequestFailed(throwable);
    }

    public AConsumerS122S1100000_30(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
