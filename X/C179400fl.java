package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("poi_search_bar_guess_word_refresh_from_trade_page_enable")
/* renamed from: X.00fl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C179400fl {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "poi_search_bar_guess_word_refresh_from_trade_page_enable", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
