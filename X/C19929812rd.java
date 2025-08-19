package X;

import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12rd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19929812rd {
    public static boolean LIZ(String event) {
        HashMap<String, List<String>> map;
        Intrinsics.checkNotNullParameter(event, "event");
        C19929712rc c19929712rc = C19929712rc.LJ;
        if (c19929712rc == null) {
            c19929712rc = C19929912re.LIZ;
        }
        c19929712rc.getClass();
        if (!c19929712rc.LIZ || (map = c19929712rc.LIZIZ) == null || !map.containsKey(event)) {
            return false;
        }
        return true;
    }
}
