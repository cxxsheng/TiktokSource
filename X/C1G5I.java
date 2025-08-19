package X;

import Y.AComparatorS99S0000000_50;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1G5I, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G5I implements C1G5H {
    public final List<Object> LIZ = new ArrayList();

    public final C1G5J LIZ() {
        if (((ArrayList) this.LIZ).size() == 2 && ((ArrayList) this.LIZ).get(0) != null) {
            return new C1G5J(((ArrayList) this.LIZ).toArray());
        }
        Object[] array = ((ArrayList) this.LIZ).toArray();
        AComparatorS99S0000000_50 aComparatorS99S0000000_50 = C1G5J.c;
        for (int i = 0; i < array.length; i += 2) {
            C1G5L c1g5l = (C1G5L) array[i];
            if (c1g5l != null && c1g5l.getKey().isEmpty()) {
                array[i] = null;
            }
        }
        return new C1G5J(C1G5J.c, array);
    }

    public final C1G5I LIZJ(C1G5G c1g5g) {
        if (c1g5g == null) {
            return this;
        }
        c1g5g.forEach(new C187I() { // from class: X.1G5K
            @Override // X.C187I
            public final void accept(Object obj, Object obj2) {
                this.LIZ.LIZIZ((C1G5L) obj, obj2);
            }
        });
        return this;
    }

    public final C1G5I LIZIZ(C1G5L c1g5l, Object obj) {
        if (c1g5l != null && !c1g5l.getKey().isEmpty() && obj != null) {
            ((ArrayList) this.LIZ).add(c1g5l);
            ((ArrayList) this.LIZ).add(obj);
        }
        return this;
    }
}
