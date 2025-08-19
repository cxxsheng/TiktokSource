package X;

import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0vDG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1737750vDG {
    public static long LIZ;
    public static long LIZIZ;
    public static long LIZJ;
    public static long LIZLLL;
    public static boolean LJI;
    public static long LJII;
    public static boolean LJIIIIZZ;
    public static boolean LJ = true;
    public static boolean LJFF = true;
    public static final Map<String, String> LJIIIZ = new LinkedHashMap();
    public static final Map<String, String> LJIIJ = new LinkedHashMap();

    public static void LIZ() {
        if (LJFF && LIZ > 0) {
            LIZIZ = SystemClock.elapsedRealtime();
            LJIIIZ.put(LIZJ("create"), String.valueOf(LIZIZ - LIZ));
        }
    }

    public static void LIZIZ() {
        if (LJFF && LIZIZ > 0) {
            LIZJ = SystemClock.elapsedRealtime();
            LJIIIZ.put(LIZJ("start"), String.valueOf(LIZJ - LIZIZ));
        }
    }

    public static String LIZJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("activity_");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }
}
