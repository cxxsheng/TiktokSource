package X;

import android.content.ComponentName;
import android.content.pm.PackageManager;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0H7M, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H7M {
    public static boolean LIZ(FragmentActivity fragmentActivity, String str, String str2) throws PackageManager.NameNotFoundException {
        try {
            fragmentActivity.getPackageManager().getActivityInfo(new ComponentName(str, str2), 128);
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ac.group_onekey.ut.app50", "isActivityExists", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
            return false;
        }
    }
}
