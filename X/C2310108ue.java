package X;

import android.os.SystemClock;
import com.ss.android.ugc.aweme.anim.NativeAnimFrequencyOptTypeAB2;

/* renamed from: X.08ue, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2310108ue {
    public final int LIZ;
    public long LIZIZ;
    public final long LIZJ;

    public final boolean LIZ() {
        if (this.LIZ != 0 && this.LIZJ > 0) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (jUptimeMillis - this.LIZIZ <= this.LIZJ) {
                return true;
            }
            this.LIZIZ = jUptimeMillis;
            return false;
        }
        return false;
    }

    public C2310108ue() {
        long j = 17;
        this.LIZJ = 17L;
        int iIntValue = ((Number) NativeAnimFrequencyOptTypeAB2.LIZ.getValue()).intValue();
        this.LIZ = iIntValue;
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                if (iIntValue != 3) {
                    j = 0;
                } else {
                    j = 51;
                }
            } else {
                j = 34;
            }
        }
        this.LIZJ = j;
    }
}
