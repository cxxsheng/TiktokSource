package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("seek_bar_init_opt")
/* renamed from: X.00ly, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C217900ly {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "seek_bar_init_opt", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
