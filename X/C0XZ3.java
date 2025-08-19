package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.profile.ProfileConstants;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.0XZ3, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XZ3 {
    public static boolean LIZ;

    public static void LIZIZ(final FragmentActivity fragmentActivity, final boolean z) {
        if (fragmentActivity != null && !TiktokSkinHelper.isNightMode()) {
            if (LIZ != z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setStatusBarDarkFont isDarkFont = ");
                sb.append(z);
                ALog.d("PandaProfileStatusBarUtils", StringBuilderCache.release(sb));
            }
            LIZ = z;
            IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
            if (iPadMultiScreenDelegate.LIZ() && iPadMultiScreenDelegate.LJIJJLI(fragmentActivity, z)) {
                return;
            }
            TimonTransmit.android_app_Activity_runOnUiThread(fragmentActivity, new Runnable() { // from class: X.0XZ4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    StatusBarUtil.LJ(fragmentActivity, z);
                }
            });
        }
    }

    public static void LIZ(FragmentActivity fragmentActivity, User user, boolean z) {
        if (user != null && !TiktokSkinHelper.isNightMode()) {
            try {
                StatusBarUtil.setStatusBarColor(fragmentActivity, C829940WaL.LIZJ(ProfileConstants.LIZ, user.coverColour));
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.ut.pan51", "sestabarcol", "java/lang/ClassCastException", ProfileManager.VERSION);
            }
            LIZIZ(fragmentActivity, z);
        }
    }
}
