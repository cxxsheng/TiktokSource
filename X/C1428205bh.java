package X;

import android.view.View;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05bh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1428205bh {
    public static final WeakHashMap<View, Long> LIZ = new WeakHashMap<>();

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LIZJ(List viewList) {
        Intrinsics.checkNotNullParameter(viewList, "viewList");
        long jNanoTime = System.nanoTime() / 1000000;
        boolean z = false;
        for (Object obj : viewList) {
            if (obj != null) {
                WeakHashMap<View, Long> weakHashMap = LIZ;
                Long l = (Long) weakHashMap.get(obj);
                weakHashMap.put(obj, Long.valueOf(jNanoTime));
                if (l != null && jNanoTime - l.longValue() <= 1200) {
                    z = true;
                }
            }
        }
        return z;
    }

    public static boolean LIZ(View view, long j) {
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
