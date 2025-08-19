package X;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NL0, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NL0 extends C0NPE {
    public final C0NPE j;
    public final C0NPE k;
    public final int l;

    public C0NL0(C0NPE first, C0NPE second) {
        int i;
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        ConcurrentHashMap<Integer, ConcurrentHashMap<Integer, Integer>> concurrentHashMap = C0NL1.LIZ;
        int i2 = first.a;
        int i3 = second.a;
        ConcurrentHashMap<Integer, ConcurrentHashMap<Integer, Integer>> concurrentHashMap2 = C0NL1.LIZ;
        ConcurrentHashMap<Integer, Integer> concurrentHashMap3 = concurrentHashMap2.get(Integer.valueOf(i2));
        if (concurrentHashMap3 == null) {
            concurrentHashMap3 = new ConcurrentHashMap<>();
            concurrentHashMap2.put(Integer.valueOf(i2), concurrentHashMap3);
        }
        Integer numValueOf = concurrentHashMap3.get(Integer.valueOf(i3));
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(C0NL1.LJ.getAndIncrement());
            concurrentHashMap3.put(Integer.valueOf(i3), numValueOf);
            C0NL1.LIZIZ.put(numValueOf, TuplesKt.to(Integer.valueOf(i2), Integer.valueOf(i3)));
        }
        super(numValueOf.intValue());
        this.j = first;
        this.k = second;
        if (first instanceof C0NL0) {
            i = ((C0NL0) first).l;
        } else {
            i = 1;
        }
        this.l = i + (second instanceof C0NL0 ? ((C0NL0) second).l : 1);
    }
}
