package Y;

import kotlin.jvm.functions.Function0;

/* loaded from: classes38.dex */
public class AObjectS45S0000000_42 implements Function0 {
    public final int $t;

    public static final Object invoke$2(AObjectS45S0000000_42 aObjectS45S0000000_42) {
        return "https://search.douyin.com";
    }

    public static final Object invoke$3(AObjectS45S0000000_42 aObjectS45S0000000_42) {
        return "https://jingxuan.douyin.com";
    }

    public static final Object invoke$4(AObjectS45S0000000_42 aObjectS45S0000000_42) {
        return "https://mall.douyin.com";
    }

    public static final Object invoke$5(AObjectS45S0000000_42 aObjectS45S0000000_42) {
        return "https://www.douyin.com/home/";
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS45S0000000_42 aObjectS45S0000000_42) {
        return Boolean.FALSE;
    }

    public static final Object invoke$1(AObjectS45S0000000_42 aObjectS45S0000000_42) {
        return Boolean.FALSE;
    }

    public AObjectS45S0000000_42(int i) {
        this.$t = i;
    }
}
