package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("live_origin_nick_name_setting")
/* renamed from: X.00ed, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C172400ed {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "live_origin_nick_name_setting", 31744, true)) {
            z = false;
        }
        LIZ = z;
    }
}
