package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("searchable_item_touch_anim_opt")
/* renamed from: X.017z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3256017z {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "searchable_item_touch_anim_opt", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
