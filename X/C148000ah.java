package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("fetch_hot_billboard_native_mob")
/* renamed from: X.00ah, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C148000ah {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "fetch_hot_billboard_native_mob", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
