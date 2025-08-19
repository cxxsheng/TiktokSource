package Y;

import kotlin.jvm.functions.Function1;

/* loaded from: classes37.dex */
public class AObjectS3S0000100_41 implements Function1 {
    public final int $t;
    public long j0;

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

    public AObjectS3S0000100_41(long j, int i) {
        this.$t = i;
        this.j0 = j;
    }

    public static final Object invoke$0(AObjectS3S0000100_41 aObjectS3S0000100_41, Object obj) {
        return Long.valueOf(aObjectS3S0000100_41.j0 - ((Long) obj).longValue());
    }

    public static final Object invoke$1(AObjectS3S0000100_41 aObjectS3S0000100_41, Object obj) {
        return Long.valueOf(aObjectS3S0000100_41.j0 - ((Long) obj).longValue());
    }
}
