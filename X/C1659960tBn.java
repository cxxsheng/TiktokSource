package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("AWESlidesPhotosVPOffscreenPageLimit")
/* renamed from: X.0tBn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1659960tBn {
    public static final int LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "AWESlidesPhotosVPOffscreenPageLimit", 31744, 1);
        LIZ = intValue;
        if (intValue <= 1) {
            z = false;
        }
        LIZIZ = z;
    }
}
