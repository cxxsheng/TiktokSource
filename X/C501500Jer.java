package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.experiment.NoDidFeedServerOptAB;

@ABKey("lock_opt_user")
/* renamed from: X.0Jer, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C501500Jer {
    public static final boolean LIZ;

    static {
        new C501500Jer();
        boolean booleanValue = true;
        if (!NoDidFeedServerOptAB.LIZ() && !C1IIL.LJFF()) {
            booleanValue = ABManager.getInstance().getBooleanValue(true, "lock_opt_user", 31744, false);
        }
        LIZ = booleanValue;
    }
}
