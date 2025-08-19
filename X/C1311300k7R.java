package X;

import android.os.SystemClock;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k7R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1311300k7R {
    public static final ConcurrentHashMap<String, C1311310k7S> LIZ = new ConcurrentHashMap<>();
    public static final AtomicLong LIZIZ = new AtomicLong(0);

    public static C1311310k7S LIZJ() {
        String strValueOf = String.valueOf(LIZIZ.getAndIncrement());
        C1311310k7S c1311310k7S = new C1311310k7S(strValueOf);
        c1311310k7S.LIZIZ = Long.valueOf(SystemClock.elapsedRealtime());
        LIZ.put(strValueOf, c1311310k7S);
        return c1311310k7S;
    }

    public static void LIZIZ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        ConcurrentHashMap<String, C1311310k7S> concurrentHashMap = LIZ;
        C1311310k7S c1311310k7S = concurrentHashMap.get(id);
        if (c1311310k7S == null) {
            return;
        }
        c1311310k7S.LIZJ = Long.valueOf(SystemClock.elapsedRealtime());
        c1311310k7S.LJ = 0;
        C1311290k7Q.LIZJ(c1311310k7S);
        concurrentHashMap.remove(id);
    }

    public static void LIZ(Integer num, String id, String str) {
        Intrinsics.checkNotNullParameter(id, "id");
        ConcurrentHashMap<String, C1311310k7S> concurrentHashMap = LIZ;
        C1311310k7S c1311310k7S = concurrentHashMap.get(id);
        if (c1311310k7S == null) {
            return;
        }
        c1311310k7S.LIZJ = Long.valueOf(SystemClock.elapsedRealtime());
        c1311310k7S.LJ = 1;
        if (num != null) {
            num.intValue();
            c1311310k7S.LJII = num.intValue();
        }
        if (str != null) {
            c1311310k7S.LJIIIIZZ = str;
        }
        C1311290k7Q.LIZJ(c1311310k7S);
        concurrentHashMap.remove(id);
    }
}
