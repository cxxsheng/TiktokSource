package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.IFollowRelationService;
import com.ss.android.ugc.aweme.profile.experiment.ProfileMoreItemsSettings;
import com.ss.android.ugc.aweme.profile.model.User;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10VX, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10VX extends C10VO implements ByteXGenericLifecycleObserver {
    @Override // X.C10VR
    public final String getTag() {
        return "setup_group";
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.C10VR
    public final boolean isViewVisible() {
        if (this.c == null) {
            return false;
        }
        if (ProfileMoreItemsSettings.LIZ()) {
            if (!C19315810an.LIZIZ(this.c) || C3192015n.LIZ) {
                return false;
            }
            return true;
        }
        User user = this.c;
        Intrinsics.checkNotNull(user);
        if (user.getFollowStatus() != 0) {
            User user2 = this.c;
            Intrinsics.checkNotNull(user2);
            if (!user2.isBlock) {
                return !C3192015n.LIZ;
            }
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10VX(C10VT helper) {
        super(helper);
        Intrinsics.checkNotNullParameter(helper, "helper");
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C10VX.class.getName());
            LIZIZ(this, view);
        }
    }

    public static void LIZIZ(C10VX c10vx, View view) {
        String uid;
        String secUid;
        String simpleName = null;
        if (c10vx.a.getWindowContext() != null) {
            if (c10vx.c == null) {
                DmtToast.makeNeutralToast(c10vx.a.getWindowContext(), "参数错误", 1).show();
            } else {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "others_homepage");
                User user = c10vx.c;
                Intrinsics.checkNotNull(user);
                eventMapBuilderNewBuilder.appendParam("to_user_id", user.getUid());
                User user2 = c10vx.c;
                Intrinsics.checkNotNull(user2);
                eventMapBuilderNewBuilder.appendParam("relation_tag", user2.getFollowStatus());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("join_follow_group_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreSetupGroupAction", "com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreSetupGroupAction", "com_ss_android_ugc_aweme_profile_ui_action_ProfileMoreSetupGroupAction__onClick$___twin___", "(Landroid/view/View;)V", "0");
                c10vx.a.onClickCallBack();
                IFollowRelationService iFollowRelationService = C985103mQ.LIZ;
                FragmentActivity windowContext = c10vx.a.getWindowContext();
                User user3 = c10vx.c;
                if (user3 != null) {
                    uid = user3.getUid();
                } else {
                    uid = null;
                }
                User user4 = c10vx.c;
                if (user4 != null) {
                    secUid = user4.getSecUid();
                } else {
                    secUid = null;
                }
                iFollowRelationService.LJJIIZ(windowContext, uid, secUid);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c10vx.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.act1.ProfileMoreSetupGroupAction", "com_ss_android_ugc_aweme_profile_ui_action_ProfileMoreSetupGroupAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
