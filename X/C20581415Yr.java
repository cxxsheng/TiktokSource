package X;

import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.15Yr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20581415Yr {
    public static long LIZ;

    public static boolean LIZ() {
        TransmitHandler transmitHandler = C0OP7.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Math.abs(jCurrentTimeMillis - LIZ) >= 2000) {
            LIZ = jCurrentTimeMillis;
            return true;
        }
        return false;
    }
}
