package Y;

import X.C2262451DaC;
import kotlin.jvm.functions.Function0;

/* loaded from: classes40.dex */
public class AObjectS7S1001000_44 implements Function0 {
    public final int $t;
    public int i1;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS7S1001000_44 aObjectS7S1001000_44) {
        return C2262451DaC.LJFF.checkItemAdStatusOnDylite(aObjectS7S1001000_44.s0, aObjectS7S1001000_44.i1);
    }

    public static final Object invoke$1(AObjectS7S1001000_44 aObjectS7S1001000_44) {
        return C2262451DaC.LJFF.checkItemAdStatus(aObjectS7S1001000_44.s0, aObjectS7S1001000_44.i1);
    }

    public AObjectS7S1001000_44(String str, int i, int i2) {
        this.$t = i2;
        this.s0 = str;
        this.i1 = i;
    }
}
