package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@ABKey("edit_page_generic_template_pre_download_count")
/* renamed from: X.0191, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0191 {
    @JvmStatic
    public static final int LIZ() {
        int intValue = 0;
        try {
            intValue = ABManager.getInstance().getIntValue(true, "edit_page_generic_template_pre_download_count", 31744, 0);
            return intValue;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.eff.ab.edi34", "cou", "java/lang/Exception", ProfileManager.VERSION);
            return intValue;
        }
    }
}
