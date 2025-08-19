package X;

import android.os.SystemClock;

/* renamed from: X.0Irq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C484070Irq {
    public long LIZ;
    public long LIZIZ;
    public boolean LIZJ;

    public final long LIZ() {
        if (this.LIZIZ == 0) {
            return 0L;
        }
        if (this.LIZJ) {
            return this.LIZ + (SystemClock.elapsedRealtime() - this.LIZIZ);
        }
        return this.LIZ;
    }
}
