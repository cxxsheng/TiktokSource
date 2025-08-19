package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.NoCache;

@NoCache
@ABKey("familiar_non_video_card_switch")
/* renamed from: X.016c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3207016c {
    public static final boolean LIZ;

    static {
        boolean z = false;
        if (ABManager.getInstance().getIntValue(false, "familiar_non_video_card_switch", 31744, 0) == 0) {
            z = true;
        }
        LIZ = z;
    }
}
