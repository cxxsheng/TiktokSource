package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("migrate_life_mall_to_new_page")
/* renamed from: X.013I, reason: invalid class name */
/* loaded from: classes.dex */
public final class C013I {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "migrate_life_mall_to_new_page", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
