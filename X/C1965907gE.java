package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("video_abstract_back_style")
/* renamed from: X.07gE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1965907gE {
    public static final boolean LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z;
        boolean z2 = true;
        int intValue = ABManager.getInstance().getIntValue(true, "video_abstract_back_style", 31744, 0);
        if (intValue != 1 && intValue != 3) {
            z = false;
        } else {
            z = true;
        }
        LIZ = z;
        if (intValue != 2 && intValue != 3) {
            z2 = false;
        }
        LIZIZ = z2;
    }
}
