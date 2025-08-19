package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("layout_type")
/* renamed from: X.0ZDU, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZDU {
    public static final int LIZ = ABManager.getInstance().getIntValue(true, "layout_type", 31744, 1);

    @JvmStatic
    public static final boolean LIZ() {
        if (LIZ == 2) {
            return true;
        }
        return false;
    }
}
