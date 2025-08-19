package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("poi_search_bar_middle_page_suggest_word_opt")
/* renamed from: X.00fj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C179200fj {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "poi_search_bar_middle_page_suggest_word_opt", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
