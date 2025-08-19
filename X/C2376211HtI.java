package X;

import android.animation.TimeInterpolator;
import android.animation.TypeEvaluator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: X.1HtI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2376211HtI extends AbstractC2376131HtA {
    public static final ThreadLocal<RunnableC2376221HtJ> x = new ThreadLocal<>();
    public static final TimeInterpolator y = new AccelerateDecelerateInterpolator();
    public long c;
    public boolean e;
    public boolean f;
    public int g;
    public boolean h;
    public long i;
    public int j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f5004m;
    public boolean n;
    public long q;

    /* renamed from: t, reason: collision with root package name */
    public ArrayList<InterfaceC662580Ps5> f5005t;
    public C2376231HtK[] u;
    public boolean v;
    public HashMap<String, C2376231HtK> w;
    public float d = -1.0f;
    public long o = (long) 300.0f;
    public long p = 300;
    public final int r = 1;
    public TimeInterpolator s = y;

    @Override // X.AbstractC2376131HtA
    public final void LJII() {
    }

    @Override // X.AbstractC2376131HtA
    public final boolean LIZJ() {
        if (this.j == 1 || this.k) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC2376131HtA
    public final synchronized void LJIIJJI() {
        LJJIIZI();
    }

    public final Object LJIJJLI() {
        C2376231HtK[] c2376231HtKArr = this.u;
        if (c2376231HtKArr != null && c2376231HtKArr.length > 0) {
            return c2376231HtKArr[0].LIZJ();
        }
        return null;
    }

    public final void LJIL() {
        TypeEvaluator typeEvaluator;
        if (!this.n) {
            int length = this.u.length;
            for (int i = 0; i < length; i++) {
                C2376231HtK c2376231HtK = this.u[i];
                if (c2376231HtK.e == null) {
                    Class cls = c2376231HtK.b;
                    if (cls == Integer.class) {
                        typeEvaluator = C2376231HtK.g;
                    } else if (cls == Float.class) {
                        typeEvaluator = C2376231HtK.h;
                    } else {
                        typeEvaluator = null;
                    }
                    c2376231HtK.e = typeEvaluator;
                }
                TypeEvaluator typeEvaluator2 = c2376231HtK.e;
                if (typeEvaluator2 != null) {
                    c2376231HtK.c.setEvaluator(typeEvaluator2);
                }
            }
            this.n = true;
        }
    }

    public final void LJJ() {
        ArrayList<InterfaceC2376201HtH> arrayList = this.a;
        if (arrayList != null && !this.f5004m) {
            ArrayList arrayList2 = (ArrayList) arrayList.clone();
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                ((InterfaceC2376201HtH) arrayList2.get(i)).LIZJ(this);
            }
        }
        this.f5004m = true;
    }

    @Override // X.AbstractC2376131HtA
    /* renamed from: LJIIZILJ, reason: merged with bridge method [inline-methods] */
    public final C2376211HtI clone() {
        C2376211HtI c2376211HtI = (C2376211HtI) super.clone();
        if (this.f5005t != null) {
            c2376211HtI.f5005t = new ArrayList<>(this.f5005t);
        }
        c2376211HtI.d = -1.0f;
        c2376211HtI.e = false;
        c2376211HtI.f = false;
        c2376211HtI.g = 0;
        c2376211HtI.n = false;
        c2376211HtI.j = 0;
        c2376211HtI.h = false;
        C2376231HtK[] c2376231HtKArr = this.u;
        if (c2376231HtKArr != null) {
            int length = c2376231HtKArr.length;
            c2376211HtI.u = new C2376231HtK[length];
            c2376211HtI.w = new HashMap<>(length);
            for (int i = 0; i < length; i++) {
                C2376231HtK c2376231HtKClone = c2376231HtKArr[i].clone();
                c2376211HtI.u[i] = c2376231HtKClone;
                c2376211HtI.w.put(c2376231HtKClone.a, c2376231HtKClone);
            }
        }
        return c2376211HtI;
    }

    public final void LJJII() {
        float f;
        boolean z;
        long j = this.p;
        if (j > 0) {
            f = 0 / j;
        } else {
            f = 1.0f;
        }
        LJIL();
        if (f < 0.0f) {
            f = 0.0f;
        }
        int i = (int) f;
        if (f == 1.0f) {
            i--;
        } else if (f > 1.0f) {
            if (i >= 1) {
                i--;
                f = 1.0f;
            } else {
                if (this.r == 2) {
                    if (i % 2 != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.e = z;
                }
                f %= 1.0f;
            }
        } else {
            this.e = this.f;
        }
        this.g = i;
        this.c = AnimationUtils.currentAnimationTimeMillis() - ((long) (this.o * f));
        if (this.j != 1) {
            this.d = f;
            this.j = 2;
        }
        if (this.e) {
            f = 1.0f - f;
        }
        LJIILL(f);
    }

    public final synchronized void LJJIIZI() {
        this.f = false;
        this.e = false;
        if (this.g > 0) {
            int i = this.r;
        }
        int i2 = this.j;
        this.j = 0;
        this.l = true;
        this.h = false;
        this.o = (long) (this.p * 1.0f);
        boolean z = this.v;
        ThreadLocal<RunnableC2376221HtJ> threadLocal = x;
        RunnableC2376221HtJ runnableC2376221HtJ = threadLocal.get();
        if (runnableC2376221HtJ == null) {
            runnableC2376221HtJ = new RunnableC2376221HtJ(z);
            threadLocal.set(runnableC2376221HtJ);
        }
        runnableC2376221HtJ.c.add(this);
        if (this.q == 0) {
            if (i2 != 2) {
                LJJII();
            }
            this.j = 0;
            this.k = true;
            LJJ();
        }
        runnableC2376221HtJ.LIZ();
    }

    @Override // X.AbstractC2376131HtA
    public final synchronized void cancel() {
        boolean z = this.v;
        ThreadLocal<RunnableC2376221HtJ> threadLocal = x;
        RunnableC2376221HtJ runnableC2376221HtJ = threadLocal.get();
        if (runnableC2376221HtJ == null) {
            runnableC2376221HtJ = new RunnableC2376221HtJ(z);
            threadLocal.set(runnableC2376221HtJ);
        }
        if (this.j != 0 || runnableC2376221HtJ.c.contains(this) || runnableC2376221HtJ.d.contains(this)) {
            if ((this.l || this.k) && this.a != null) {
                if (!this.k) {
                    LJJ();
                }
                Iterator it = ((ArrayList) this.a.clone()).iterator();
                while (it.hasNext()) {
                    ((InterfaceC2376201HtH) it.next()).LIZIZ();
                }
            }
            LJIJJ(runnableC2376221HtJ);
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ValueAnimator@");
        sb.append(Integer.toHexString(hashCode()));
        String strRelease = StringBuilderCache.release(sb);
        if (this.u != null) {
            for (int i = 0; i < this.u.length; i++) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append("\n    ");
                sb2.append(this.u[i].toString());
                strRelease = StringBuilderCache.release(sb2);
            }
        }
        return strRelease;
    }

    @Override // X.AbstractC2376131HtA
    public final /* bridge */ /* synthetic */ AbstractC2376131HtA LJIIIIZZ(long j) {
        LJJIIJ(j);
        return this;
    }

    public final void LJJIIZ(long j) {
        this.q = (long) (j * 1.0f);
    }

    @Override // X.AbstractC2376131HtA
    public final void LJIIIZ(TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            this.s = timeInterpolator;
        } else {
            this.s = new LinearInterpolator();
        }
    }

    public final void LJIILIIL(InterfaceC662580Ps5 interfaceC662580Ps5) {
        if (this.f5005t == null) {
            this.f5005t = new ArrayList<>();
        }
        this.f5005t.add(interfaceC662580Ps5);
    }

    public static C2376211HtI LJJI(final float... fArr) {
        C2376211HtI c2376211HtI = new C2376211HtI();
        if (fArr.length != 0) {
            C2376231HtK[] c2376231HtKArr = c2376211HtI.u;
            if (c2376231HtKArr != null && c2376231HtKArr.length != 0) {
                c2376231HtKArr[0].LJFF(fArr);
            } else {
                TypeEvaluator typeEvaluator = C2376231HtK.g;
                C2376231HtK[] c2376231HtKArr2 = {new C2376231HtK(fArr) { // from class: X.1HtM
                    public InterfaceC2376271HtO i;
                    public float j;

                    static {
                        new HashMap();
                    }

                    @Override // X.C2376231HtK
                    public final Object LIZJ() {
                        return Float.valueOf(this.j);
                    }

                    @Override // X.C2376231HtK
                    /* renamed from: LIZIZ */
                    public final C2376231HtK clone() {
                        C2376251HtM c2376251HtM = (C2376251HtM) super.clone();
                        c2376251HtM.i = (InterfaceC2376271HtO) c2376251HtM.c;
                        return c2376251HtM;
                    }

                    @Override // X.C2376231HtK
                    public final Object clone() {
                        C2376251HtM c2376251HtM = (C2376251HtM) super.clone();
                        c2376251HtM.i = (InterfaceC2376271HtO) c2376251HtM.c;
                        return c2376251HtM;
                    }

                    {
                        LJFF(fArr);
                    }

                    @Override // X.C2376231HtK
                    public final void LIZ(float f) {
                        this.j = this.i.LJIIJ(f);
                    }

                    @Override // X.C2376231HtK
                    public final void LJFF(float... fArr2) {
                        super.LJFF(fArr2);
                        this.i = (InterfaceC2376271HtO) this.c;
                    }
                }};
                c2376211HtI.u = c2376231HtKArr2;
                HashMap<String, C2376231HtK> map = new HashMap<>(1);
                c2376211HtI.w = map;
                C2376231HtK c2376231HtK = c2376231HtKArr2[0];
                map.put(c2376231HtK.a, c2376231HtK);
                c2376211HtI.n = false;
            }
            c2376211HtI.n = false;
        }
        return c2376211HtI;
    }

    public final void LJIILL(float f) {
        float interpolation = this.s.getInterpolation(f);
        int length = this.u.length;
        for (int i = 0; i < length; i++) {
            this.u[i].LIZ(interpolation);
        }
        ArrayList<InterfaceC662580Ps5> arrayList = this.f5005t;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                this.f5005t.get(i2).LIZ(this);
            }
        }
    }

    public final void LJJIIJ(long j) {
        if (j >= 0) {
            this.p = j;
            this.o = (long) (j * 1.0f);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Animators cannot have negative duration: ");
            sb.append(j);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
    }

    public final void LJIJJ(RunnableC2376221HtJ runnableC2376221HtJ) {
        runnableC2376221HtJ.a.remove(this);
        runnableC2376221HtJ.c.remove(this);
        runnableC2376221HtJ.d.remove(this);
        this.j = 0;
        if ((this.l || this.k) && this.a != null) {
            if (!this.k) {
                LJJ();
            }
            ArrayList arrayList = (ArrayList) this.a.clone();
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((InterfaceC2376201HtH) arrayList.get(i)).LIZLLL(this);
            }
        }
        this.k = false;
        this.l = false;
        this.f5004m = false;
        this.e = false;
        this.f = false;
        this.g = 0;
    }
}
