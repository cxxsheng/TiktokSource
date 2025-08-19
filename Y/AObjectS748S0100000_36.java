package Y;

import X.InterfaceC559030LpS;
import kotlin.jvm.functions.Function2;

/* loaded from: classes31.dex */
public class AObjectS748S0100000_36 implements Function2 {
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

    public AObjectS748S0100000_36(InterfaceC559030LpS interfaceC559030LpS, int i) {
        this.$t = i;
        this.l0 = interfaceC559030LpS;
    }

    public static final Object invoke$0(AObjectS748S0100000_36 aObjectS748S0100000_36, Object obj, Object obj2) {
        ((InterfaceC559030LpS) aObjectS748S0100000_36.l0).LJJIFFI((String) obj, (String) obj2);
        return null;
    }

    public static final Object invoke$1(AObjectS748S0100000_36 aObjectS748S0100000_36, Object obj, Object obj2) {
        ((InterfaceC559030LpS) aObjectS748S0100000_36.l0).LJJIFFI((String) obj, (String) obj2);
        return null;
    }
}
