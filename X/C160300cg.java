package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("enable_collection_notice")
/* renamed from: X.00cg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C160300cg {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "enable_collection_notice", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
