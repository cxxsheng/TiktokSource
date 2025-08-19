package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0I4i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C464770I4i implements C0I5C {
    public long LIZ;
    public long LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;
    public final boolean LJIIJ;
    public final boolean LJIIJJI;
    public final boolean LJIIL;
    public final boolean LJIILIIL;
    public final boolean LJIILJJIL;
    public final boolean LJIILL;
    public final boolean LJIILLIIL;
    public final boolean LJIIZILJ;

    @Override // X.C0I5C
    public final boolean isEnable() {
        return this.LIZJ;
    }

    public C464770I4i() {
        this.LIZ = 5000L;
        this.LIZIZ = 43200000L;
    }

    @Override // X.C0I5C
    public final long getDelayTime() {
        if (this.LIZ <= 0) {
            this.LIZ = 5000L;
        }
        return this.LIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoaderWorkerConfig{delayTime=");
        sb.append(this.LIZ);
        sb.append(", pollingInterval=");
        sb.append(this.LIZIZ);
        sb.append(", enable=");
        sb.append(this.LIZJ);
        sb.append(", enableDA0=");
        sb.append(this.LIZLLL);
        sb.append(", enableDB0=");
        sb.append(this.LJ);
        sb.append(", enableDI0=");
        sb.append(this.LJFF);
        sb.append(", enableDM0=");
        sb.append(this.LJI);
        sb.append(", enableDR0=");
        sb.append(this.LJII);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C464770I4i(C464780I4j c464780I4j) {
        this.LIZ = c464780I4j.LIZ;
        this.LIZIZ = c464780I4j.LIZIZ;
        this.LIZJ = c464780I4j.LIZJ;
        this.LIZLLL = c464780I4j.LIZLLL;
        this.LJ = c464780I4j.LJ;
        this.LJFF = c464780I4j.LJFF;
        this.LJI = c464780I4j.LJI;
        this.LJII = c464780I4j.LJII;
        this.LJIIIIZZ = c464780I4j.LJIIIIZZ;
        this.LJIIIZ = c464780I4j.LJIIIZ;
        this.LJIIJ = c464780I4j.LJIIJ;
        this.LJIIJJI = c464780I4j.LJIIJJI;
        this.LJIIL = c464780I4j.LJIIL;
        this.LJIILIIL = c464780I4j.LJIILIIL;
        this.LJIILJJIL = c464780I4j.LJIILJJIL;
        this.LJIILL = c464780I4j.LJIILL;
        this.LJIILLIIL = c464780I4j.LJIILLIIL;
        this.LJIIZILJ = c464780I4j.LJIIZILJ;
    }
}
