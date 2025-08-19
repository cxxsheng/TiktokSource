package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("ec_search_mem_opt")
/* renamed from: X.00gD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C182200gD {
    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "ec_search_mem_opt", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
