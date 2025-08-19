package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("is_back_reflow_by_keva")
/* renamed from: X.010p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3064010p {
    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "is_back_reflow_by_keva", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
