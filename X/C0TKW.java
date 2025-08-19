package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.jvm.JvmStatic;

@ABKey("publish_limit_hashtag_count")
/* renamed from: X.0TKW, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TKW {
    public static boolean LIZIZ() {
        if (C0TYL.LIZ >= LIZ()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final int LIZ() {
        return ABManager.getInstance().getIntValue(true, "publish_limit_hashtag_count", 31744, UserPublishActiveness.INVALID_VALUE);
    }
}
