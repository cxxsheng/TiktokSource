package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("familiar_preload_exit_time_enable")
/* renamed from: X.00f7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C175400f7 {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "familiar_preload_exit_time_enable", 31744, true)) {
            z = false;
        }
        LIZ = z;
    }
}
