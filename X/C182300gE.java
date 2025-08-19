package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("ecom_search_runnable_opt_slim")
/* renamed from: X.00gE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C182300gE {
    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "ecom_search_runnable_opt_slim", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
