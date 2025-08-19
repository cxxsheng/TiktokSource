package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("danmaku_use_functor_view")
/* renamed from: X.01AD, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01AD {
    public static final int LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "danmaku_use_functor_view", 31744, 0);
        LIZ = intValue;
        if (intValue == 0) {
            z = false;
        }
        LIZIZ = z;
    }
}
