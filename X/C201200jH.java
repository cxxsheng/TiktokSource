package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_scroll_delay_recycle")
/* renamed from: X.00jH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C201200jH {
    public static final float LIZ;

    static {
        float floatValue = ABManager.getInstance().getFloatValue(true, "search_scroll_delay_recycle", 31744, 0.0f);
        if (floatValue > 1.0f) {
            floatValue = 1.0f;
        }
        LIZ = floatValue;
    }
}
