package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("follow_relation_pre_load")
/* renamed from: X.012h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3108012h {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "follow_relation_pre_load", 31744, 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
