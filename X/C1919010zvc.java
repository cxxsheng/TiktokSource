package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("AWEPhotosVpSlideDegreeForFlowPage")
/* renamed from: X.0zvc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919010zvc {
    public static final float LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z = true;
        float floatValue = ABManager.getInstance().getFloatValue(true, "AWEPhotosVpSlideDegreeForFlowPage", 31744, -1.0f);
        LIZ = floatValue;
        if (floatValue <= 0.0f) {
            z = false;
        }
        LIZIZ = z;
    }
}
