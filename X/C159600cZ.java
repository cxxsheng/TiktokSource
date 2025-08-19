package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("use_location_permission_dialog_guide_anim")
/* renamed from: X.00cZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C159600cZ {
    public static final boolean LIZ;

    static {
        new C159600cZ();
        LIZ = ABManager.getInstance().getBooleanValue(true, "use_location_permission_dialog_guide_anim", 31744, false);
    }
}
