package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("comment_media_feed_support_interaction")
/* renamed from: X.0d1Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1038580d1Z {
    public static final int LIZ = ABManager.getInstance().getIntValue(true, "comment_media_feed_support_interaction", 31744, 0);

    @JvmStatic
    public static final boolean LIZ() {
        if (LIZ > 0) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZIZ() {
        if (LIZ == 2) {
            return true;
        }
        return false;
    }
}
