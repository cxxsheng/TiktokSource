package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_anniex_all_in_one_settings")
/* renamed from: X.013R, reason: invalid class name */
/* loaded from: classes.dex */
public final class C013R {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "search_anniex_all_in_one_settings", 31744, false)) {
            z = false;
        }
        LIZ = z;
    }
}
