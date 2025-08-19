package Y;

import com.ss.android.ugc.aweme.metrics.EnterPersonalDetailEvent;
import kotlin.jvm.functions.Function2;

/* loaded from: classes20.dex */
public class AObjectS745S0100000_26 implements Function2 {
    public final int $t;
    public Object l0;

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

    public AObjectS745S0100000_26(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$0(AObjectS745S0100000_26 aObjectS745S0100000_26, Object obj, Object obj2) {
        ((EnterPersonalDetailEvent) aObjectS745S0100000_26.l0).LIZLLL((String) obj, (String) obj2);
        return null;
    }

    public static final Object invoke$1(AObjectS745S0100000_26 aObjectS745S0100000_26, Object obj, Object obj2) {
        return ((Function2) aObjectS745S0100000_26.l0).invoke(obj, obj2);
    }
}
