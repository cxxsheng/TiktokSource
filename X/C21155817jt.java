package X;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17jt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21155817jt {
    public final String LIZ;
    public final long LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;
    public final C21156817k3 LJ;

    public C21155817jt(InterfaceC21156717k2 dealSet) {
        Object next;
        Intrinsics.checkNotNullParameter(dealSet, "dealSet");
        ArrayList arrayList = new ArrayList();
        char c = 0;
        int i = 0;
        boolean z = false;
        long j = 0;
        for (C21156817k3 c21156817k3 : dealSet.LIZJ()) {
            Pair[] pairArr = new Pair[3];
            pairArr[c] = TuplesKt.to("money", String.valueOf(c21156817k3.LIZLLL));
            pairArr[1] = TuplesKt.to("given_scores", String.valueOf(c21156817k3.LJ));
            pairArr[2] = TuplesKt.to("money_paid", String.valueOf(c21156817k3.LIZJ));
            arrayList.add(MapsKt__MapsKt.mapOf(pairArr));
            Long lValueOf = Long.valueOf(dealSet.LJIILJJIL());
            if (lValueOf.longValue() == c21156817k3.LIZIZ) {
                lValueOf.longValue();
                this.LJ = c21156817k3;
                j = c21156817k3.LIZJ;
                z = c21156817k3.LJII;
            }
            int i2 = c21156817k3.LJ;
            if (i2 > 0) {
                i = i2;
            }
            c = 0;
        }
        if (j == 0) {
            Iterator<T> it = dealSet.LIZJ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((C21156817k3) next).LIZIZ == dealSet.LJIIIIZZ()) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C21156817k3 c21156817k32 = (C21156817k3) next;
            this.LJ = c21156817k32;
            if (c21156817k32 != null) {
                j = c21156817k32.LIZJ;
            } else {
                j = 0;
            }
        }
        this.LIZJ = z;
        this.LIZ = arrayList.toString();
        this.LIZIZ = j;
        this.LIZLLL = i;
    }
}
