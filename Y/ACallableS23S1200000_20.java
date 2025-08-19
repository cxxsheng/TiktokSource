package Y;

import X.C855930XbA;
import X.C855940XbB;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* loaded from: classes14.dex */
public class ACallableS23S1200000_20 implements Callable {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object call$1(ACallableS23S1200000_20 aCallableS23S1200000_20) {
        Set set = (Set) aCallableS23S1200000_20.l1;
        C855930XbA c855930XbA = (C855930XbA) aCallableS23S1200000_20.l2;
        String str = aCallableS23S1200000_20.s0;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            c855930XbA.LJIIZILJ.put("cert_id", it.next());
            c855930XbA.LJIJ.put("authority_event_id", str);
            C855940XbB.LIZJ(c855930XbA);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object call$0(ACallableS23S1200000_20 aCallableS23S1200000_20) {
        String str;
        Map map = (Map) aCallableS23S1200000_20.l1;
        C855930XbA c855930XbA = (C855930XbA) aCallableS23S1200000_20.l2;
        String str2 = aCallableS23S1200000_20.s0;
        for (Map.Entry entry : map.entrySet()) {
            if (((Number) entry.getValue()).intValue() == 0) {
                str = "accept";
            } else {
                str = "hold";
            }
            c855930XbA.getClass();
            c855930XbA.LJIILIIL = str;
            c855930XbA.LJIIZILJ.put("cert_id", entry.getKey());
            c855930XbA.LJIJ.put("authority_event_id", str2);
            C855940XbB.LIZ(c855930XbA);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACallableS23S1200000_20(Object obj, Map<String, Integer> map, C855930XbA c855930XbA, String str) {
        this.$t = str;
        this.l1 = obj;
        this.l2 = map;
        this.s0 = c855930XbA;
    }
}
