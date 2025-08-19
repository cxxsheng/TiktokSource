package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.guide.ProfileGuideTtAvatarSyncDialogFragment;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cW8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1019090cW8 {
    public static String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(AccountProxyService.userService().getCurUserId());
        sb.append("_remind_dialog_show");
        return StringBuilderCache.release(sb);
    }

    @JvmStatic
    public static boolean LIZIZ() {
        try {
            return Keva.getRepo("tt_profile_sync").getBoolean(LIZ(), false);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.gu.pro243", "hasho7", "java/lang/Throwable", ProfileManager.VERSION);
            PandaLog.LIZJ("ProfileGuideTtAvatarSyncDialogFragment", "hasShown", th);
            return true;
        }
    }

    @JvmStatic
    public static void LIZJ(FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Keva repo = Keva.getRepo("tt_profile_sync");
        if (!repo.getBoolean(LIZ(), false)) {
            Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("ProfileGuideTtAvatarSyncDialogFragment");
            if (!(fragmentFindFragmentByTag instanceof ProfileGuideTtAvatarSyncDialogFragment) || fragmentFindFragmentByTag == null) {
                fragmentFindFragmentByTag = new ProfileGuideTtAvatarSyncDialogFragment();
            }
            if (!fragmentFindFragmentByTag.isAdded()) {
                FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
                fragmentTransactionBeginTransaction.add(fragmentFindFragmentByTag, "ProfileGuideTtAvatarSyncDialogFragment");
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                repo.storeBoolean(LIZ(), true);
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("toutiao_profile_update_dialog_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.guide.ProfileGuideTtAvatarSyncDialogFragment", "com.ss.android.ugc.aweme.profile.guide.ProfileGuideTtAvatarSyncDialogFragment$Companion", "show", "(Landroidx/fragment/app/FragmentManager;)V", "0");
            }
        }
    }
}
