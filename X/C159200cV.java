package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("snapboost_task_condition")
/* renamed from: X.00cV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C159200cV {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "snapboost_task_condition", 31744, 0) != 0) {
            z = false;
        }
        LIZ = z;
    }
}
