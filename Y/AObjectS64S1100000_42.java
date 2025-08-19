package Y;

import X.C20634715i2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes38.dex */
public class AObjectS64S1100000_42 implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS64S1100000_42 aObjectS64S1100000_42, Object obj) {
        C20634715i2 c20634715i2 = (C20634715i2) aObjectS64S1100000_42.l1;
        String str = aObjectS64S1100000_42.s0;
        c20634715i2.getClass();
        if (((Integer) obj).intValue() == 1) {
            c20634715i2.BV(2, str);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS64S1100000_42 aObjectS64S1100000_42, Object obj) {
        C20634715i2 c20634715i2 = (C20634715i2) aObjectS64S1100000_42.l1;
        String str = aObjectS64S1100000_42.s0;
        c20634715i2.getClass();
        if (((Integer) obj).intValue() == 1) {
            c20634715i2.BV(3, str);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS64S1100000_42 aObjectS64S1100000_42, Object obj) {
        C20634715i2 c20634715i2 = (C20634715i2) aObjectS64S1100000_42.l1;
        String str = aObjectS64S1100000_42.s0;
        Integer num = (Integer) obj;
        c20634715i2.getClass();
        if (num.intValue() == 1) {
            c20634715i2.BV(3, str);
        } else if (num.intValue() == 2) {
            c20634715i2.BV(0, str);
        }
        return Unit.INSTANCE;
    }

    public AObjectS64S1100000_42(C20634715i2 c20634715i2, String str, int i) {
        this.$t = i;
        this.l1 = c20634715i2;
        this.s0 = str;
    }
}
