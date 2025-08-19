package X;

import java.util.List;

/* renamed from: X.1HeD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2366861HeD extends AbstractC2367241Hep<Integer, Integer> {
    @Override // X.InterfaceC2367231Heo
    public final AbstractC2367101Heb<Integer, Integer> LIZ() {
        final List<C2367131Hee<V>> list = this.LIZ;
        return new AbstractC2367081HeZ<Integer>(list) { // from class: X.1HeC
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC2367101Heb
            public final Object LJFF(C2367131Hee c2367131Hee, float f) {
                T t2 = c2367131Hee.LIZIZ;
                if (t2 != 0 && c2367131Hee.LIZJ != 0) {
                    int iIntValue = ((Integer) t2).intValue();
                    int iIntValue2 = ((Integer) c2367131Hee.LIZJ).intValue();
                    C2367701HfZ<A> c2367701HfZ = this.LJ;
                    if (c2367701HfZ != 0) {
                        c2367131Hee.LJFF.floatValue();
                        Integer numValueOf = Integer.valueOf(iIntValue);
                        Integer numValueOf2 = Integer.valueOf(iIntValue2);
                        LIZLLL();
                        Object objLIZ = c2367701HfZ.LIZ(numValueOf, numValueOf2);
                        if (objLIZ != null) {
                            return objLIZ;
                        }
                    }
                    return Integer.valueOf(C2348261GpJ.LIZJ(f, iIntValue, iIntValue2));
                }
                throw new IllegalStateException("Missing values for keyframe.");
            }
        };
    }

    public C2366861HeD(List<C2367131Hee<Integer>> list) {
        super((List) list);
    }
}
