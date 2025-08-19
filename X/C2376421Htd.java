package X;

import android.animation.TimeInterpolator;
import android.animation.TypeEvaluator;
import android.graphics.Path;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.1Htd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2376421Htd implements InterfaceC2376261HtN {
    public final int a;
    public final AbstractC2376471Hti b;
    public final AbstractC2376471Hti c;
    public final TimeInterpolator d;
    public final List<AbstractC2376471Hti> e;
    public TypeEvaluator f;

    public void LJI() {
    }

    public List<AbstractC2376471Hti> LIZLLL() {
        return this.e;
    }

    public Class getType() {
        return this.b.c;
    }

    @Override // 
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public C2376421Htd mo32clone() {
        List<AbstractC2376471Hti> list = this.e;
        int size = list.size();
        AbstractC2376471Hti[] abstractC2376471HtiArr = new AbstractC2376471Hti[size];
        for (int i = 0; i < size; i++) {
            abstractC2376471HtiArr[i] = list.get(i).clone();
        }
        return new C2376421Htd(abstractC2376471HtiArr);
    }

    public String toString() {
        String strRelease = " ";
        for (int i = 0; i < this.a; i++) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            sb.append(this.e.get(i).LIZIZ());
            sb.append("  ");
            strRelease = StringBuilderCache.release(sb);
        }
        return strRelease;
    }

    @Override // X.InterfaceC2376261HtN
    public void setEvaluator(TypeEvaluator typeEvaluator) {
        this.f = typeEvaluator;
    }

    public static C2376351HtW LJIIIIZZ(Path path) {
        return new C2376351HtW(path);
    }

    public C2376421Htd(AbstractC2376471Hti... abstractC2376471HtiArr) {
        int length = abstractC2376471HtiArr.length;
        this.a = length;
        this.e = Arrays.asList(abstractC2376471HtiArr);
        this.b = abstractC2376471HtiArr[0];
        AbstractC2376471Hti abstractC2376471Hti = abstractC2376471HtiArr[length - 1];
        this.c = abstractC2376471Hti;
        this.d = abstractC2376471Hti.d;
    }

    public static C2376421Htd LIZIZ(float... fArr) {
        int length = fArr.length;
        C2376451Htg[] c2376451HtgArr = new C2376451Htg[Math.max(length, 2)];
        if (length == 1) {
            c2376451HtgArr[0] = new C2376451Htg(0.0f);
            c2376451HtgArr[1] = new C2376451Htg(1.0f, fArr[0]);
            Float.isNaN(fArr[0]);
        } else {
            c2376451HtgArr[0] = new C2376451Htg(0.0f, fArr[0]);
            for (int i = 1; i < length; i++) {
                c2376451HtgArr[i] = new C2376451Htg(i / (length - 1), fArr[i]);
                Float.isNaN(fArr[i]);
            }
        }
        return new C2376431Hte(c2376451HtgArr);
    }

    public static C2376421Htd LIZJ(int... iArr) {
        int length = iArr.length;
        C2376461Hth[] c2376461HthArr = new C2376461Hth[Math.max(length, 2)];
        if (length == 1) {
            c2376461HthArr[0] = new C2376461Hth(0.0f);
            c2376461HthArr[1] = new C2376461Hth(1.0f, iArr[0]);
        } else {
            c2376461HthArr[0] = new C2376461Hth(0.0f, iArr[0]);
            for (int i = 1; i < length; i++) {
                c2376461HthArr[i] = new C2376461Hth(i / (length - 1), iArr[i]);
            }
        }
        return new C2376441Htf(c2376461HthArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C2376421Htd LJFF(AbstractC2376471Hti... abstractC2376471HtiArr) {
        int length = abstractC2376471HtiArr.length;
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        for (AbstractC2376471Hti abstractC2376471Hti : abstractC2376471HtiArr) {
            if (abstractC2376471Hti instanceof C2376451Htg) {
                z = true;
            } else if (abstractC2376471Hti instanceof C2376461Hth) {
                z2 = true;
            } else {
                z3 = true;
            }
        }
        if (z) {
            if (!z2 && !z3) {
                C2376451Htg[] c2376451HtgArr = new C2376451Htg[length];
                while (i < length) {
                    c2376451HtgArr[i] = abstractC2376471HtiArr[i];
                    i++;
                }
                return new C2376431Hte(c2376451HtgArr);
            }
        } else if (z2 && !z && !z3) {
            C2376461Hth[] c2376461HthArr = new C2376461Hth[length];
            while (i < length) {
                c2376461HthArr[i] = abstractC2376471HtiArr[i];
                i++;
            }
            return new C2376441Htf(c2376461HthArr);
        }
        return new C2376421Htd(abstractC2376471HtiArr);
    }

    public static C2376421Htd LJII(Object... objArr) {
        int length = objArr.length;
        C2376481Htj[] c2376481HtjArr = new C2376481Htj[Math.max(length, 2)];
        if (length == 1) {
            c2376481HtjArr[0] = new C2376481Htj(0.0f, null);
            c2376481HtjArr[1] = new C2376481Htj(1.0f, objArr[0]);
        } else {
            c2376481HtjArr[0] = new C2376481Htj(0.0f, objArr[0]);
            for (int i = 1; i < length; i++) {
                c2376481HtjArr[i] = new C2376481Htj(i / (length - 1), objArr[i]);
            }
        }
        return new C2376421Htd(c2376481HtjArr);
    }

    @Override // X.InterfaceC2376261HtN
    public Object LJ(float f) {
        int i = this.a;
        if (i == 2) {
            TimeInterpolator timeInterpolator = this.d;
            if (timeInterpolator != null) {
                f = timeInterpolator.getInterpolation(f);
            }
            return this.f.evaluate(f, this.b.LIZIZ(), this.c.LIZIZ());
        }
        int i2 = 1;
        if (f <= 0.0f) {
            AbstractC2376471Hti abstractC2376471Hti = this.e.get(1);
            TimeInterpolator timeInterpolator2 = abstractC2376471Hti.d;
            if (timeInterpolator2 != null) {
                f = timeInterpolator2.getInterpolation(f);
            }
            AbstractC2376471Hti abstractC2376471Hti2 = this.b;
            float f2 = abstractC2376471Hti2.b;
            return this.f.evaluate((f - f2) / (abstractC2376471Hti.b - f2), abstractC2376471Hti2.LIZIZ(), abstractC2376471Hti.LIZIZ());
        }
        if (f >= 1.0f) {
            AbstractC2376471Hti abstractC2376471Hti3 = this.e.get(i - 2);
            TimeInterpolator timeInterpolator3 = this.c.d;
            if (timeInterpolator3 != null) {
                f = timeInterpolator3.getInterpolation(f);
            }
            float f3 = abstractC2376471Hti3.b;
            return this.f.evaluate((f - f3) / (this.c.b - f3), abstractC2376471Hti3.LIZIZ(), this.c.LIZIZ());
        }
        AbstractC2376471Hti abstractC2376471Hti4 = this.b;
        while (i2 < this.a) {
            AbstractC2376471Hti abstractC2376471Hti5 = this.e.get(i2);
            if (f < abstractC2376471Hti5.b) {
                TimeInterpolator timeInterpolator4 = abstractC2376471Hti5.d;
                if (timeInterpolator4 != null) {
                    f = timeInterpolator4.getInterpolation(f);
                }
                float f4 = abstractC2376471Hti4.b;
                return this.f.evaluate((f - f4) / (abstractC2376471Hti5.b - f4), abstractC2376471Hti4.LIZIZ(), abstractC2376471Hti5.LIZIZ());
            }
            i2++;
            abstractC2376471Hti4 = abstractC2376471Hti5;
        }
        return this.c.LIZIZ();
    }

    public static C2376351HtW LJIIIZ(Path path, float f) {
        return new C2376351HtW(path, f);
    }
}
