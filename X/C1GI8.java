package X;

import Y.AComparatorS99S0000000_50;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.TreeSet;

/* renamed from: X.1GI8, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GI8 {
    public final Map<String, Object> LIZ;
    public final boolean LIZIZ;
    public boolean LIZLLL;
    public final C02AP LJFF;
    public C1GIA LJI;
    public int LIZJ = Integer.MIN_VALUE;
    public final TreeSet<C725502le> LJ = new TreeSet<>(new AComparatorS99S0000000_50(3));
    public final HashMap<C1GIA, C1GI6> LJII = new HashMap<>();

    public final C1GI6 LIZ(C1GIA c1gia) {
        C1GI6 c1gi6 = this.LJII.get(c1gia);
        if (c1gi6 == null) {
            c1gi6 = new C1GI6();
            if (c1gia instanceof C1GI7) {
                HashSet<C1GIA> hashSet = new HashSet<>();
                c1gi6.LIZJ = hashSet;
                hashSet.addAll(((C1GI7) c1gia).LIZJ);
            }
            this.LJII.put(c1gia, c1gi6);
        }
        return c1gi6;
    }

    public C1GI8(Map<String, Object> map, C02AP c02ap, boolean z) {
        this.LIZ = map;
        this.LIZIZ = z;
        this.LJFF = c02ap;
    }
}
