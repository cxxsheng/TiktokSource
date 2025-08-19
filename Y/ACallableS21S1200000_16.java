package Y;

import X.C683110Qk6;
import X.C690120QvP;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* loaded from: classes9.dex */
public class ACallableS21S1200000_16 implements Callable {
    public final int $t;
    public Object l1;
    public Object l2;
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

    public static final Object call$0(ACallableS21S1200000_16 aCallableS21S1200000_16) {
        C683110Qk6 c683110Qk6 = (C683110Qk6) aCallableS21S1200000_16.l1;
        Integer num = (Integer) aCallableS21S1200000_16.l2;
        String str = aCallableS21S1200000_16.s0;
        c683110Qk6.getClass();
        if (num.intValue() < 0) {
            c683110Qk6.a.LIZ(null);
        } else {
            c683110Qk6.a.LIZ(str);
        }
        c683110Qk6.d = false;
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS21S1200000_16 aCallableS21S1200000_16) {
        C690120QvP c690120QvP = (C690120QvP) aCallableS21S1200000_16.l1;
        Integer num = (Integer) aCallableS21S1200000_16.l2;
        String str = aCallableS21S1200000_16.s0;
        c690120QvP.getClass();
        if (num.intValue() < 0) {
            c690120QvP.a.LIZ(null);
        } else {
            c690120QvP.a.LIZ(str);
        }
        c690120QvP.d = false;
        return Unit.INSTANCE;
    }

    public ACallableS21S1200000_16(Object obj, Object obj2, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l2 = obj2;
        this.s0 = str;
    }
}
