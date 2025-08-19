package X;

import android.os.SystemClock;
import java.util.HashMap;

/* renamed from: X.0i7Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1234500i7Z {
    public final HashMap<String, Long> LIZ = new HashMap<>();

    public final void LIZIZ(String str) {
        this.LIZ.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
    }

    public final long LIZ(String str) {
        Long l = this.LIZ.get(str);
        if (l != null) {
            return l.longValue();
        }
        return -1L;
    }
}
