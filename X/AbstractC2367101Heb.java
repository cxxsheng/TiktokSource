package X;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1Heb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public abstract class AbstractC2367101Heb<K, A> {
    public final List<? extends C2367131Hee<K>> LIZJ;
    public C2367701HfZ<A> LJ;
    public C2367131Hee<K> LJFF;
    public final List<InterfaceC2366281HdH> LIZ = new ArrayList();
    public boolean LIZIZ = false;
    public float LIZLLL = 0.0f;

    public abstract A LJFF(C2367131Hee<K> c2367131Hee, float f);

    public float LIZJ() {
        if (this.LIZJ.isEmpty()) {
            return 1.0f;
        }
        return this.LIZJ.get(r1.size() - 1).LIZ();
    }

    public A LJ() {
        float interpolation;
        C2367131Hee<K> c2367131HeeLIZIZ = LIZIZ();
        Interpolator interpolator = LIZIZ().LIZLLL;
        if (interpolator == null) {
            interpolation = 0.0f;
        } else {
            interpolation = interpolator.getInterpolation(LIZLLL());
        }
        return LJFF(c2367131HeeLIZIZ, interpolation);
    }

    public void LJI() {
        for (int i = 0; i < ((ArrayList) this.LIZ).size(); i++) {
            ((InterfaceC2366281HdH) ((ArrayList) this.LIZ).get(i)).onValueChanged();
        }
    }

    public final float LIZLLL() {
        if (this.LIZIZ) {
            return 0.0f;
        }
        C2367131Hee<K> c2367131HeeLIZIZ = LIZIZ();
        if (c2367131HeeLIZIZ.LIZLLL == null) {
            return 0.0f;
        }
        return (this.LIZLLL - c2367131HeeLIZIZ.LIZIZ()) / (c2367131HeeLIZIZ.LIZ() - c2367131HeeLIZIZ.LIZIZ());
    }

    public final C2367131Hee<K> LIZIZ() {
        C2367131Hee<K> c2367131Hee = this.LJFF;
        if (c2367131Hee != null) {
            float f = this.LIZLLL;
            if (f >= c2367131Hee.LIZIZ() && f < c2367131Hee.LIZ()) {
                return this.LJFF;
            }
        }
        C2367131Hee<K> c2367131Hee2 = this.LIZJ.get(r1.size() - 1);
        if (this.LIZLLL < c2367131Hee2.LIZIZ()) {
            int size = this.LIZJ.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                c2367131Hee2 = this.LIZJ.get(size);
                float f2 = this.LIZLLL;
                if (f2 >= c2367131Hee2.LIZIZ() && f2 < c2367131Hee2.LIZ()) {
                    break;
                }
            }
        }
        this.LJFF = c2367131Hee2;
        return c2367131Hee2;
    }

    public final void LIZ(InterfaceC2366281HdH interfaceC2366281HdH) {
        ((ArrayList) this.LIZ).add(interfaceC2366281HdH);
    }

    public final void LJIIIIZZ(C2367701HfZ<A> c2367701HfZ) {
        C2367701HfZ<A> c2367701HfZ2 = this.LJ;
        if (c2367701HfZ2 != null) {
            c2367701HfZ2.getClass();
        }
        this.LJ = c2367701HfZ;
    }

    public AbstractC2367101Heb(List<? extends C2367131Hee<K>> list) {
        this.LIZJ = list;
    }

    public void LJII(float f) {
        float fLIZIZ;
        if (this.LIZJ.isEmpty()) {
            fLIZIZ = 0.0f;
        } else {
            fLIZIZ = this.LIZJ.get(0).LIZIZ();
        }
        if (f < fLIZIZ) {
            if (this.LIZJ.isEmpty()) {
                f = 0.0f;
            } else {
                f = this.LIZJ.get(0).LIZIZ();
            }
        } else if (f > LIZJ()) {
            f = LIZJ();
        }
        if (f == this.LIZLLL) {
            return;
        }
        this.LIZLLL = f;
        LJI();
    }
}
