package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.internal.Intrinsics;

@ABKey("search_feed_divider_color_specific")
/* renamed from: X.00pd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C240600pd {
    public static final String LIZ;

    static {
        String stringValue = ABManager.getInstance().getStringValue(true, "search_feed_divider_color_specific", 31744, "#260E0F1A");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        LIZ = stringValue;
    }
}
