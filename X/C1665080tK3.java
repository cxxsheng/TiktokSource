package X;

import android.util.LruCache;

/* renamed from: X.0tK3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1665080tK3 {
    public static final LruCache<String, C1665090tK4> LIZ = new LruCache<>(20);

    public static C1665090tK4 LIZ(String str) {
        LruCache<String, C1665090tK4> lruCache = LIZ;
        C1665090tK4 c1665090tK4 = lruCache.get(str);
        if (c1665090tK4 == null) {
            C1665090tK4 c1665090tK42 = new C1665090tK4();
            lruCache.put(str, c1665090tK42);
            return c1665090tK42;
        }
        return c1665090tK4;
    }

    public static void LIZIZ(int i, Integer num, String str, boolean z) {
        int iIntValue;
        if (str != null && z) {
            LIZ(str).LIZIZ = System.currentTimeMillis();
            LIZ(str).LIZJ = i;
            C1665090tK4 c1665090tK4LIZ = LIZ(str);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = -1;
            }
            c1665090tK4LIZ.LIZLLL = iIntValue;
        }
    }
}
