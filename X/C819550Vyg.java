package X;

import android.app.Activity;
import android.app.Dialog;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.UpdateAvatarDialog;
import com.ss.android.ugc.aweme.profile.ui.UpdateNickNameDialog;

/* renamed from: X.0Vyg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C819550Vyg {
    public static boolean LIZ;

    public static String LIZ(int i) {
        return i != 1 ? i != 2 ? i != 3 ? "" : "all" : "nick_name" : "avatar";
    }

    public static boolean LIZIZ(boolean z) {
        int iIntValue = SharePrefCache.inst().getUpdateUserPosition().getCache().intValue();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (z) {
            if (iIntValue == 1 && jCurrentTimeMillis - SharePrefCache.inst().getLastCloseUpdateDialogTime().getCache().longValue() > 86400000) {
                return true;
            }
            return false;
        }
        if (iIntValue == 0 && LIZ && jCurrentTimeMillis - SharePrefCache.inst().getLastCloseFeedUpdateDialogTime().getCache().longValue() > SharePrefCache.inst().getUpdateUserFrequency().getCache().intValue() * 3600000) {
            LIZ = false;
            return true;
        }
        return false;
    }

    public static void LIZJ(final Activity activity, final InterfaceC2201201Ayh interfaceC2201201Ayh, final Fragment fragment, final boolean z) {
        User curUser;
        int i;
        if (SharePrefCache.inst().getIsEnableUpdateUserDialog().getCache().booleanValue() && (curUser = AccountProxyService.userService().getCurUser()) != null && curUser.getWxTag() != 0 && LIZIZ(z)) {
            final int wxTag = curUser.getWxTag();
            if (NetworkStateManager.getInstance().LIZJ()) {
                i = 0;
            } else {
                i = 1000;
            }
            Worker.postMain(new Runnable() { // from class: X.0Vyd
                @Override // java.lang.Runnable
                public final void run() {
                    Dialog updateAvatarDialog;
                    int i2 = wxTag;
                    Activity activity2 = activity;
                    InterfaceC2201201Ayh interfaceC2201201Ayh2 = interfaceC2201201Ayh;
                    Fragment fragment2 = fragment;
                    boolean z2 = z;
                    if (i2 != 1 && i2 != 3) {
                        if (i2 == 2) {
                            updateAvatarDialog = new UpdateNickNameDialog(activity2, z2);
                        } else {
                            return;
                        }
                    } else {
                        updateAvatarDialog = new UpdateAvatarDialog(activity2, i2, interfaceC2201201Ayh2, fragment2, z2);
                    }
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(updateAvatarDialog);
                        updateAvatarDialog.setCanceledOnTouchOutside(false);
                        updateAvatarDialog.setCancelable(false);
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("type", C819550Vyg.LIZ(i2));
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("profile_update_alert", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.util.UpdateUserInfoHelper", "com.ss.android.ugc.aweme.profile.util.UpdateUserInfoHelper", "sendDialogShowEvent", "(I)V", ProfileManager.VERSION);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.uti.upd28", "lam9uusdiifnee6", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }, i);
        }
    }
}
