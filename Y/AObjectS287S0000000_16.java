package Y;

import X.C695600RAd;
import com.ss.android.vesdk.VESize;
import java.util.List;
import kotlin.jvm.functions.Function3;

/* loaded from: classes9.dex */
public class AObjectS287S0000000_16 implements Function3 {
    public final int $t;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    public AObjectS287S0000000_16(int i) {
        this.$t = i;
    }

    public static final Object invoke$0(AObjectS287S0000000_16 aObjectS287S0000000_16, Object obj, Object obj2, Object obj3) {
        VESize vESize = (VESize) obj;
        C695600RAd.LIZJ(vESize, (List) obj2, ((Integer) obj3).intValue());
        return vESize;
    }

    public static final Object invoke$1(AObjectS287S0000000_16 aObjectS287S0000000_16, Object obj, Object obj2, Object obj3) {
        VESize vESize = (VESize) obj;
        C695600RAd.LIZJ(vESize, (List) obj2, ((Integer) obj3).intValue());
        return vESize;
    }
}
