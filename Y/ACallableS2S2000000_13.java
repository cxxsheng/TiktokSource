package Y;

import X.C1900090zR6;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* loaded from: classes6.dex */
public class ACallableS2S2000000_13 implements Callable {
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

    public static final Object call$0(ACallableS2S2000000_13 aCallableS2S2000000_13) throws Throwable {
        C1900090zR6.LIZJ(aCallableS2S2000000_13.s0, aCallableS2S2000000_13.s1);
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS2S2000000_13 aCallableS2S2000000_13) throws Throwable {
        C1900090zR6.LIZJ(aCallableS2S2000000_13.s0, aCallableS2S2000000_13.s1);
        return Unit.INSTANCE;
    }

    public ACallableS2S2000000_13(String str, String str2, int i) {
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
    }
}
