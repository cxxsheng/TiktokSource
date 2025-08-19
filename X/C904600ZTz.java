package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("widget_life_check_info")
/* renamed from: X.0ZTz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C904600ZTz {
    public static final C904590ZTy LIZ;

    static {
        C904590ZTy c904590ZTy = new C904590ZTy(1000L);
        C904590ZTy c904590ZTy2 = (C904590ZTy) ABManager.getInstance().getValueSafely(true, "widget_life_check_info", 31744, C904590ZTy.class, c904590ZTy);
        if (c904590ZTy2 != null) {
            c904590ZTy = c904590ZTy2;
        }
        LIZ = c904590ZTy;
    }
}
