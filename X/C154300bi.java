package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("main_tab_block_gc")
/* renamed from: X.00bi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C154300bi {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "main_tab_block_gc", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
