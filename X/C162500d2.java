package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("profile_task_card_show_hash_tag_icon")
/* renamed from: X.00d2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C162500d2 {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "profile_task_card_show_hash_tag_icon", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
