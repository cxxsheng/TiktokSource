package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@ABKey("ecom_search_store_play_unmute")
/* renamed from: X.00pT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C239600pT {
    @JvmStatic
    public static final boolean LIZ() {
        try {
            if (ABManager.getInstance().getIntValue(true, "ecom_search_store_play_unmute", 31744, 0) != 0) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.abs1.sea397", "ismut", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }
}
