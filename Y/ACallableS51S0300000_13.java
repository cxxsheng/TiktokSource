package Y;

import X.AbstractC570130MHo;
import X.C1847130y3g;
import X.C1B8J;
import X.C570140MHp;
import X.C580370Mim;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.C2FeedArguments;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.monitor.C2FeedMonitor;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* loaded from: classes6.dex */
public class ACallableS51S0300000_13 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS51S0300000_13 aCallableS51S0300000_13) {
        ((C580370Mim) aCallableS51S0300000_13.l0).LIZIZ(aCallableS51S0300000_13.l1, (C1847130y3g) aCallableS51S0300000_13.l2);
        return aCallableS51S0300000_13.l1;
    }

    public static final Object call$0(ACallableS51S0300000_13 aCallableS51S0300000_13) {
        C2FeedMonitor.LIZ((C2FeedMonitor) aCallableS51S0300000_13.l0, (C2FeedArguments) aCallableS51S0300000_13.l1, (List) aCallableS51S0300000_13.l2);
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS51S0300000_13 aCallableS51S0300000_13) {
        ((AbstractC570130MHo) aCallableS51S0300000_13.l0).LIZIZ(((C570140MHp) aCallableS51S0300000_13.l1).LIZ, aCallableS51S0300000_13.l2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACallableS51S0300000_13(Object obj, C2FeedMonitor c2FeedMonitor, C2FeedArguments c2FeedArguments, List<C1B8J> list) {
        this.$t = list;
        this.l0 = obj;
        this.l1 = c2FeedMonitor;
        this.l2 = c2FeedArguments;
    }
}
