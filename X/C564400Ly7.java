package X;

import android.view.View;
import java.util.WeakHashMap;

/* renamed from: X.0Ly7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C564400Ly7 {
    public static final WeakHashMap<View, Long> LIZ = new WeakHashMap<>();

    public static boolean LIZ(View view) {
        if (view != null) {
            WeakHashMap<View, Long> weakHashMap = LIZ;
            Long l = weakHashMap.get(view);
            long jNanoTime = System.nanoTime() / 1000000;
            if (l == null) {
                weakHashMap.put(view, Long.valueOf(jNanoTime));
            } else {
                if (jNanoTime - l.longValue() <= 1200) {
                    return true;
                }
                weakHashMap.put(view, Long.valueOf(jNanoTime));
                return false;
            }
        }
        return false;
    }
}
