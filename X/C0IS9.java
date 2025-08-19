package X;

import android.util.LruCache;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0IS9, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IS9 {
    public static volatile boolean LIZ;
    public static volatile Keva LIZIZ;
    public static volatile int LIZJ;
    public static final LruCache<Integer, String> LIZLLL = new LruCache<>(100);

    public static String LIZ(int i) {
        Keva keva;
        if (!LIZ) {
            return null;
        }
        int i2 = LIZJ;
        if (i2 == 1) {
            return LIZLLL.get(Integer.valueOf(i));
        }
        if (i2 != 0 || ((-16777216) & i) != 2130706432 || (keva = LIZIZ) == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("res_string_");
        sb.append(i);
        return keva.getString(StringBuilderCache.release(sb), null);
    }

    public static void LIZIZ(int i, String str) {
        Keva keva;
        if (!LIZ) {
            return;
        }
        int i2 = LIZJ;
        if (i2 == 0) {
            if (((-16777216) & i) == 2130706432 && (keva = LIZIZ) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("res_string_");
                sb.append(i);
                keva.storeString(StringBuilderCache.release(sb), str);
                return;
            }
            return;
        }
        if (i2 == 1 && str.length() <= 200) {
            LIZLLL.put(Integer.valueOf(i), str);
        }
    }
}
