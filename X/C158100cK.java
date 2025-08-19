package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_refactor_gold_all_guide")
/* renamed from: X.00cK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C158100cK {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_refactor_gold_all_guide", 31744, 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
