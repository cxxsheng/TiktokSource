package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("im_delete_greet_message_to_main")
/* renamed from: X.00f2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C174900f2 {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "im_delete_greet_message_to_main", 31744, 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
