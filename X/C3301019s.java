package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.NoCache;

@NoCache
@ABKey("not_mate_can_see_story_publish")
/* renamed from: X.019s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3301019s {
    public static boolean LIZ() {
        if (!ABManager.getInstance().getBooleanValue(false, "not_mate_can_see_story_publish", 31744, false)) {
            return false;
        }
        return true;
    }
}
