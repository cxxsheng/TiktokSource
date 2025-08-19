package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("slide_hide_anim_delay_ab")
/* renamed from: X.0tBP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1659720tBP {
    public static final int LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "slide_hide_anim_delay_ab", 31744, 0);
        LIZ = intValue;
        if (intValue == 0) {
            z = false;
        }
        LIZIZ = z;
    }
}
