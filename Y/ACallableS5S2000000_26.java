package Y;

import X.C1169640gQx;
import X.InterfaceC1169670gR0;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* loaded from: classes20.dex */
public class ACallableS5S2000000_26 implements Callable {
    public final int $t;
    public String s0;
    public String s1;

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

    public static final Object call$0(ACallableS5S2000000_26 aCallableS5S2000000_26) {
        C1169640gQx c1169640gQx = InterfaceC1169670gR0.LIZ;
        String str = aCallableS5S2000000_26.s0;
        String str2 = aCallableS5S2000000_26.s1;
        c1169640gQx.getClass();
        C1169640gQx.LIZ("fail", str, str2);
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS5S2000000_26 aCallableS5S2000000_26) {
        C1169640gQx c1169640gQx = InterfaceC1169670gR0.LIZ;
        String str = aCallableS5S2000000_26.s0;
        String str2 = aCallableS5S2000000_26.s1;
        c1169640gQx.getClass();
        C1169640gQx.LIZ("touch", str, str2);
        return Unit.INSTANCE;
    }

    public ACallableS5S2000000_26(String str, String str2, int i) {
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
    }
}
