package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("follow_update_reminder_experiment")
/* renamed from: X.0eNY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1090650eNY {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "follow_update_reminder_experiment", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
