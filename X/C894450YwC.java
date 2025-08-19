package X;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YwC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C894450YwC {
    public static final HashMap<String, Long> LIZ = new HashMap<>();
    public static final HashMap<String, Long> LIZIZ = new HashMap<>();

    public static long LIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Long l = LIZIZ.get(scene);
        if (l != null) {
            return l.longValue();
        }
        return System.currentTimeMillis();
    }

    public static long LIZIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Long l = LIZ.get(scene);
        if (l != null) {
            return l.longValue();
        }
        return System.currentTimeMillis();
    }

    public static void LIZJ(long j, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        LIZIZ.put(scene, Long.valueOf(j));
    }
}
