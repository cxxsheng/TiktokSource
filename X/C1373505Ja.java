package X;

import android.view.View;
import java.util.WeakHashMap;
import kotlin.jvm.JvmStatic;

/* renamed from: X.05Ja, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1373505Ja {
    public static final WeakHashMap<View, Long> LIZ = new WeakHashMap<>();
    public static long LIZIZ;

    @JvmStatic
    public static final boolean LIZ(long j) {
        long jNanoTime = System.nanoTime() / 1000000;
        long j2 = LIZIZ;
        if (j2 == 0) {
            LIZIZ = jNanoTime;
            return false;
        }
        if (jNanoTime - j2 <= j) {
            return true;
        }
        LIZIZ = jNanoTime;
        return false;
    }

    @JvmStatic
    public static final boolean LIZIZ(View view, long j) {
        if (view == null) {
            return false;
        }
        WeakHashMap<View, Long> weakHashMap = LIZ;
        Long l = weakHashMap.get(view);
        long jNanoTime = System.nanoTime() / 1000000;
        if (l == null) {
            weakHashMap.put(view, Long.valueOf(jNanoTime));
            return false;
        }
        if (jNanoTime - l.longValue() <= j) {
            return true;
        }
        weakHashMap.put(view, Long.valueOf(jNanoTime));
        return false;
    }
}
