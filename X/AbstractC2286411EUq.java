package X;

/* renamed from: X.1EUq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public abstract class AbstractC2286411EUq {
    public boolean LIZ;
    public boolean LIZIZ = true;
    public Boolean LIZJ;

    public abstract void LIZ();

    public final void LIZIZ(boolean z) {
        Boolean bool;
        if (this.LIZIZ == z) {
            return;
        }
        this.LIZIZ = z;
        if (z && (bool = this.LIZJ) != null) {
            boolean zBooleanValue = bool.booleanValue();
            if (this.LIZ != zBooleanValue) {
                if (!this.LIZIZ) {
                    this.LIZJ = Boolean.valueOf(zBooleanValue);
                } else {
                    this.LIZ = zBooleanValue;
                    LIZ();
                }
            }
            this.LIZJ = null;
        }
    }
}
