package X;

import com.bytedance.ies.abmock.ABManager;

/* renamed from: X.0ND7, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0ND7 {
    public static final C0ND7 LIZ = new C0ND7();

    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "ecom_mall_homepage_opt_show_event", 31744, 0) > 0) {
            return true;
        }
        return false;
    }
}
