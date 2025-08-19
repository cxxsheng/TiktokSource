package X;

import android.view.View;
import java.util.WeakHashMap;
import kotlin.jvm.JvmStatic;

/* renamed from: X.055n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C13384055n {
    public static final WeakHashMap<View, Long> LIZ = new WeakHashMap<>();

    @JvmStatic
    public static final boolean LIZ(View view) {
        return LIZIZ(view, 1200L);
    }

    @JvmStatic
    public static final boolean LIZIZ(View view, long j) {
        if (view != null) {
            WeakHashMap<View, Long> weakHashMap = LIZ;
            Long l = weakHashMap.get(view);
            long jNanoTime = System.nanoTime() / 1000000;
            if (l == null) {
                weakHashMap.put(view, Long.valueOf(jNanoTime));
            } else {
                if (jNanoTime - l.longValue() <= j) {
                    return true;
                }
                weakHashMap.put(view, Long.valueOf(jNanoTime));
                return false;
            }
        }
        return false;
    }
}
