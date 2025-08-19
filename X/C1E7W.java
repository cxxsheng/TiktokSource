package X;

import java.lang.ref.WeakReference;

/* renamed from: X.1E7W, reason: invalid class name */
/* loaded from: classes46.dex */
public abstract class C1E7W {
    public final WeakReference<C1E7V> a;
    public final int b;
    public final int c;
    public long d;
    public boolean e;
    public int f;
    public long g = -1;
    public long h;

    public abstract void LIZIZ();

    public abstract void LIZJ();

    public final void LIZ(long j) {
        boolean z;
        if (this.a.get() == null) {
            LIZIZ();
            this.d = 0L;
            this.h = 0L;
            this.f = -1;
            return;
        }
        if (this.d == 0) {
            this.d = j;
        }
        long j2 = j - this.d;
        int i = this.c;
        if (((int) j2) / i > this.f) {
            z = true;
        } else {
            z = false;
        }
        if (this.e && z) {
            this.a.get().onProgressUpdate(this.b);
            LIZIZ();
            this.d = 0L;
            this.f = -1;
            this.a.get().onStop();
            return;
        }
        long j3 = j2 % i;
        if (j - this.h >= this.g) {
            this.h = j;
            this.a.get().onProgressUpdate((j3 / this.c) * this.b);
        }
        this.f = ((int) (j - this.d)) / this.c;
        LIZJ();
    }

    public C1E7W(C1E7V c1e7v, int i, int i2) {
        this.a = new WeakReference<>(c1e7v);
        this.b = i2;
        this.c = Math.round((i2 / i) * 1000.0f);
    }
}
