package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.experiment.NoDidFeedServerOptAB;

@ABKey("im_lock_opt_ab")
/* renamed from: X.0Jeq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C501490Jeq {
    public static final int LIZ;

    static {
        int intValue;
        if (!NoDidFeedServerOptAB.LIZ() && !C1IIL.LJFF()) {
            intValue = ABManager.getInstance().getIntValue(true, "im_lock_opt_ab", 31744, 0);
        } else {
            intValue = 3;
        }
        LIZ = intValue;
    }
}
