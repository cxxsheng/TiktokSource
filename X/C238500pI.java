package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@ABKey("image_edit_support_sync_to_toutiao")
/* renamed from: X.00pI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C238500pI {
    @JvmStatic
    public static final boolean LIZ() {
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro.ima63", "gva", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (!ABManager.getInstance().getBooleanValue(true, "image_edit_support_sync_to_toutiao", 31744, false)) {
            return false;
        }
        return true;
    }
}
