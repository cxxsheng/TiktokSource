package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("flow_share_entrance")
/* renamed from: X.00dg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C166500dg {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "flow_share_entrance", 31744, 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
