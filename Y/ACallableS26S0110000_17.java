package Y;

import X.C0S1H;
import X.C0S6S;
import X.C1G59;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.davinci.stickpoint.AdvancedStickPointNLEHandler;
import com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointVideoPresenter;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class ACallableS26S0110000_17 implements Callable {
    public final int $t;
    public Object l0;
    public boolean z1;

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

    public static final Object call$0(ACallableS26S0110000_17 aCallableS26S0110000_17) {
        int iLJIIJJI = ((AdvancedStickPointNLEHandler) aCallableS26S0110000_17.l0).LIZJ().getNleSession().LJIIJJI().LJIIJJI();
        if (aCallableS26S0110000_17.z1 && iLJIIJJI >= 0) {
            iLJIIJJI = ((AdvancedStickPointNLEHandler) aCallableS26S0110000_17.l0).LIZJ().getNleSession().LJIIJJI().LIZLLL();
        }
        return Integer.valueOf(iLJIIJJI);
    }

    public static final Object call$1(ACallableS26S0110000_17 aCallableS26S0110000_17) {
        int iLJIIJJI;
        C0S1H c0s1h = ((StickPointVideoPresenter) aCallableS26S0110000_17.l0).LIZ;
        if (c0s1h != null) {
            Intrinsics.checkNotNull(c0s1h);
            iLJIIJJI = c0s1h.LJIIJJI();
            C0S6S c0s6s = C0S6S.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateAlgorithmFromNormal return ");
            sb.append(iLJIIJJI);
            sb.append(" isRandomSolve is ");
            sb.append(aCallableS26S0110000_17.z1);
            C1G59.LJIILIIL(c0s6s, StringBuilderCache.release(sb));
            if (aCallableS26S0110000_17.z1) {
                if (iLJIIJJI >= 0) {
                    C0S1H c0s1h2 = ((StickPointVideoPresenter) aCallableS26S0110000_17.l0).LIZ;
                    Intrinsics.checkNotNull(c0s1h2);
                    iLJIIJJI = c0s1h2.LIZLLL();
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("genRandomSolve return ");
                sb2.append(iLJIIJJI);
                C1G59.LJIILIIL(c0s6s, StringBuilderCache.release(sb2));
            }
        } else {
            iLJIIJJI = -1;
        }
        return Integer.valueOf(iLJIIJJI);
    }

    public ACallableS26S0110000_17(AdvancedStickPointNLEHandler advancedStickPointNLEHandler, int i) {
        this.$t = i;
        this.l0 = advancedStickPointNLEHandler;
        this.z1 = false;
    }

    public ACallableS26S0110000_17(StickPointVideoPresenter stickPointVideoPresenter, boolean z, int i) {
        this.$t = i;
        this.l0 = stickPointVideoPresenter;
        this.z1 = z;
    }
}
