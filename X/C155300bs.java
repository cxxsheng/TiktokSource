package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("live_vsscope_preload_exp")
/* renamed from: X.00bs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C155300bs {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "live_vsscope_preload_exp", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
