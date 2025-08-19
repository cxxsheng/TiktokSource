package X;

import android.os.SystemClock;
import java.util.HashMap;

/* renamed from: X.0vkh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1758480vkh {
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public long LIZ = -1;
    public float LIZIZ = 1.0f;
    public final HashMap<Float, Long> LJFF = new HashMap<>();

    public final void LIZIZ() {
        if (this.LIZJ && this.LJ && !this.LIZLLL && this.LIZ == -1) {
            this.LIZ = SystemClock.elapsedRealtime();
        }
    }

    public final void LIZ() {
        if (this.LIZ != -1) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.LIZ;
            HashMap<Float, Long> map = this.LJFF;
            Float fValueOf = Float.valueOf(this.LIZIZ);
            Long l = this.LJFF.get(Float.valueOf(this.LIZIZ));
            if (l == null) {
                l = 0L;
            }
            map.put(fValueOf, Long.valueOf(l.longValue() + jElapsedRealtime));
            this.LIZ = -1L;
        }
    }
}
