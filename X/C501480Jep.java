package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.experiment.NoDidFeedServerOptAB;

@ABKey("preload_aweme_manager")
/* renamed from: X.0Jep, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C501480Jep {
    public static final boolean LIZ;

    static {
        boolean booleanValue = true;
        if (!NoDidFeedServerOptAB.LIZ() && !C1IIL.LJFF()) {
            booleanValue = ABManager.getInstance().getBooleanValue(true, "preload_aweme_manager", 31744, false);
        }
        LIZ = booleanValue;
    }
}
