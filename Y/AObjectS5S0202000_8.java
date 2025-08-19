package Y;

import X.C0F34;
import X.C0F38;
import X.C0F5S;
import X.C385010EwS;
import X.InterfaceC387190Ezy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes54.dex */
public class AObjectS5S0202000_8 implements Function2 {
    public final int $t;
    public int i2;
    public int i3;
    public Object l0;
    public Object l1;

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

    public static final Object invoke$0(AObjectS5S0202000_8 aObjectS5S0202000_8, Object obj, Object obj2) {
        InterfaceC387190Ezy interfaceC387190Ezy = (InterfaceC387190Ezy) aObjectS5S0202000_8.l0;
        Function0 function0 = (Function0) aObjectS5S0202000_8.l1;
        int i = aObjectS5S0202000_8.i2;
        ((Integer) obj2).intValue();
        C0F34.LIZ(C385010EwS.LIZ(i | 1), aObjectS5S0202000_8.i3, (C0F5S) obj, interfaceC387190Ezy, function0);
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS5S0202000_8 aObjectS5S0202000_8, Object obj, Object obj2) {
        InterfaceC387190Ezy interfaceC387190Ezy = (InterfaceC387190Ezy) aObjectS5S0202000_8.l0;
        Function1 function1 = (Function1) aObjectS5S0202000_8.l1;
        int i = aObjectS5S0202000_8.i2;
        int i2 = aObjectS5S0202000_8.i3;
        ((Integer) obj2).intValue();
        C0F38.LIZ(interfaceC387190Ezy, function1, (C0F5S) obj, C385010EwS.LIZ(i | 1), i2);
        return Unit.INSTANCE;
    }

    public AObjectS5S0202000_8(Object obj, Object obj2, int i, int i2, int i3) {
        this.$t = i3;
        this.l0 = obj;
        this.l1 = obj2;
        this.i2 = i;
        this.i3 = i2;
    }
}
