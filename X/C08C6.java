package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.JvmStatic;

/* renamed from: X.08C6, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08C6 {
    @JvmStatic
    public static C1668630tPm LIZ(Fragment fragment) {
        if (fragment != null && fragment.isAdded()) {
            try {
                return (C1668630tPm) ViewModelProviders.of(fragment).get(C1668630tPm.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.con6.kee5.fee323", "gvmod", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log(6, "FeedKeepBgPlayViewModel", "getViewModel error: " + e);
                return null;
            }
        }
        return null;
    }
}
