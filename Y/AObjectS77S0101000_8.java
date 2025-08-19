package Y;

import io.github.alexzhirkevich.compottie.LottieAnimatableImpl;
import kotlin.jvm.functions.Function1;

/* loaded from: classes54.dex */
public class AObjectS77S0101000_8 implements Function1 {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS77S0101000_8 aObjectS77S0101000_8, Object obj) {
        return Boolean.valueOf(((LottieAnimatableImpl) aObjectS77S0101000_8.l0).LJI(aObjectS77S0101000_8.i1, ((Long) obj).longValue()));
    }

    public static final Object invoke$1(AObjectS77S0101000_8 aObjectS77S0101000_8, Object obj) {
        return Boolean.valueOf(((LottieAnimatableImpl) aObjectS77S0101000_8.l0).LJI(aObjectS77S0101000_8.i1, ((Long) obj).longValue()));
    }

    public AObjectS77S0101000_8(LottieAnimatableImpl lottieAnimatableImpl, int i, int i2) {
        this.$t = i2;
        this.l0 = lottieAnimatableImpl;
        this.i1 = i;
    }
}
