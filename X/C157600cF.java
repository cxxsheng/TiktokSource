package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("msg_reach_fix_memory_leak")
/* renamed from: X.00cF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C157600cF {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "msg_reach_fix_memory_leak", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
