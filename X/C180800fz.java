package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("first_render_preload_record_config")
/* renamed from: X.00fz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C180800fz {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if ((ABManager.getInstance().getIntValue(true, "first_render_preload_record_config", 31744, 0) & 1) == 0) {
            z = false;
        }
        LIZ = z;
    }
}
