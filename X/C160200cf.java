package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("medium_chan_feed_view_mix_whole")
/* renamed from: X.00cf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C160200cf {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "medium_chan_feed_view_mix_whole", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
