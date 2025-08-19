package Y;

import X.AnonymousClass0974;
import X.C0F39;
import X.C0F5S;
import X.C385010EwS;
import X.C388610F5k;
import X.C389600F9f;
import X.InterfaceC387190Ezy;
import com.bytedance.kmp.play_feedback.model.IssueGroup;
import com.bytedance.kmp.play_feedback.ui.error_select.ErrorVideoSelectDetailListKt;
import defpackage.ScrollWrapperKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes54.dex */
public class AObjectS1S0302000_8 implements Function2 {
    public final int $t;
    public int i3;
    public int i4;
    public Object l0;
    public Object l1;
    public Object l2;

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
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS1S0302000_8 aObjectS1S0302000_8, Object obj, Object obj2) {
        InterfaceC387190Ezy interfaceC387190Ezy = (InterfaceC387190Ezy) aObjectS1S0302000_8.l0;
        IssueGroup issueGroup = (IssueGroup) aObjectS1S0302000_8.l1;
        Function1 function1 = (Function1) aObjectS1S0302000_8.l2;
        int i = aObjectS1S0302000_8.i3;
        int i2 = aObjectS1S0302000_8.i4;
        ((Integer) obj2).intValue();
        C0F39.LIZ(interfaceC387190Ezy, issueGroup, function1, (C0F5S) obj, C385010EwS.LIZ(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS1S0302000_8 aObjectS1S0302000_8, Object obj, Object obj2) {
        InterfaceC387190Ezy interfaceC387190Ezy = (InterfaceC387190Ezy) aObjectS1S0302000_8.l0;
        Function1 function1 = (Function1) aObjectS1S0302000_8.l1;
        Function1 function12 = (Function1) aObjectS1S0302000_8.l2;
        int i = aObjectS1S0302000_8.i3;
        int i2 = aObjectS1S0302000_8.i4;
        ((Integer) obj2).intValue();
        ErrorVideoSelectDetailListKt.LIZ(interfaceC387190Ezy, function1, function12, (C0F5S) obj, C385010EwS.LIZ(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS1S0302000_8 aObjectS1S0302000_8, Object obj, Object obj2) {
        InterfaceC387190Ezy interfaceC387190Ezy = (InterfaceC387190Ezy) aObjectS1S0302000_8.l0;
        Function1 function1 = (Function1) aObjectS1S0302000_8.l1;
        Function2 function2 = (Function2) aObjectS1S0302000_8.l2;
        int i = aObjectS1S0302000_8.i3;
        int i2 = aObjectS1S0302000_8.i4;
        ((Integer) obj2).intValue();
        ScrollWrapperKt.LIZ(interfaceC387190Ezy, function1, function2, (C0F5S) obj, C385010EwS.LIZ(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS1S0302000_8 aObjectS1S0302000_8, Object obj, Object obj2) {
        C389600F9f c389600F9f = (C389600F9f) aObjectS1S0302000_8.l0;
        AnonymousClass0974 anonymousClass0974 = (AnonymousClass0974) aObjectS1S0302000_8.l1;
        Function1 function1 = (Function1) aObjectS1S0302000_8.l2;
        int i = aObjectS1S0302000_8.i3;
        int i2 = aObjectS1S0302000_8.i4;
        ((Integer) obj2).intValue();
        C388610F5k.LIZIZ(c389600F9f, anonymousClass0974, function1, (C0F5S) obj, C385010EwS.LIZ(i | 1), i2);
        return Unit.INSTANCE;
    }

    public AObjectS1S0302000_8(Object obj, Object obj2, Object obj3, int i, int i2, int i3) {
        this.$t = i3;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.i3 = i;
        this.i4 = i2;
    }
}
