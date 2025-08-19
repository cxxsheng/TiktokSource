package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("clear_dirty_keva_file")
/* renamed from: X.0it2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1263930it2 {
    public static final boolean LIZ;
    public static final int LIZIZ;

    static {
        boolean zLIZ;
        C1263940it3 c1263940it3 = (C1263940it3) ABManager.getInstance().getValueSafely(true, "clear_dirty_keva_file", 31744, C1263940it3.class, null);
        int iLIZIZ = 1;
        if (c1263940it3 != null) {
            zLIZ = c1263940it3.LIZ();
        } else {
            zLIZ = true;
        }
        LIZ = zLIZ;
        C1263940it3 c1263940it32 = (C1263940it3) ABManager.getInstance().getValueSafely(true, "clear_dirty_keva_file", 31744, C1263940it3.class, null);
        if (c1263940it32 != null) {
            iLIZIZ = c1263940it32.LIZIZ();
        }
        LIZIZ = iLIZIZ;
    }
}
