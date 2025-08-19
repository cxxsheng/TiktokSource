package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("show_search_feed_tag")
/* renamed from: X.00nc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C228100nc {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "show_search_feed_tag", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
