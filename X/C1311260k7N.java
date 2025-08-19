package X;

import android.os.SystemClock;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k7N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1311260k7N {
    public static final ConcurrentHashMap<String, C1311270k7O> LIZ = new ConcurrentHashMap<>();
    public static final AtomicLong LIZIZ = new AtomicLong(0);

    public static C1311270k7O LJFF() {
        String strValueOf = String.valueOf(LIZIZ.getAndIncrement());
        C1311270k7O c1311270k7O = new C1311270k7O(strValueOf);
        c1311270k7O.LIZLLL = Long.valueOf(SystemClock.elapsedRealtime());
        LIZ.put(strValueOf, c1311270k7O);
        return c1311270k7O;
    }

    public static void LIZJ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        ConcurrentHashMap<String, C1311270k7O> concurrentHashMap = LIZ;
        C1311270k7O c1311270k7O = concurrentHashMap.get(id);
        if (c1311270k7O == null) {
            return;
        }
        c1311270k7O.LJ = Long.valueOf(SystemClock.elapsedRealtime());
        c1311270k7O.LJFF = 0;
        C1311290k7Q.LIZ(c1311270k7O);
        concurrentHashMap.remove(id);
    }

    public static void LIZLLL(String sessionID, String name) {
        C1311280k7P c1311280k7P;
        Intrinsics.checkNotNullParameter(sessionID, "sessionID");
        Intrinsics.checkNotNullParameter(name, "name");
        C1311270k7O c1311270k7O = LIZ.get(sessionID);
        if (c1311270k7O == null || (c1311280k7P = c1311270k7O.LJIIJ.get(name)) == null) {
            return;
        }
        c1311280k7P.LIZIZ = SystemClock.elapsedRealtime();
    }

    public static void LJ(String sessionID, String name) {
        Intrinsics.checkNotNullParameter(sessionID, "sessionID");
        Intrinsics.checkNotNullParameter(name, "name");
        C1311270k7O c1311270k7O = LIZ.get(sessionID);
        if (c1311270k7O == null || c1311270k7O.LJIIJ.containsKey(name)) {
            return;
        }
        C1311280k7P c1311280k7P = new C1311280k7P(name);
        c1311280k7P.LIZ = SystemClock.elapsedRealtime();
        c1311270k7O.LJIIJ.put(name, c1311280k7P);
    }

    public static void LIZ(Integer num, String id, String str) {
        Intrinsics.checkNotNullParameter(id, "id");
        ConcurrentHashMap<String, C1311270k7O> concurrentHashMap = LIZ;
        C1311270k7O c1311270k7O = concurrentHashMap.get(id);
        if (c1311270k7O == null) {
            return;
        }
        c1311270k7O.LJ = Long.valueOf(SystemClock.elapsedRealtime());
        c1311270k7O.LJFF = 1;
        if (num != null) {
            num.intValue();
            c1311270k7O.LJI = num.intValue();
        }
        if (str != null) {
            c1311270k7O.LJII = str;
        }
        C1311290k7Q.LIZ(c1311270k7O);
        concurrentHashMap.remove(id);
    }

    public static void LIZIZ(Integer num, String id, String str) {
        Intrinsics.checkNotNullParameter(id, "id");
        ConcurrentHashMap<String, C1311270k7O> concurrentHashMap = LIZ;
        C1311270k7O c1311270k7O = concurrentHashMap.get(id);
        if (c1311270k7O == null) {
            return;
        }
        c1311270k7O.LJ = Long.valueOf(SystemClock.elapsedRealtime());
        c1311270k7O.LJFF = 2;
        if (num != null) {
            num.intValue();
            c1311270k7O.LJIIIIZZ = num.intValue();
        }
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c1311270k7O.LJIIIZ = str;
        C1311290k7Q.LIZ(c1311270k7O);
        concurrentHashMap.remove(id);
    }
}
