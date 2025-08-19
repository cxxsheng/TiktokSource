package Y;

import X.C0F2B;
import X.C0F2C;
import X.C0F37;
import X.C0F5S;
import X.C385010EwS;
import X.C386750EzG;
import X.C388560F5f;
import X.C388570F5g;
import X.InterfaceC387190Ezy;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.Subcategory;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes54.dex */
public class AObjectS0S1212000_8 implements Function2 {
    public final int $t;
    public int i4;
    public int i5;
    public Object l1;
    public Object l2;
    public String s0;
    public boolean z3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS0S1212000_8 aObjectS0S1212000_8, Object obj, Object obj2) {
        InterfaceC387190Ezy interfaceC387190Ezy = (InterfaceC387190Ezy) aObjectS0S1212000_8.l1;
        String str = aObjectS0S1212000_8.s0;
        boolean z = aObjectS0S1212000_8.z3;
        Function0 function0 = (Function0) aObjectS0S1212000_8.l2;
        int i = aObjectS0S1212000_8.i4;
        int i2 = aObjectS0S1212000_8.i5;
        ((Integer) obj2).intValue();
        C0F2C.LIZ(interfaceC387190Ezy, str, z, function0, (C0F5S) obj, C385010EwS.LIZ(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS0S1212000_8 aObjectS0S1212000_8, Object obj, Object obj2) {
        InterfaceC387190Ezy interfaceC387190Ezy = (InterfaceC387190Ezy) aObjectS0S1212000_8.l1;
        String str = aObjectS0S1212000_8.s0;
        boolean z = aObjectS0S1212000_8.z3;
        Function0 function0 = (Function0) aObjectS0S1212000_8.l2;
        int i = aObjectS0S1212000_8.i4;
        int i2 = aObjectS0S1212000_8.i5;
        ((Integer) obj2).intValue();
        C0F2B.LIZ(interfaceC387190Ezy, str, z, function0, (C0F5S) obj, C385010EwS.LIZ(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS0S1212000_8 aObjectS0S1212000_8, Object obj, Object obj2) {
        InterfaceC387190Ezy interfaceC387190Ezy = (InterfaceC387190Ezy) aObjectS0S1212000_8.l1;
        String str = aObjectS0S1212000_8.s0;
        boolean z = aObjectS0S1212000_8.z3;
        Function0 function0 = (Function0) aObjectS0S1212000_8.l2;
        int i = aObjectS0S1212000_8.i4;
        int i2 = aObjectS0S1212000_8.i5;
        ((Integer) obj2).intValue();
        C0F37.LIZ(interfaceC387190Ezy, str, z, function0, (C0F5S) obj, C385010EwS.LIZ(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS0S1212000_8 aObjectS0S1212000_8, Object obj, Object obj2) {
        Subcategory subcategory = (Subcategory) aObjectS0S1212000_8.l1;
        int i = aObjectS0S1212000_8.i4;
        String str = aObjectS0S1212000_8.s0;
        boolean z = aObjectS0S1212000_8.z3;
        Function1 function1 = (Function1) aObjectS0S1212000_8.l2;
        int i2 = aObjectS0S1212000_8.i5;
        ((Integer) obj2).intValue();
        C388560F5f.LIZJ(subcategory, i, str, z, function1, (C0F5S) obj, C385010EwS.LIZ(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final Object invoke$4(AObjectS0S1212000_8 aObjectS0S1212000_8, Object obj, Object obj2) {
        String str = aObjectS0S1212000_8.s0;
        boolean z = aObjectS0S1212000_8.z3;
        C386750EzG c386750EzG = (C386750EzG) aObjectS0S1212000_8.l1;
        Function1 function1 = (Function1) aObjectS0S1212000_8.l2;
        int i = aObjectS0S1212000_8.i4;
        int i2 = aObjectS0S1212000_8.i5;
        ((Integer) obj2).intValue();
        C388570F5g.LIZ(str, z, c386750EzG, function1, (C0F5S) obj, C385010EwS.LIZ(i | 1), i2);
        return Unit.INSTANCE;
    }

    public AObjectS0S1212000_8(Object obj, String str, boolean z, Object obj2, int i, int i2, int i3) {
        this.$t = i3;
        this.l1 = obj;
        this.s0 = str;
        this.z3 = z;
        this.l2 = obj2;
        this.i4 = i;
        this.i5 = i2;
    }
}
