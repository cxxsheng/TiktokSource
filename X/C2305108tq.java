package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.feed.model.Aweme;

@ABKey("payment_video_play_control_style")
/* renamed from: X.08tq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2305108tq {
    public static final int LIZ = ABManager.getInstance().getIntValue(true, "payment_video_play_control_style", 31744, 0);

    public static boolean LIZ(Aweme aweme) {
        C1697760uAl c1697760uAl = C1697760uAl.LIZIZ;
        if (!c1697760uAl.LJIIL(aweme) || !c1697760uAl.LJI(aweme) || LIZ != 1) {
            return false;
        }
        return true;
    }
}
