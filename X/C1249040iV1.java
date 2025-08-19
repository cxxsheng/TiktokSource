package X;

import android.location.Location;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0iV1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1249040iV1 {
    public static int LIZ;
    public static int LIZIZ;
    public static boolean LIZJ;
    public static boolean LIZLLL;
    public static boolean LJ;
    public static Location LJIIIZ;
    public static String LJFF = "none";
    public static float LJI = 100.0f;
    public static boolean LJII = true;
    public static final ConcurrentHashMap<String, C1249050iV2> LJIIIIZZ = new ConcurrentHashMap<>();
    public static final CopyOnWriteArrayList<InterfaceC1249020iUz> LJIIJ = new CopyOnWriteArrayList<>();

    public static void LIZ() {
        boolean z = LJ;
        if (1 == LIZ) {
            if (z && LJII) {
                z = true;
            } else {
                z = false;
            }
        }
        if (LIZLLL != z) {
            LIZLLL = z;
            Iterator<InterfaceC1249020iUz> it = LJIIJ.iterator();
            while (it.hasNext()) {
                it.next().LIZ();
            }
        }
    }

    public static void LIZIZ(int i, String str, Location location, Location location2, long j, long j2) {
        ConcurrentHashMap<String, C1249050iV2> concurrentHashMap = LJIIIIZZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJFF);
        sb.append("_");
        sb.append(i);
        sb.append("_");
        sb.append(str);
        concurrentHashMap.put(StringBuilderCache.release(sb), new C1249050iV2(location, location2, j, j2));
    }
}
