package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_refactor_gold_anim")
/* renamed from: X.00cL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C158200cL {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_refactor_gold_anim", 31744, 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
