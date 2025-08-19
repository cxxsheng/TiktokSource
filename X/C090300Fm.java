package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("video_from_preference_new_text")
/* renamed from: X.00Fm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C090300Fm {
    public static final String LIZ;

    static {
        String str = "根据内容偏好推荐";
        String stringValue = ABManager.getInstance().getStringValue(true, "video_from_preference_new_text", 31744, "根据内容偏好推荐");
        if (stringValue != null) {
            str = stringValue;
        }
        LIZ = str;
    }
}
