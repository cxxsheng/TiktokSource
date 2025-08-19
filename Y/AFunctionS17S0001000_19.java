package Y;

import io.reactivex.functions.Function;

/* loaded from: classes13.dex */
public class AFunctionS17S0001000_19 implements Function {
    public final int $t;
    public int i0;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        switch (this.$t) {
            case 0:
                return apply$0(this, obj);
            case 1:
                return apply$1(this, obj);
            default:
                return null;
        }
    }

    public AFunctionS17S0001000_19(int i, int i2) {
        this.$t = i2;
        this.i0 = i;
    }

    public static final Object apply$0(AFunctionS17S0001000_19 aFunctionS17S0001000_19, Object obj) {
        return Long.valueOf(aFunctionS17S0001000_19.i0 - ((Long) obj).longValue());
    }

    public static final Object apply$1(AFunctionS17S0001000_19 aFunctionS17S0001000_19, Object obj) {
        return Long.valueOf(aFunctionS17S0001000_19.i0 - ((Long) obj).longValue());
    }
}
