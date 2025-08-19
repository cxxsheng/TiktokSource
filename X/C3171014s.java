package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("share_to_story_support_cloud_compiler")
/* renamed from: X.014s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3171014s {
    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "share_to_story_support_cloud_compiler", 31744, 0) != 0) {
            return true;
        }
        return false;
    }
}
