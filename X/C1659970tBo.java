package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("AWEVPOffscreenPageLimitForGallery")
/* renamed from: X.0tBo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1659970tBo {
    public static final int LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "AWEVPOffscreenPageLimitForGallery", 31744, 1);
        LIZ = intValue;
        if (intValue <= 1) {
            z = false;
        }
        LIZIZ = z;
    }
}
