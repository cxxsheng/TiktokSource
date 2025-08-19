package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_vision_qrcode_max_duration")
/* renamed from: X.00Zq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C142700Zq {
    public static final float LIZ;

    static {
        float f = 2.5f;
        float floatValue = ABManager.getInstance().getFloatValue(true, "search_vision_qrcode_max_duration", 31744, 2.5f);
        if (floatValue > 0.0f && floatValue <= 3.5d) {
            f = floatValue;
        }
        LIZ = f;
    }
}
