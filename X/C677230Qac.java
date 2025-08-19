package X;

import android.app.Activity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.ActivityStack;

/* renamed from: X.0Qac, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C677230Qac {
    public static String LIZ() {
        String simpleName = "others";
        try {
            Activity previousActivity = ActivityStack.getPreviousActivity();
            if (previousActivity == null) {
                return "others";
            }
            simpleName = previousActivity.getClass().getSimpleName();
            return simpleName;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.SearchConstants$SearchPage", "getPreviousActivityClassName", "java/lang/Exception", ProfileManager.VERSION);
            return simpleName;
        }
    }
}
