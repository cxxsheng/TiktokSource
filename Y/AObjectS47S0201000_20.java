package Y;

import X.C0XK7;
import X.C0XK9;
import X.C0XKD;
import X.C0XKF;
import X.InterfaceC850180XGr;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.IntRange;

/* loaded from: classes14.dex */
public class AObjectS47S0201000_20 implements Function0 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS47S0201000_20 aObjectS47S0201000_20) {
        C0XK7 c0xk7 = (C0XK7) aObjectS47S0201000_20.l0;
        int i = aObjectS47S0201000_20.i2;
        ((ArrayList) c0xk7.LIZIZ).add(i, aObjectS47S0201000_20.l1);
        InterfaceC850180XGr<T> interfaceC850180XGr = c0xk7.LIZ;
        if (interfaceC850180XGr != 0) {
            interfaceC850180XGr.onEvent(new C0XKF(c0xk7.LIZIZ, i));
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object invoke$1(AObjectS47S0201000_20 aObjectS47S0201000_20) {
        C0XK7 c0xk7 = (C0XK7) aObjectS47S0201000_20.l0;
        int i = aObjectS47S0201000_20.i2;
        ((ArrayList) c0xk7.LIZIZ).addAll(i, (List) aObjectS47S0201000_20.l1);
        InterfaceC850180XGr<T> interfaceC850180XGr = c0xk7.LIZ;
        if (interfaceC850180XGr != 0) {
            interfaceC850180XGr.onEvent(new C0XK9(c0xk7.LIZIZ, new IntRange(i, (r5.size() + i) - 1)));
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object invoke$2(AObjectS47S0201000_20 aObjectS47S0201000_20) {
        int i = aObjectS47S0201000_20.i2;
        C0XK7 c0xk7 = (C0XK7) aObjectS47S0201000_20.l0;
        Object obj = aObjectS47S0201000_20.l1;
        if (i >= 0 && i < ((ArrayList) c0xk7.LIZIZ).size()) {
            Object obj2 = ((ArrayList) c0xk7.LIZIZ).get(i);
            ((ArrayList) c0xk7.LIZIZ).set(i, obj);
            InterfaceC850180XGr<T> interfaceC850180XGr = c0xk7.LIZ;
            if (interfaceC850180XGr != 0) {
                interfaceC850180XGr.onEvent(new C0XKD(i, obj2, c0xk7.LIZIZ));
            }
        }
        return Unit.INSTANCE;
    }

    public AObjectS47S0201000_20(C0XK7 c0xk7, int i, List list, int i2) {
        this.$t = i2;
        this.l0 = c0xk7;
        this.i2 = i;
        this.l1 = list;
    }

    public AObjectS47S0201000_20(int i, C0XK7 c0xk7, Object obj, int i2) {
        this.$t = i2;
        if (i2 != 0) {
            this.i2 = i;
            this.l0 = c0xk7;
            this.l1 = obj;
        } else {
            this.l0 = c0xk7;
            this.i2 = i;
            this.l1 = obj;
        }
    }
}
