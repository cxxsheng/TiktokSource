package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_widget_popup_window")
/* renamed from: X.00cr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C161400cr {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_widget_popup_window", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
