package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_pre_layout_opt")
/* renamed from: X.00jG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C201100jG {
    public static final float LIZ;

    static {
        float floatValue = ABManager.getInstance().getFloatValue(true, "search_pre_layout_opt", 31744, 0.0f);
        if (floatValue > 1.0f) {
            floatValue = 1.0f;
        }
        LIZ = floatValue;
    }
}
