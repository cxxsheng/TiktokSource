package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("offline_mode_download_opt")
/* renamed from: X.00eB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C169600eB {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "offline_mode_download_opt", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
