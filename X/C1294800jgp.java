package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("tfe_settings_key_md5_v2")
/* renamed from: X.0jgp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1294800jgp {
    public static final boolean LIZ;
    public static final int LIZIZ;

    static {
        boolean z;
        if (ABManager.getInstance().getIntValue(true, "tfe_settings_key_md5_v2", 31744, 0) > 0) {
            z = true;
        } else {
            z = false;
        }
        LIZ = z;
        LIZIZ = ABManager.getInstance().getIntValue(true, "tfe_settings_key_md5_v2", 31744, 0);
    }
}
