package Y;

import X.C0F5S;
import X.C385010EwS;
import X.C388560F5f;
import X.C388590F5i;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes54.dex */
public class AObjectS11S1101000_8 implements Function2 {
    public final int $t;
    public int i2;
    public Object l1;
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

    public static final Object invoke$0(AObjectS11S1101000_8 aObjectS11S1101000_8, Object obj, Object obj2) {
        String str = aObjectS11S1101000_8.s0;
        Function0 function0 = (Function0) aObjectS11S1101000_8.l1;
        int i = aObjectS11S1101000_8.i2;
        ((Integer) obj2).intValue();
        C388590F5i.LIZLLL(str, function0, (C0F5S) obj, C385010EwS.LIZ(i | 1));
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS11S1101000_8 aObjectS11S1101000_8, Object obj, Object obj2) {
        String str = aObjectS11S1101000_8.s0;
        Function0 function0 = (Function0) aObjectS11S1101000_8.l1;
        int i = aObjectS11S1101000_8.i2;
        ((Integer) obj2).intValue();
        C388560F5f.LIZIZ(str, function0, (C0F5S) obj, C385010EwS.LIZ(i | 1));
        return Unit.INSTANCE;
    }

    public AObjectS11S1101000_8(int i, String str, Function0 function0, int i2) {
        this.$t = i2;
        this.s0 = str;
        this.l1 = function0;
        this.i2 = i;
    }
}
