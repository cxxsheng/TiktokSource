package X;

/* renamed from: X.0iaW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1252450iaW extends AbstractC1252440iaV {
    public double LIZJ;
    public double LIZLLL;
    public double LJ;
    public long LJFF;

    public AbstractC1252450iaW(C1252400iaR c1252400iaR) {
        super(c1252400iaR);
    }

    public final void LIZIZ(long j) {
        if (j > this.LJFF) {
            this.LIZJ = Math.min(this.LIZLLL, this.LIZJ + ((j - r2) / this.LJ));
            this.LJFF = j;
        }
    }
}
