package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("follow_skylight_dynamic_config_text")
/* renamed from: X.0188, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0188 {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "follow_skylight_dynamic_config_text", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
