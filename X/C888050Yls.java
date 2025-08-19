package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.internal.Intrinsics;

@ABKey("search_feed_divider_color")
/* renamed from: X.0Yls, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C888050Yls {
    public static final String LIZ;

    static {
        String stringValue;
        if (C860140Xhx.LIZ()) {
            stringValue = "#FF0E0F1A";
        } else {
            stringValue = ABManager.getInstance().getStringValue(true, "search_feed_divider_color", 31744, "#800E0F1A");
            Intrinsics.checkNotNull(stringValue);
        }
        LIZ = stringValue;
    }
}
