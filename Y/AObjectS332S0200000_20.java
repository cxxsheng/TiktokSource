package Y;

import X.C0XK6;
import X.C0XK7;
import X.C0XK9;
import X.C0XKF;
import X.C851000XJv;
import X.InterfaceC850180XGr;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.IntRange;

/* loaded from: classes14.dex */
public class AObjectS332S0200000_20 implements Function0 {
    public final int $t;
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
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS332S0200000_20 aObjectS332S0200000_20) {
        C0XK7 c0xk7 = (C0XK7) aObjectS332S0200000_20.l0;
        List list = (List) aObjectS332S0200000_20.l1;
        ((ArrayList) c0xk7.LIZIZ).addAll(list);
        InterfaceC850180XGr<T> interfaceC850180XGr = c0xk7.LIZ;
        if (interfaceC850180XGr != 0) {
            interfaceC850180XGr.onEvent(new C0XK9(c0xk7.LIZIZ, new IntRange(((ArrayList) c0xk7.LIZIZ).size() - list.size(), ((ArrayList) c0xk7.LIZIZ).size() - 1)));
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object invoke$1(AObjectS332S0200000_20 aObjectS332S0200000_20) {
        C0XK7 c0xk7 = (C0XK7) aObjectS332S0200000_20.l0;
        ((ArrayList) c0xk7.LIZIZ).add(aObjectS332S0200000_20.l1);
        InterfaceC850180XGr<T> interfaceC850180XGr = c0xk7.LIZ;
        if (interfaceC850180XGr != 0) {
            interfaceC850180XGr.onEvent(new C0XKF((ArrayList) c0xk7.LIZIZ, r1.size() - 1));
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object invoke$3(AObjectS332S0200000_20 aObjectS332S0200000_20) {
        InterfaceC850180XGr<T> interfaceC850180XGr;
        C0XK7 c0xk7 = (C0XK7) aObjectS332S0200000_20.l0;
        Object obj = aObjectS332S0200000_20.l1;
        int iIndexOf = ((ArrayList) c0xk7.LIZIZ).indexOf(obj);
        if (iIndexOf != -1 && ((ArrayList) c0xk7.LIZIZ).remove(obj) && (interfaceC850180XGr = c0xk7.LIZ) != 0) {
            interfaceC850180XGr.onEvent(new C0XK6(iIndexOf, obj, c0xk7.LIZIZ));
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS332S0200000_20 aObjectS332S0200000_20) {
        InterfaceC850180XGr<T> interfaceC850180XGr;
        C0XK7 c0xk7 = (C0XK7) aObjectS332S0200000_20.l0;
        Set set = (Set) aObjectS332S0200000_20.l1;
        Iterator it = ((ArrayList) c0xk7.LIZIZ).iterator();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            if (set.contains(next)) {
                arrayList.add(Integer.valueOf(i));
                arrayList2.add(next);
                it.remove();
            }
            i++;
        }
        if ((!arrayList2.isEmpty()) && (interfaceC850180XGr = c0xk7.LIZ) != 0) {
            interfaceC850180XGr.onEvent(new C851000XJv(c0xk7.LIZIZ, arrayList, arrayList2));
        }
        return Unit.INSTANCE;
    }

    public AObjectS332S0200000_20(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
