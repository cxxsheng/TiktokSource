package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.share_fission.view_model.ShareFissionFeedVM;

/* renamed from: X.03nZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C992203nZ {
    public static ShareFissionFeedVM LIZ(Activity activity) {
        if (activity != null && (activity instanceof FragmentActivity) && !activity.isFinishing() && !activity.isDestroyed()) {
            try {
                return (ShareFissionFeedVM) ViewModelProviders.of((FragmentActivity) activity).get(ShareFissionFeedVM.class);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sha7.vie19.sha190", "g", "java/lang/Throwable", ProfileManager.VERSION);
                ALog.i("ShareFissionFeedVM", "get vm failed, activity=" + activity + ", t=" + th);
                return null;
            }
        }
        return null;
    }
}
