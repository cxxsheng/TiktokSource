package X;

import com.airbnb.lottie.value.LottieValueCallback;
import java.util.List;

/* renamed from: X.1HeI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2366911HeI extends AbstractC2367251Heq<C2366481Hdb, C2366481Hdb> {
    @Override // X.InterfaceC2367221Hen
    public final AbstractC2367111Hec<C2366481Hdb, C2366481Hdb> LIZ() {
        final List<C2367121Hed<V>> list = this.LIZ;
        return new AbstractC2367091Hea<C2366481Hdb>(list) { // from class: X.1HeM
            public final C2366481Hdb LJIIJ;

            {
                if (C2368421Hgj.LIZJ.LIZ) {
                    this.LJIIJ = new C2366481Hdb();
                } else {
                    this.LJIIJ = null;
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC2367111Hec
            public final Object LJII(C2367121Hed c2367121Hed, float f) {
                T t2;
                C2366481Hdb c2366481Hdb;
                T t3 = c2367121Hed.LIZIZ;
                if (t3 != 0 && (t2 = c2367121Hed.LIZJ) != 0) {
                    C2366481Hdb c2366481Hdb2 = (C2366481Hdb) t3;
                    C2366481Hdb c2366481Hdb3 = (C2366481Hdb) t2;
                    LottieValueCallback<A> lottieValueCallback = this.LJFF;
                    if (lottieValueCallback != 0) {
                        return lottieValueCallback.getValueInternal(c2367121Hed.LJ, c2367121Hed.LJFF.floatValue(), c2366481Hdb2, c2366481Hdb3, f, LJ(), this.LJ);
                    }
                    if (C2368421Hgj.LIZJ.LIZ && (c2366481Hdb = this.LJIIJ) != null) {
                        float f2 = c2366481Hdb2.LIZ;
                        float f3 = f2 + ((c2366481Hdb3.LIZ - f2) * f);
                        float f4 = c2366481Hdb2.LIZIZ;
                        float f5 = f4 + (f * (c2366481Hdb3.LIZIZ - f4));
                        c2366481Hdb.LIZ = f3;
                        c2366481Hdb.LIZIZ = f5;
                        return c2366481Hdb;
                    }
                    float f6 = c2366481Hdb2.LIZ;
                    float f7 = f6 + ((c2366481Hdb3.LIZ - f6) * f);
                    float f8 = c2366481Hdb2.LIZIZ;
                    return new C2366481Hdb(f7, f8 + (f * (c2366481Hdb3.LIZIZ - f8)));
                }
                throw new IllegalStateException("Missing values for keyframe.");
            }
        };
    }

    public C2366911HeI() {
        super(new C2366481Hdb(1.0f, 1.0f));
    }

    public C2366911HeI(List<C2367121Hed<C2366481Hdb>> list) {
        super((List) list);
    }

    public C2366911HeI(C2366481Hdb c2366481Hdb) {
        super(c2366481Hdb);
    }
}
