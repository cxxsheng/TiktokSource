package Y;

import X.C0XK6;
import X.C0XK7;
import X.InterfaceC850180XGr;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes14.dex */
public class AObjectS86S0101000_20 implements Function0 {
    public final int $t;
    public int i1;
    public Object l0;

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

    public static final Object invoke$0(AObjectS86S0101000_20 aObjectS86S0101000_20) {
        C0XK7 c0xk7 = (C0XK7) aObjectS86S0101000_20.l0;
        return c0xk7.LIZIZ.get(aObjectS86S0101000_20.i1);
    }

    public static final Object invoke$1(AObjectS86S0101000_20 aObjectS86S0101000_20) {
        int i = aObjectS86S0101000_20.i1;
        C0XK7 c0xk7 = (C0XK7) aObjectS86S0101000_20.l0;
        if (i >= 0 && i < ((ArrayList) c0xk7.LIZIZ).size()) {
            Object objRemove = ((ArrayList) c0xk7.LIZIZ).remove(i);
            InterfaceC850180XGr<T> interfaceC850180XGr = c0xk7.LIZ;
            if (interfaceC850180XGr != 0) {
                interfaceC850180XGr.onEvent(new C0XK6(i, objRemove, c0xk7.LIZIZ));
            }
        }
        return Unit.INSTANCE;
    }

    public AObjectS86S0101000_20(int i, C0XK7 c0xk7, int i2) {
        this.$t = i2;
        if (i2 != 0) {
            this.i1 = i;
            this.l0 = c0xk7;
        } else {
            this.l0 = c0xk7;
            this.i1 = i;
        }
    }
}
