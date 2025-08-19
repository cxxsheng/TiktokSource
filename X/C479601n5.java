package X;

import com.bytedance.ies.abmock.ABManager;

/* renamed from: X.01n5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C479601n5 {
    public static boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "enable_setting_disk_manager", 31744, 1) == 1) {
            return true;
        }
        return false;
    }
}
