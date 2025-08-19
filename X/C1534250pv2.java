package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("cube_data_direct_pass_enable")
/* renamed from: X.0pv2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1534250pv2 {
    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "cube_data_direct_pass_enable", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
