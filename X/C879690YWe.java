package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("ec_search_vh_param_opt")
/* renamed from: X.0YWe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C879690YWe {
    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "ec_search_vh_param_opt", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
