package X;

import android.os.SystemClock;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k5B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1309900k5B {
    public static final ConcurrentHashMap<String, C1309940k5F> LIZ = new ConcurrentHashMap<>();
    public static final AtomicLong LIZIZ = new AtomicLong(0);

    public static void LIZ(int i, String id, String cancelMsg) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(cancelMsg, "cancelMsg");
        ConcurrentHashMap<String, C1309940k5F> concurrentHashMap = LIZ;
        C1309940k5F c1309940k5F = concurrentHashMap.get(id);
        if (c1309940k5F == null) {
            return;
        }
        c1309940k5F.LIZJ = Long.valueOf(SystemClock.elapsedRealtime());
        c1309940k5F.LIZLLL = 2;
        c1309940k5F.LJI = i;
        c1309940k5F.LJII = cancelMsg;
        concurrentHashMap.remove(c1309940k5F.LIZ);
        C1311290k7Q.LIZIZ(c1309940k5F);
    }
}
