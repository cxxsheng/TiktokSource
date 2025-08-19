package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.familiar.friends_story.exp.StoryExpManager;

@ABKey("normal_exit_familiar_request_dot_exp")
/* renamed from: X.1D4t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2254201D4t {
    public static boolean LIZ() {
        if (ABManager.getInstance().getBooleanValue(true, "normal_exit_familiar_request_dot_exp", 31744, false) && !StoryExpManager.LIZ()) {
            return true;
        }
        return false;
    }
}
