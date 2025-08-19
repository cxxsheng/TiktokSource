package Y;

import X.C0F5S;
import X.C0F6N;
import X.C385010EwS;
import X.C388590F5i;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes54.dex */
public class AObjectS9S1001000_8 implements Function2 {
    public final int $t;
    public int i1;
    public String s0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public AObjectS9S1001000_8(String str, int i, int i2) {
        this.$t = i2;
        this.s0 = str;
        this.i1 = i;
    }

    public static final Object invoke$0(AObjectS9S1001000_8 aObjectS9S1001000_8, Object obj, Object obj2) {
        String str = aObjectS9S1001000_8.s0;
        int i = aObjectS9S1001000_8.i1;
        ((Integer) obj2).intValue();
        C0F6N.LIZ(C385010EwS.LIZ(i | 1), (C0F5S) obj, str);
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS9S1001000_8 aObjectS9S1001000_8, Object obj, Object obj2) {
        String str = aObjectS9S1001000_8.s0;
        int i = aObjectS9S1001000_8.i1;
        ((Integer) obj2).intValue();
        C388590F5i.LIZJ(C385010EwS.LIZ(i | 1), (C0F5S) obj, str);
        return Unit.INSTANCE;
    }
}
