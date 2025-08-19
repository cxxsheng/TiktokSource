package X;

import android.animation.TimeInterpolator;
import android.animation.TypeEvaluator;
import java.util.List;

/* renamed from: X.1Htf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2376441Htf extends C2376421Htd implements InterfaceC2376281HtP {
    public int g;
    public int h;
    public int i;
    public boolean j;

    @Override // X.C2376421Htd, X.InterfaceC2376271HtO
    public void LJI() {
        this.j = true;
    }

    @Override // X.C2376421Htd, X.InterfaceC2376271HtO
    public Class getType() {
        return Integer.class;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C2376421Htd
    /* renamed from: LJIIJJI, reason: merged with bridge method [inline-methods] */
    public C2376441Htf mo32clone() {
        List<AbstractC2376471Hti> list = this.e;
        int size = list.size();
        C2376461Hth[] c2376461HthArr = new C2376461Hth[size];
        for (int i = 0; i < size; i++) {
            c2376461HthArr[i] = list.get(i).clone();
        }
        return new C2376441Htf(c2376461HthArr);
    }

    public C2376441Htf(C2376461Hth... c2376461HthArr) {
        super(c2376461HthArr);
        this.j = true;
    }

    @Override // X.C2376421Htd, X.InterfaceC2376261HtN
    public Object LJ(float f) {
        return Integer.valueOf(LJIILLIIL(f));
    }

    @Override // X.InterfaceC2376281HtP
    public int LJIILLIIL(float f) {
        int i = this.a;
        if (i == 2) {
            if (this.j) {
                this.j = false;
                this.g = ((C2376461Hth) this.e.get(0)).e;
                int i2 = ((C2376461Hth) this.e.get(1)).e;
                this.h = i2;
                this.i = i2 - this.g;
            }
            TimeInterpolator timeInterpolator = this.d;
            if (timeInterpolator != null) {
                f = timeInterpolator.getInterpolation(f);
            }
            TypeEvaluator typeEvaluator = this.f;
            if (typeEvaluator == null) {
                return this.g + ((int) (f * this.i));
            }
            return ((Number) typeEvaluator.evaluate(f, Integer.valueOf(this.g), Integer.valueOf(this.h))).intValue();
        }
        if (f <= 0.0f) {
            C2376461Hth c2376461Hth = (C2376461Hth) this.e.get(0);
            C2376461Hth c2376461Hth2 = (C2376461Hth) this.e.get(1);
            int i3 = c2376461Hth.e;
            int i4 = c2376461Hth2.e;
            float f2 = c2376461Hth.b;
            float f3 = c2376461Hth2.b;
            TimeInterpolator timeInterpolator2 = c2376461Hth2.d;
            if (timeInterpolator2 != null) {
                f = timeInterpolator2.getInterpolation(f);
            }
            float f4 = (f - f2) / (f3 - f2);
            TypeEvaluator typeEvaluator2 = this.f;
            if (typeEvaluator2 == null) {
                return i3 + ((int) (f4 * (i4 - i3)));
            }
            return ((Number) typeEvaluator2.evaluate(f4, Integer.valueOf(i3), Integer.valueOf(i4))).intValue();
        }
        if (f >= 1.0f) {
            C2376461Hth c2376461Hth3 = (C2376461Hth) this.e.get(i - 2);
            C2376461Hth c2376461Hth4 = (C2376461Hth) this.e.get(this.a - 1);
            int i5 = c2376461Hth3.e;
            int i6 = c2376461Hth4.e;
            float f5 = c2376461Hth3.b;
            float f6 = c2376461Hth4.b;
            TimeInterpolator timeInterpolator3 = c2376461Hth4.d;
            if (timeInterpolator3 != null) {
                f = timeInterpolator3.getInterpolation(f);
            }
            float f7 = (f - f5) / (f6 - f5);
            TypeEvaluator typeEvaluator3 = this.f;
            if (typeEvaluator3 == null) {
                return i5 + ((int) (f7 * (i6 - i5)));
            }
            return ((Number) typeEvaluator3.evaluate(f7, Integer.valueOf(i5), Integer.valueOf(i6))).intValue();
        }
        C2376461Hth c2376461Hth5 = (C2376461Hth) this.e.get(0);
        int i7 = 1;
        while (true) {
            int i8 = this.a;
            if (i7 < i8) {
                C2376461Hth c2376461Hth6 = (C2376461Hth) this.e.get(i7);
                if (f < c2376461Hth6.b) {
                    TimeInterpolator timeInterpolator4 = c2376461Hth6.d;
                    if (timeInterpolator4 != null) {
                        f = timeInterpolator4.getInterpolation(f);
                    }
                    float f8 = c2376461Hth5.b;
                    float f9 = (f - f8) / (c2376461Hth6.b - f8);
                    int i9 = c2376461Hth5.e;
                    int i10 = c2376461Hth6.e;
                    TypeEvaluator typeEvaluator4 = this.f;
                    if (typeEvaluator4 == null) {
                        return i9 + ((int) (f9 * (i10 - i9)));
                    }
                    return ((Number) typeEvaluator4.evaluate(f9, Integer.valueOf(i9), Integer.valueOf(i10))).intValue();
                }
                i7++;
                c2376461Hth5 = c2376461Hth6;
            } else {
                return ((Number) this.e.get(i8 - 1).LIZIZ()).intValue();
            }
        }
    }
}
