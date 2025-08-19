package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("challenge_hashtag_search_experiment")
/* renamed from: X.0dZz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1059920dZz {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "challenge_hashtag_search_experiment", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
