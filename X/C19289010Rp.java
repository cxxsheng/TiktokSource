package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.experiment.ProfileMoreItemsSettings;
import com.ss.android.ugc.aweme.profile.model.ProfileMoreItemViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.widget.ProfileMoreDialogParams;
import com.ss.android.ugc.aweme.profile.ui.widget.ProfileMoreItemDialog;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Rp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19289010Rp extends C10VO {
    @Override // X.C10VR
    public final String getTag() {
        return "remove_fans";
    }

    @Override // X.C10VR
    public final boolean isViewVisible() {
        User user;
        if (!SharePrefCache.inst().getRemoveFollowerSwitch().getCache().booleanValue() || (user = this.c) == null || user.getFollowerStatus() != 1) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19289010Rp(C10VT helper) {
        super(helper);
        Intrinsics.checkNotNullParameter(helper, "helper");
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C19289010Rp.class.getName());
            LIZIZ(this, view);
        }
    }

    public final void onMobEvent(String str) {
        String registerFrom;
        String uid;
        String uid2;
        String enterFrom = this.a.getEnterFrom();
        int iHashCode = enterFrom.hashCode();
        String str2 = "friends_list";
        Integer numValueOf = null;
        if (iHashCode != 3135424) {
            if (iHashCode != 639227144) {
                if (iHashCode == 809483594 && enterFrom.equals("others_homepage")) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", this.a.getEnterFrom());
                    User user = this.c;
                    if (user != null) {
                        uid2 = user.getUid();
                    } else {
                        uid2 = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("to_user_id", uid2);
                    User user2 = this.c;
                    if (user2 != null) {
                        numValueOf = Integer.valueOf(user2.getFollowStatus());
                    }
                    eventMapBuilderNewBuilder.appendParam("relation_tag", numValueOf);
                    eventMapBuilderNewBuilder.appendParam("enter_method", this.b.getEnterMethod());
                    eventMapBuilderNewBuilder.appendParam("is_friend", C19288910Ro.LIZ(this.c));
                    TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreRemoveFansAction", "com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreRemoveFansAction", "onMobEvent", "(Ljava/lang/String;)V", "0");
                    return;
                }
                return;
            }
            if (!enterFrom.equals("friends_list")) {
                return;
            }
        } else if (!enterFrom.equals("fans")) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("enter_from", this.a.getEnterFrom());
        eventMapBuilderNewBuilder2.appendParam("enter_method", this.b.getEnterMethod());
        eventMapBuilderNewBuilder2.appendParam("previous_page", this.b.getPreviousPage());
        User user3 = this.c;
        if (user3 != null) {
            registerFrom = user3.getRegisterFrom();
        } else {
            registerFrom = null;
        }
        eventMapBuilderNewBuilder2.appendParam("register_from", registerFrom);
        User user4 = this.c;
        if (user4 != null) {
            uid = user4.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder2.appendParam("to_user_id", uid);
        if (Intrinsics.areEqual(this.a.getEnterFrom(), "fans")) {
            str2 = "personal_homepage";
        }
        eventMapBuilderNewBuilder2.appendParam("home_enter_page", str2);
        User user5 = this.c;
        if (user5 != null) {
            numValueOf = Integer.valueOf(user5.getFollowStatus());
        }
        eventMapBuilderNewBuilder2.appendParam("relation_tag", numValueOf);
        eventMapBuilderNewBuilder2.appendParam("is_friend", C19288910Ro.LIZ(this.c));
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreRemoveFansAction", "com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreRemoveFansAction", "onMobEvent", "(Ljava/lang/String;)V", "0");
    }

    public static void LIZIZ(C19289010Rp c19289010Rp, View view) {
        String string;
        String string2;
        String simpleName;
        c19289010Rp.onMobEvent("click_remove_fans");
        if (Intrinsics.areEqual(c19289010Rp.a.getEnterFrom(), "fans")) {
            User user = c19289010Rp.c;
            if (user != null) {
                ProfileMoreItemViewModel profileMoreItemViewModel = c19289010Rp.b;
                String uid = user.getUid();
                if (uid == null) {
                    uid = "";
                }
                profileMoreItemViewModel.getClass();
                profileMoreItemViewModel.ml1().setValue(uid);
            }
        } else {
            User user2 = c19289010Rp.c;
            if (user2 != null) {
                c19289010Rp.onMobEvent("remove_fans_view_show");
                UrlModel urlModelLIZ = C10W6.LIZ(user2);
                if (ProfileMoreItemsSettings.LIZ() && C1DCZ.LIZIZ.LIZ().LJI(user2, "profile_more")) {
                    FragmentActivity windowContext = c19289010Rp.a.getWindowContext();
                    User user3 = c19289010Rp.c;
                    Intrinsics.checkNotNull(user3);
                    string = windowContext.getString(R.string.__res_0x7f117052, UserNameUtils.LIZIZ(user3, ""));
                } else {
                    string = c19289010Rp.a.getWindowContext().getString(R.string.__res_0x7f11704f);
                }
                if (ProfileMoreItemsSettings.LIZ() && C1DCZ.LIZIZ.LIZ().LJI(user2, "profile_more")) {
                    string2 = c19289010Rp.a.getWindowContext().getString(R.string.__res_0x7f117051);
                } else {
                    string2 = c19289010Rp.a.getWindowContext().getString(R.string.__res_0x7f117050);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new ProfileMoreItemDialog(c19289010Rp.a.getWindowContext(), new ProfileMoreDialogParams(urlModelLIZ, string, string2, c19289010Rp.a.getWindowContext().getString(R.string.__res_0x7f11704e), new ALambdaS922S0100000_38(c19289010Rp, CameraPositionConfigMaxFrameSize.DEFAULT))));
            }
        }
        c19289010Rp.a.onClickCallBack();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c19289010Rp.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.act1.ProfileMoreRemoveFansAction", "com_ss_android_ugc_aweme_profile_ui_action_ProfileMoreRemoveFansAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
