package X;

/* renamed from: X.1CN6, reason: invalid class name */
/* loaded from: classes43.dex */
public abstract class C1CN6 implements C1CA7 {
    public final C1CNE LIZ;

    public abstract boolean LIZ();

    public C1CN6(C1CNE c1cne) {
        this.LIZ = c1cne;
    }

    public final boolean LIZIZ(int i, CharSequence charSequence) {
        if (charSequence != null && i >= 0 && charSequence.length() - i >= 0) {
            C1CNE c1cne = this.LIZ;
            if (c1cne == null) {
                return LIZ();
            }
            int iLIZ = c1cne.LIZ(i, charSequence);
            if (iLIZ == 0) {
                return true;
            }
            if (iLIZ != 1) {
                return LIZ();
            }
            return false;
        }
        throw new IllegalArgumentException();
    }
}
