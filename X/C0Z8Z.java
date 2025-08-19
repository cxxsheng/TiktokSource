package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("record_guide_search")
/* renamed from: X.0Z8Z, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z8Z {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "record_guide_search", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }

    @JvmStatic
    public static final boolean LIZ() {
        boolean z = C0Z27.LIZ;
        if (C0Z27.LIZ) {
            return LIZ;
        }
        if (ABManager.getInstance().getIntValue(true, "record_guide_search", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
