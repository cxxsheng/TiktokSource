package Y;

import X.C0XEW;
import X.C0XEX;
import X.C0XK7;
import X.InterfaceC850180XGr;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes14.dex */
public class AObjectS30S0210000_20 implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS30S0210000_20 aObjectS30S0210000_20) {
        C0XK7 c0xk7 = (C0XK7) aObjectS30S0210000_20.l0;
        List list = (List) aObjectS30S0210000_20.l1;
        boolean z = aObjectS30S0210000_20.z2;
        ((ArrayList) c0xk7.LIZIZ).addAll(0, list);
        InterfaceC850180XGr<T> interfaceC850180XGr = c0xk7.LIZ;
        if (interfaceC850180XGr != 0) {
            interfaceC850180XGr.onEvent(new C0XEW(c0xk7.LIZIZ, list, z));
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS30S0210000_20 aObjectS30S0210000_20) {
        C0XK7 c0xk7 = (C0XK7) aObjectS30S0210000_20.l0;
        List list = (List) aObjectS30S0210000_20.l1;
        boolean z = aObjectS30S0210000_20.z2;
        ((ArrayList) c0xk7.LIZIZ).addAll(list);
        InterfaceC850180XGr<T> interfaceC850180XGr = c0xk7.LIZ;
        if (interfaceC850180XGr != 0) {
            interfaceC850180XGr.onEvent(new C0XEX(c0xk7.LIZIZ, list, z));
        }
        return Unit.INSTANCE;
    }

    public AObjectS30S0210000_20(C0XK7 c0xk7, List list, boolean z, int i) {
        this.$t = i;
        this.l0 = c0xk7;
        this.l1 = list;
        this.z2 = z;
    }
}
