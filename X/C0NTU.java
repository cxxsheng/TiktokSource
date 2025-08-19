package X;

/* renamed from: X.0NTU, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NTU {
    public int LIZ = -1;
    public int LIZIZ = -1;
    public int LIZJ = -1;
    public boolean LIZLLL = true;

    public final C1AJW LIZ() {
        if (this.LIZIZ < 0) {
            this.LIZIZ = this.LIZ;
        }
        if (this.LIZJ < 0) {
            this.LIZJ = this.LIZ * 3;
        }
        boolean z = this.LIZLLL;
        if (!z && this.LIZIZ == 0) {
            throw new IllegalArgumentException("Placeholders and prefetch are the only ways to trigger loading of more data in the PagedList, so either placeholders must be enabled, or prefetch distance must be > 0.");
        }
        return new C1AJW(this.LIZ, this.LIZIZ, this.LIZJ, z);
    }

    public final void LIZIZ(int i) {
        if (i >= 1) {
            this.LIZ = i;
            return;
        }
        throw new IllegalArgumentException("Page size must be a positive number");
    }
}
