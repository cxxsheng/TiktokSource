package X;

/* renamed from: X.138z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C200050138z {
    public long LIZ = -1;
    public long LIZIZ = -1;

    public final void LIZ() {
        this.LIZIZ = -1L;
        this.LIZ = -1L;
    }

    public final float LIZIZ() {
        long j = this.LIZ;
        if (j >= 0) {
            long j2 = this.LIZIZ;
            if (j2 >= 0 && j2 >= j && j2 - j <= 1000000000) {
                return (j2 - j) * 1.0f;
            }
            return -1.0f;
        }
        return -1.0f;
    }
}
