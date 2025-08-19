package X;

import java.util.WeakHashMap;

/* renamed from: X.1H1K, reason: invalid class name */
/* loaded from: classes48.dex */
public abstract class C1H1K implements InterfaceC2355171H1c {
    public static final WeakHashMap<C1H1K, Object> LJII = new WeakHashMap<>();
    public static final ThreadLocal LJIIIIZZ = new ThreadLocal();
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public C1H1U LJI;

    public abstract int LIZIZ();

    public abstract boolean LIZLLL(C1H1U c1h1u);

    public int LIZ() {
        return this.LIZLLL;
    }

    public int LIZJ() {
        return this.LIZJ;
    }

    public C1H1K() {
        this(0);
    }

    public final void finalize() {
        ThreadLocal threadLocal = LJIIIIZZ;
        threadLocal.set(C1H1K.class);
        LJ();
        threadLocal.set(null);
    }

    public void LJ() {
        C1H1U c1h1u = this.LJI;
        if (c1h1u != null && this.LIZ != -1) {
            C1H1F c1h1f = (C1H1F) c1h1u;
            if (this.LIZIZ == 1) {
                synchronized (c1h1f.LJJIFFI) {
                    C661120Ppj c661120Ppj = c1h1f.LJJIFFI;
                    int i = this.LIZ;
                    int[] iArr = c661120Ppj.LIZ;
                    int length = iArr.length;
                    int i2 = c661120Ppj.LIZIZ;
                    if (length == i2) {
                        int[] iArr2 = new int[i2 + i2];
                        System.arraycopy(iArr, 0, iArr2, 0, i2);
                        c661120Ppj.LIZ = iArr2;
                    }
                    int[] iArr3 = c661120Ppj.LIZ;
                    int i3 = c661120Ppj.LIZIZ;
                    c661120Ppj.LIZIZ = i3 + 1;
                    iArr3[i3] = i;
                }
            }
            this.LIZ = -1;
        }
        this.LIZIZ = 0;
        this.LJI = null;
    }

    public C1H1K(int i) {
        this.LIZJ = -1;
        this.LIZLLL = -1;
        this.LJI = null;
        this.LIZ = 0;
        this.LIZIZ = 0;
        WeakHashMap<C1H1K, Object> weakHashMap = LJII;
        synchronized (weakHashMap) {
            weakHashMap.put(this, null);
        }
    }
}
