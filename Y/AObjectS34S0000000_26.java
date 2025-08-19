package Y;

import com.ss.android.ugc.aweme.utils.ActivityRecordHelper;
import kotlin.jvm.functions.Function0;

/* loaded from: classes20.dex */
public class AObjectS34S0000000_26 implements Function0 {
    public final int $t;

    public static final Object invoke$1(AObjectS34S0000000_26 aObjectS34S0000000_26) {
        return null;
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
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS34S0000000_26 aObjectS34S0000000_26) {
        return Boolean.FALSE;
    }

    public AObjectS34S0000000_26(int i) {
        this.$t = i;
    }

    public static final Object invoke$2(AObjectS34S0000000_26 aObjectS34S0000000_26) {
        return new ActivityRecordHelper();
    }
}
