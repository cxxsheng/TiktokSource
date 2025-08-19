package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("ecom_search_sug_separate_line")
/* renamed from: X.00kN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C208000kN {
    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "ecom_search_sug_separate_line", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
