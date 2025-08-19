package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("quick_story_publish_debug_mob")
/* renamed from: X.015Y, reason: invalid class name */
/* loaded from: classes.dex */
public final class C015Y {
    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "quick_story_publish_debug_mob", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
