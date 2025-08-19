package X;

import android.animation.TimeInterpolator;
import android.animation.TypeEvaluator;
import java.util.List;

/* renamed from: X.1Hte, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2376431Hte extends C2376421Htd implements InterfaceC2376271HtO {
    public float g;
    public float h;
    public float i;
    public boolean j;

    @Override // X.C2376421Htd, X.InterfaceC2376271HtO
    public void LJI() {
        this.j = true;
    }

    @Override // X.C2376421Htd, X.InterfaceC2376271HtO
    public Class getType() {
        return Float.class;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C2376421Htd
    /* renamed from: LJIIJJI, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public C2376431Hte mo32clone() {
        List<AbstractC2376471Hti> list = this.e;
        int size = list.size();
        C2376451Htg[] c2376451HtgArr = new C2376451Htg[size];
        for (int i = 0; i < size; i++) {
            c2376451HtgArr[i] = list.get(i).clone();
        }
        return new C2376431Hte(c2376451HtgArr);
    }

    public C2376431Hte(C2376451Htg... c2376451HtgArr) {
        super(c2376451HtgArr);
        this.j = true;
    }

    @Override // X.C2376421Htd, X.InterfaceC2376261HtN
    public Object LJ(float f) {
        return Float.valueOf(LJIIJ(f));
    }

    @Override // X.InterfaceC2376271HtO
    public float LJIIJ(float f) {
        int i = this.a;
        if (i == 2) {
            if (this.j) {
                this.j = false;
                this.g = ((C2376451Htg) this.e.get(0)).e;
                float f2 = ((C2376451Htg) this.e.get(1)).e;
                this.h = f2;
                this.i = f2 - this.g;
            }
            TimeInterpolator timeInterpolator = this.d;
            if (timeInterpolator != null) {
                f = timeInterpolator.getInterpolation(f);
            }
            TypeEvaluator typeEvaluator = this.f;
            if (typeEvaluator == null) {
                return this.g + (f * this.i);
            }
            return ((Number) typeEvaluator.evaluate(f, Float.valueOf(this.g), Float.valueOf(this.h))).floatValue();
        }
        if (f <= 0.0f) {
            C2376451Htg c2376451Htg = (C2376451Htg) this.e.get(0);
            C2376451Htg c2376451Htg2 = (C2376451Htg) this.e.get(1);
            float f3 = c2376451Htg.e;
            float f4 = c2376451Htg2.e;
            float f5 = c2376451Htg.b;
            float f6 = c2376451Htg2.b;
            TimeInterpolator timeInterpolator2 = c2376451Htg2.d;
            if (timeInterpolator2 != null) {
                f = timeInterpolator2.getInterpolation(f);
            }
            float f7 = (f - f5) / (f6 - f5);
            TypeEvaluator typeEvaluator2 = this.f;
            if (typeEvaluator2 == null) {
                return f3 + (f7 * (f4 - f3));
            }
            return ((Number) typeEvaluator2.evaluate(f7, Float.valueOf(f3), Float.valueOf(f4))).floatValue();
        }
        if (f >= 1.0f) {
            C2376451Htg c2376451Htg3 = (C2376451Htg) this.e.get(i - 2);
            C2376451Htg c2376451Htg4 = (C2376451Htg) this.e.get(this.a - 1);
            float f8 = c2376451Htg3.e;
            float f9 = c2376451Htg4.e;
            float f10 = c2376451Htg3.b;
            float f11 = c2376451Htg4.b;
            TimeInterpolator timeInterpolator3 = c2376451Htg4.d;
            if (timeInterpolator3 != null) {
                f = timeInterpolator3.getInterpolation(f);
            }
            float f12 = (f - f10) / (f11 - f10);
            TypeEvaluator typeEvaluator3 = this.f;
            if (typeEvaluator3 == null) {
                return f8 + (f12 * (f9 - f8));
            }
            return ((Number) typeEvaluator3.evaluate(f12, Float.valueOf(f8), Float.valueOf(f9))).floatValue();
        }
        C2376451Htg c2376451Htg5 = (C2376451Htg) this.e.get(0);
        int i2 = 1;
        while (true) {
            int i3 = this.a;
            if (i2 < i3) {
                C2376451Htg c2376451Htg6 = (C2376451Htg) this.e.get(i2);
                if (f < c2376451Htg6.b) {
                    TimeInterpolator timeInterpolator4 = c2376451Htg6.d;
                    if (timeInterpolator4 != null) {
                        f = timeInterpolator4.getInterpolation(f);
                    }
                    float f13 = c2376451Htg5.b;
                    float f14 = (f - f13) / (c2376451Htg6.b - f13);
                    float f15 = c2376451Htg5.e;
                    float f16 = c2376451Htg6.e;
                    TypeEvaluator typeEvaluator4 = this.f;
                    if (typeEvaluator4 == null) {
                        return f15 + (f14 * (f16 - f15));
                    }
                    return ((Number) typeEvaluator4.evaluate(f14, Float.valueOf(f15), Float.valueOf(f16))).floatValue();
                }
                i2++;
                c2376451Htg5 = c2376451Htg6;
            } else {
                return ((Number) this.e.get(i3 - 1).LIZIZ()).floatValue();
            }
        }
    }
}
