package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("nearby_feed_cache_config")
/* renamed from: X.0UUk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C777310UUk {
    public static final boolean LIZ;
    public static final long LIZIZ;
    public static final boolean LIZJ;
    public static final long LIZLLL;

    static {
        boolean z;
        long jLongValue;
        Long lLIZIZ;
        Integer numLIZ;
        Long lLIZLLL;
        Integer numLIZJ;
        C777300UUj c777300UUj = (C777300UUj) ABManager.getInstance().getValueSafely(true, "nearby_feed_cache_config", 31744, C777300UUj.class, new C777300UUj(0, 0L, 0, 0L));
        boolean z2 = true;
        if (c777300UUj != null && (numLIZJ = c777300UUj.LIZJ()) != null && numLIZJ.intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        LIZ = z;
        long jLongValue2 = 0;
        if (c777300UUj != null && (lLIZLLL = c777300UUj.LIZLLL()) != null) {
            jLongValue = lLIZLLL.longValue();
        } else {
            jLongValue = 0;
        }
        LIZIZ = jLongValue;
        if (c777300UUj == null || (numLIZ = c777300UUj.LIZ()) == null || numLIZ.intValue() != 1) {
            z2 = false;
        }
        LIZJ = z2;
        if (c777300UUj != null && (lLIZIZ = c777300UUj.LIZIZ()) != null) {
            jLongValue2 = lLIZIZ.longValue();
        }
        LIZLLL = jLongValue2;
    }
}
