package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("ec_search_auto_play_dragging_disable")
/* renamed from: X.00mf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C222200mf {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "ec_search_auto_play_dragging_disable", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
