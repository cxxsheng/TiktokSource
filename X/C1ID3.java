package X;

/* renamed from: X.1ID3, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1ID3 {
    public boolean LIZ;
    public C1ID4 LIZIZ;

    public final boolean LIZJ() {
        if (this.LIZ && this.LIZIZ != null) {
            return true;
        }
        return false;
    }

    public final void LIZIZ(String str) {
        if (LIZJ()) {
            this.LIZIZ.e(str);
        }
    }

    public final void LIZ(String str, String str2) {
        if (LIZJ()) {
            this.LIZIZ.d(str, str2);
        }
    }
}
