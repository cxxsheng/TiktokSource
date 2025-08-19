package X;

import O.O;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.closefriends.moment.dialog.MomentPartSeeDialog;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0mSZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1401280mSZ {
    @JvmStatic
    public static MomentPartSeeDialog LIZ(FragmentManager fragmentManager, String str) {
        MomentPartSeeDialog momentPartSeeDialog;
        Fragment fragmentFindFragmentByTag = null;
        if (fragmentManager != null) {
            fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("MomentPartSeeDialog");
        }
        if (!(fragmentFindFragmentByTag instanceof MomentPartSeeDialog) || (momentPartSeeDialog = (MomentPartSeeDialog) fragmentFindFragmentByTag) == null) {
            momentPartSeeDialog = new MomentPartSeeDialog();
        }
        momentPartSeeDialog.curMomentId = str;
        try {
            if (!momentPartSeeDialog.isAdded() && fragmentManager != null) {
                momentPartSeeDialog.show(fragmentManager, "MomentPartSeeDialog");
                return momentPartSeeDialog;
            }
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.mom.di.mom15", "s", "java/lang/IllegalStateException", ProfileManager.VERSION);
            ALog.i("MomentPartSeeDialog", O.C("e: ", e.getMessage()));
        }
        return momentPartSeeDialog;
    }
}
