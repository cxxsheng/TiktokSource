package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("AWEPhotosVpSlideDegree")
/* renamed from: X.0t6p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1656880t6p {
    public static final float LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z = true;
        float floatValue = ABManager.getInstance().getFloatValue(true, "AWEPhotosVpSlideDegree", 31744, -1.0f);
        LIZ = floatValue;
        if (floatValue <= 0.0f) {
            z = false;
        }
        LIZIZ = z;
    }
}
