package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.friend_video_share.vm.FriendVideoShareVM;

/* renamed from: X.03o6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C995503o6 {
    public static FriendVideoShareVM LIZ(Activity activity) {
        if (activity != null && (activity instanceof FragmentActivity) && !activity.isFinishing() && !activity.isDestroyed()) {
            try {
                return (FriendVideoShareVM) ViewModelProviders.of((FragmentActivity) activity).get(FriendVideoShareVM.class);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.friend_video_share.vm.FriendVideoShareVM$Companion", "g", "java/lang/Throwable", ProfileManager.VERSION);
                ALog.i("FriendVideoShareVM", "get vm failed, activity=" + activity + ", t=" + th);
                return null;
            }
        }
        return null;
    }
}
