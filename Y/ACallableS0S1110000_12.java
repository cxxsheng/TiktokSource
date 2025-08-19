package Y;

import X.C1725910uuA;
import X.C503370Jhs;
import X.C503690JiO;
import X.C520900KOf;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class ACallableS0S1110000_12 implements Callable {
    public final int $t;
    public Object l1;
    public String s0;
    public boolean z2;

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

    public static final Object call$1(ACallableS0S1110000_12 aCallableS0S1110000_12) {
        C520900KOf c520900KOf = (C520900KOf) aCallableS0S1110000_12.l1;
        String str = aCallableS0S1110000_12.s0;
        boolean z = !aCallableS0S1110000_12.z2;
        c520900KOf.getClass();
        return C520900KOf.LIZIZ(str, z).getResult();
    }

    public static final Object call$0(ACallableS0S1110000_12 aCallableS0S1110000_12) {
        List<C503690JiO> list = ((C503370Jhs) aCallableS0S1110000_12.l1).LIZ;
        String str = aCallableS0S1110000_12.s0;
        boolean z = aCallableS0S1110000_12.z2;
        Iterator it = ((ArrayList) list).iterator();
        boolean z2 = false;
        boolean z3 = true;
        while (it.hasNext()) {
            C1725910uuA c1725910uuA = (C1725910uuA) it.next();
            if (Intrinsics.areEqual(c1725910uuA.LIZ, str)) {
                c1725910uuA.LJFF = z;
            }
            if (c1725910uuA.LJFF) {
                z2 = true;
            } else {
                z3 = false;
            }
        }
        return new Pair(Boolean.valueOf(z2), Boolean.valueOf(z3));
    }

    public ACallableS0S1110000_12(Object obj, String str, boolean z, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
        this.z2 = z;
    }
}
