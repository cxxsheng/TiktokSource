package Y;

import X.C0F5S;
import X.C0FA5;
import X.C385010EwS;
import X.C386890EzU;
import X.InterfaceC387190Ezy;
import X.InterfaceC390490FCq;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes54.dex */
public class AObjectS0S1202100_8 implements Function2 {
    public final int $t;
    public int i3;
    public int i4;
    public long j5;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS0S1202100_8 aObjectS0S1202100_8, Object obj, Object obj2) {
        InterfaceC387190Ezy interfaceC387190Ezy = (InterfaceC387190Ezy) aObjectS0S1202100_8.l1;
        String str = aObjectS0S1202100_8.s0;
        long j = aObjectS0S1202100_8.j5;
        Function0 function0 = (Function0) aObjectS0S1202100_8.l2;
        int i = aObjectS0S1202100_8.i3;
        int i2 = aObjectS0S1202100_8.i4;
        ((Integer) obj2).intValue();
        C386890EzU.LIZ(interfaceC387190Ezy, str, j, function0, (C0F5S) obj, C385010EwS.LIZ(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS0S1202100_8 aObjectS0S1202100_8, Object obj, Object obj2) {
        String str = aObjectS0S1202100_8.s0;
        long j = aObjectS0S1202100_8.j5;
        InterfaceC390490FCq interfaceC390490FCq = (InterfaceC390490FCq) aObjectS0S1202100_8.l1;
        Function2 function2 = (Function2) aObjectS0S1202100_8.l2;
        int i = aObjectS0S1202100_8.i3;
        int i2 = aObjectS0S1202100_8.i4;
        ((Integer) obj2).intValue();
        C0FA5.LIZ(str, j, interfaceC390490FCq, function2, (C0F5S) obj, C385010EwS.LIZ(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS0S1202100_8 aObjectS0S1202100_8, Object obj, Object obj2) {
        String str = aObjectS0S1202100_8.s0;
        long j = aObjectS0S1202100_8.j5;
        InterfaceC390490FCq interfaceC390490FCq = (InterfaceC390490FCq) aObjectS0S1202100_8.l1;
        Function2 function2 = (Function2) aObjectS0S1202100_8.l2;
        int i = aObjectS0S1202100_8.i3;
        int i2 = aObjectS0S1202100_8.i4;
        ((Integer) obj2).intValue();
        C0FA5.LIZ(str, j, interfaceC390490FCq, function2, (C0F5S) obj, C385010EwS.LIZ(i | 1), i2);
        return Unit.INSTANCE;
    }

    public AObjectS0S1202100_8(Object obj, String str, long j, Object obj2, int i, int i2, int i3) {
        this.$t = i3;
        this.l1 = obj;
        this.s0 = str;
        this.j5 = j;
        this.l2 = obj2;
        this.i3 = i;
        this.i4 = i2;
    }
}
