package Y;

import X.C0F36;
import X.C0F5S;
import X.C0F6L;
import X.C385010EwS;
import X.InterfaceC387190Ezy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes54.dex */
public class AObjectS0S0212000_8 implements Function2 {
    public final int $t;
    public int i3;
    public int i4;
    public Object l0;
    public Object l1;
    public boolean z2;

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

    public static final Object invoke$0(AObjectS0S0212000_8 aObjectS0S0212000_8, Object obj, Object obj2) {
        InterfaceC387190Ezy interfaceC387190Ezy = (InterfaceC387190Ezy) aObjectS0S0212000_8.l0;
        boolean z = aObjectS0S0212000_8.z2;
        Function0 function0 = (Function0) aObjectS0S0212000_8.l1;
        int i = aObjectS0S0212000_8.i3;
        int i2 = aObjectS0S0212000_8.i4;
        ((Integer) obj2).intValue();
        C0F36.LIZ(interfaceC387190Ezy, z, function0, (C0F5S) obj, C385010EwS.LIZ(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS0S0212000_8 aObjectS0S0212000_8, Object obj, Object obj2) {
        boolean z = aObjectS0S0212000_8.z2;
        Boolean bool = (Boolean) aObjectS0S0212000_8.l0;
        Function2 function2 = (Function2) aObjectS0S0212000_8.l1;
        int i = aObjectS0S0212000_8.i3;
        int i2 = aObjectS0S0212000_8.i4;
        ((Integer) obj2).intValue();
        C0F6L.LIZ(z, bool, function2, (C0F5S) obj, C385010EwS.LIZ(i | 1), i2);
        return Unit.INSTANCE;
    }

    public AObjectS0S0212000_8(Object obj, boolean z, Object obj2, int i, int i2, int i3) {
        this.$t = i3;
        this.l0 = obj;
        this.z2 = z;
        this.l1 = obj2;
        this.i3 = i;
        this.i4 = i2;
    }
}
