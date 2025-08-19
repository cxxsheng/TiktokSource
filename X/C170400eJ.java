package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("recommend_feed_duplicate_consumption_record_for_playlet")
/* renamed from: X.00eJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C170400eJ {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "recommend_feed_duplicate_consumption_record_for_playlet", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
