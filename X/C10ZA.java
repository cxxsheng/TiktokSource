package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bizlogic.follow.remindback.RemindFollowBackManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS14S3100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.10ZA, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10ZA extends C10VO {
    @Override // X.C10VR
    public final String getTag() {
        return "remind_follow_back";
    }

    @Override // X.C10VR
    public final boolean isViewVisible() {
        User user = this.c;
        if (user != null && user.newFriendType == 1 && user.getFollowStatus() == 1) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10ZA(C10VT helper) {
        super(helper);
        Intrinsics.checkNotNullParameter(helper, "helper");
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C10ZA.class.getName());
            LIZIZ(this, view);
        }
    }

    public static final void LIZJ(C10ZA c10za, String str) {
        String uid;
        User user = c10za.c;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "friends_list");
        eventMapBuilderNewBuilder.appendParam("rec_uid", uid);
        eventMapBuilderNewBuilder.appendParam("event_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_back_remind_post", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.utils.RelationMobKt", "com.ss.android.ugc.aweme.utils.RelationMobKt", "mobFollowBackRemindPost", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    public static void LIZIZ(C10ZA c10za, View view) {
        String uid;
        String uid2;
        User user = c10za.c;
        String simpleName = null;
        if (user != null && (uid = user.getUid()) != null && !StringsKt__StringsKt.isBlank(uid)) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "friends_list");
            User user2 = c10za.c;
            if (user2 != null) {
                uid2 = user2.getUid();
            } else {
                uid2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("to_user_id", uid2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_back_remind_fixed_button_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.action.ProfileRemindFollowBackAction", "com.ss.android.ugc.aweme.profile.ui.action.ProfileRemindFollowBackAction", "mobFollowBackRemindFixedButtonClick", "()V", "0");
            RelationService relationService = RelationService.INSTANCE;
            relationService.promoteService().LIZJ();
            RemindFollowBackManager remindFollowBackManager = RemindFollowBackManager.LIZ;
            if (remindFollowBackManager.LIZ(uid)) {
                relationService.promoteService().LIZJ();
                remindFollowBackManager.LIZIZ(uid);
                FragmentActivity windowContext = c10za.a.getWindowContext();
                InterfaceC19339010eX interfaceC19339010eXRecommendService = relationService.recommendService();
                User user3 = c10za.c;
                ALambdaS14S3100000_38 aLambdaS14S3100000_38 = new ALambdaS14S3100000_38("friends_list", c10za, "发送成功", "提醒失败，请重试", 1);
                C19314710ac c19314710ac = new C19314710ac();
                aLambdaS14S3100000_38.invoke(c19314710ac);
                interfaceC19339010eXRecommendService.LJII(windowContext, user3, new C19314610ab(c19314710ac));
                c10za.a.onClickCallBack();
            } else {
                DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), "已超过最大提醒回关次数").show();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c10za.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.act1.ProfileRemindFollowBackAction", "com_ss_android_ugc_aweme_profile_ui_action_ProfileRemindFollowBackAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
