package X;

import java.util.List;

/* renamed from: X.1He6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2366791He6 extends AbstractC2367241Hep<C2366471Hda, C2366471Hda> {
    @Override // X.InterfaceC2367231Heo
    public final AbstractC2367101Heb<C2366471Hda, C2366471Hda> LIZ() {
        final List<C2367131Hee<V>> list = this.LIZ;
        return new AbstractC2367081HeZ<C2366471Hda>(list) { // from class: X.1He7
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC2367101Heb
            public final Object LJFF(C2367131Hee c2367131Hee, float f) {
                T t2;
                T t3 = c2367131Hee.LIZIZ;
                if (t3 != 0 && (t2 = c2367131Hee.LIZJ) != 0) {
                    C2366471Hda c2366471Hda = (C2366471Hda) t3;
                    C2366471Hda c2366471Hda2 = (C2366471Hda) t2;
                    C2367701HfZ<A> c2367701HfZ = this.LJ;
                    if (c2367701HfZ != 0) {
                        c2367131Hee.LJFF.floatValue();
                        LIZLLL();
                        Object objLIZ = c2367701HfZ.LIZ(c2366471Hda, c2366471Hda2);
                        if (objLIZ != null) {
                            return objLIZ;
                        }
                    }
                    float f2 = c2366471Hda.LIZ;
                    float f3 = f2 + ((c2366471Hda2.LIZ - f2) * f);
                    float f4 = c2366471Hda.LIZIZ;
                    float f5 = f4 + (f * (c2366471Hda2.LIZIZ - f4));
                    Object[] objArr = C2366491Hdc.LIZIZ.LIZ;
                    Object obj = objArr[0];
                    if (obj != null) {
                        objArr[0] = null;
                    } else {
                        obj = objArr[1];
                        if (obj != null) {
                            objArr[1] = null;
                        } else {
                            obj = objArr[2];
                            if (obj != null) {
                                objArr[2] = null;
                            } else {
                                obj = null;
                            }
                        }
                    }
                    C2366471Hda c2366471Hda3 = (C2366471Hda) obj;
                    if (c2366471Hda3 == null) {
                        return new C2366471Hda(f3, f5);
                    }
                    c2366471Hda3.LIZ = f3;
                    c2366471Hda3.LIZIZ = f5;
                    return c2366471Hda3;
                }
                throw new IllegalStateException("Missing values for keyframe.");
            }
        };
    }

    public C2366791He6() {
        super(new C2366471Hda(1.0f, 1.0f));
    }

    public C2366791He6(List<C2367131Hee<C2366471Hda>> list) {
        super((List) list);
    }

    public C2366791He6(C2366471Hda c2366471Hda) {
        super(c2366471Hda);
    }
}
