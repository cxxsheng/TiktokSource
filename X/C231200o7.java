package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("recommend_frame_upload_auth_key_cache_timeout_s")
/* renamed from: X.00o7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C231200o7 {
    @JvmStatic
    public static final Integer LIZ() {
        int intValue = ABManager.getInstance().getIntValue(true, "recommend_frame_upload_auth_key_cache_timeout_s", 31744, 600);
        if (intValue > 0) {
            return Integer.valueOf(intValue);
        }
        return null;
    }
}
