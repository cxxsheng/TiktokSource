package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@ABKey("locallife_shelf_paging_experiment")
/* renamed from: X.019h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3290019h {
    @JvmStatic
    public static final boolean LIZ() {
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.ex.LiveLocalLifeShelfPaging", "gva", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (ABManager.getInstance().getIntValue(true, "locallife_shelf_paging_experiment", 31744, 1) == 1) {
            return true;
        }
        return false;
    }
}
