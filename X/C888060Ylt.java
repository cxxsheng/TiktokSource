package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.internal.Intrinsics;

@ABKey("search_feed_divider_color_light")
/* renamed from: X.0Ylt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C888060Ylt {
    public static final String LIZ;

    static {
        String stringValue;
        if (C860140Xhx.LIZ()) {
            stringValue = "#FFF8F8F8";
        } else {
            stringValue = ABManager.getInstance().getStringValue(true, "search_feed_divider_color_light", 31744, "#08161823");
            Intrinsics.checkNotNull(stringValue);
        }
        LIZ = stringValue;
    }
}
