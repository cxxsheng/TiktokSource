package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("flow_show_fake_im_cell_for_new_user")
/* renamed from: X.00df, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C166400df {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "flow_show_fake_im_cell_for_new_user", 31744, false)) {
            z = false;
        }
        LIZ = z;
    }
}
