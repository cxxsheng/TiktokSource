package X;

/* renamed from: X.131W, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C131W {
    public long LIZ = -1;
    public long LIZIZ = -1;

    public final float LIZ() {
        long j = this.LIZ;
        if (j >= 0) {
            long j2 = this.LIZIZ;
            if (j2 >= 0 && j2 >= j && j2 - j <= 1000000000) {
                return (this.LIZIZ - j) * 1.0f;
            }
            return -1.0f;
        }
        return -1.0f;
    }
}
