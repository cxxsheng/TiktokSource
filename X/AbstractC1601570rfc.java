package X;

/* renamed from: X.0rfc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1601570rfc {
    public boolean LIZ;
    public float LIZIZ;
    public final long LIZJ;

    public void LIZJ() {
    }

    public void LJ() {
        this.LIZ = true;
    }

    public boolean LIZIZ() {
        return this.LIZ;
    }

    public void LIZLLL(float f) {
        LIZIZ();
    }

    public AbstractC1601570rfc(long j) {
        this.LIZJ = j;
    }

    public void LIZ(float f) {
        if (this.LIZJ != 0 && !LIZIZ()) {
            float fMin = this.LIZIZ + Math.min(f, this.LIZJ - this.LIZIZ);
            this.LIZIZ = fMin;
            LIZLLL(fMin / this.LIZJ);
            if (this.LIZIZ >= this.LIZJ) {
                LJ();
                LIZJ();
            }
        }
    }
}
