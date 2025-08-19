package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("ec_search_request_error_report")
/* renamed from: X.00kJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C207600kJ {
    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "ec_search_request_error_report", 31744, 1) == 1) {
            return true;
        }
        return false;
    }
}
