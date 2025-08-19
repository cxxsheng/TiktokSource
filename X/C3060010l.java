package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("bdx_web_shopping_start_pre_create")
/* renamed from: X.010l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3060010l {
    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "bdx_web_shopping_start_pre_create", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
