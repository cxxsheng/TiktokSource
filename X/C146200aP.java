package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("ug_vivo_widget_add_pop_optimize_exp")
/* renamed from: X.00aP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C146200aP {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "ug_vivo_widget_add_pop_optimize_exp", 31744, 0) == 0) {
            z = false;
        }
        LIZ = z;
    }
}
