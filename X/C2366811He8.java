package X;

import java.util.List;

/* renamed from: X.1He8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2366811He8 extends AbstractC2367241Hep<Integer, Integer> {
    @Override // X.InterfaceC2367231Heo
    public final AbstractC2367101Heb<Integer, Integer> LIZ() {
        final List<C2367131Hee<V>> list = this.LIZ;
        return new AbstractC2367081HeZ<Integer>(list) { // from class: X.1He9
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC2367101Heb
            public final Object LJFF(C2367131Hee c2367131Hee, float f) {
                if (c2367131Hee.LIZIZ != 0 && c2367131Hee.LIZJ != 0) {
                    C2367701HfZ<A> c2367701HfZ = this.LJ;
                    if (c2367701HfZ != 0) {
                        c2367131Hee.LJFF.floatValue();
                        T t2 = c2367131Hee.LIZIZ;
                        T t3 = c2367131Hee.LIZJ;
                        LIZLLL();
                        Object objLIZ = c2367701HfZ.LIZ(t2, t3);
                        if (objLIZ != null) {
                            return objLIZ;
                        }
                    }
                    return Integer.valueOf((int) (((Integer) c2367131Hee.LIZIZ).intValue() + (f * (((Integer) c2367131Hee.LIZJ).intValue() - r2))));
                }
                throw new IllegalStateException("Missing values for keyframe.");
            }
        };
    }

    public C2366811He8() {
        super(100);
    }

    public C2366811He8(List<C2367131Hee<Integer>> list) {
        super((List) list);
    }
}
