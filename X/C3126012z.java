package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("enable_opti_text_bg_preload")
/* renamed from: X.012z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3126012z {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "enable_opti_text_bg_preload", 31744, false)) {
            z = false;
        }
        LIZ = z;
    }
}
