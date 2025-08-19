package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("AWEPhotosFirstLastVpSlideDegree")
/* renamed from: X.00oC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C231700oC {
    public static final float LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z = true;
        float floatValue = ABManager.getInstance().getFloatValue(true, "AWEPhotosFirstLastVpSlideDegree", 31744, -1.0f);
        LIZ = floatValue;
        if (floatValue <= 0.0f) {
            z = false;
        }
        LIZIZ = z;
    }
}
