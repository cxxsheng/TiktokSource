package Y;

import X.C0LWJ;
import X.C1025390cgI;
import X.C1039703vE;
import X.C20234513zg;
import X.InterfaceC1102640egt;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ClassReference;

/* loaded from: classes36.dex */
public class AObjectS329S0100000_40 implements Function1 {
    public final int $t;
    public Object l0;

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

    public AObjectS329S0100000_40(C20234513zg c20234513zg, int i) {
        this.$t = i;
        this.l0 = c20234513zg;
    }

    public static final Object invoke$0(AObjectS329S0100000_40 aObjectS329S0100000_40, Object obj) {
        C20234513zg c20234513zg = (C20234513zg) aObjectS329S0100000_40.l0;
        c20234513zg.getClass();
        ((C0LWJ) obj).LIZ = c20234513zg;
        return null;
    }

    public static final Object invoke$1(AObjectS329S0100000_40 aObjectS329S0100000_40, Object obj) {
        C20234513zg c20234513zg = (C20234513zg) aObjectS329S0100000_40.l0;
        Boolean bool = (Boolean) obj;
        c20234513zg.getClass();
        C1039703vE.LIZ.getClass();
        Object obj2 = C1039703vE.LIZIZ.get(new ClassReference(InterfaceC1102640egt.class));
        if (obj2 instanceof InterfaceC1102640egt) {
            InterfaceC1102640egt interfaceC1102640egt = (InterfaceC1102640egt) obj2;
            if (bool.booleanValue()) {
                DmtStatusView dmtStatusViewIV = c20234513zg.IV(false);
                if (dmtStatusViewIV != null && dmtStatusViewIV.isShowingEmpty()) {
                    interfaceC1102640egt.LJIIJJI(new C1025390cgI("others"));
                    return null;
                }
                interfaceC1102640egt.LJIIJJI(new C1025390cgI("follow"));
                return null;
            }
            interfaceC1102640egt.LJIIJ(new C1025390cgI("follow"));
            return null;
        }
        return null;
    }
}
