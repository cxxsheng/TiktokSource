package X;

import android.os.SystemClock;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.0OPr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C623200OPr {
    public static boolean LIZ = true;

    public static boolean LIZ(long j, long j2) {
        TransmitHandler transmitHandler = C0OP7.LIZ;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (j2 > j && jElapsedRealtime >= j && jElapsedRealtime <= j2) {
            return true;
        }
        return false;
    }
}
