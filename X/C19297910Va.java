package X;

import Y.ACListenerS560S0100000_38;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.ui.AlertDialogHelper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Va, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19297910Va extends C10VO {
    @Override // X.C10VR
    public final String getTag() {
        return "unfollow_request";
    }

    @Override // X.C10VR
    public final boolean isViewVisible() {
        User user;
        if (!C19298010Vb.LIZ() || (user = this.c) == null || !C19315810an.LJIIIIZZ(user)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19297910Va(C10VT helper) {
        super(helper);
        Intrinsics.checkNotNullParameter(helper, "helper");
    }

    @Override // X.C10VO
    public final boolean LIZ(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        LIZJ("show");
        return false;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C19297910Va.class.getName());
            LIZIZ(this, view);
        }
    }

    public final void LIZJ(String str) {
        String uid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        User user = this.c;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
        eventMapBuilderNewBuilder.appendParam("action_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("cancel_follow_apply", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.action.ProfileCancelFollowRequestAction", "com.ss.android.ugc.aweme.profile.ui.action.ProfileCancelFollowRequestAction", "mobCancelFollowApply", "(Ljava/lang/String;)V", "0");
    }

    public static void LIZIZ(C19297910Va c19297910Va, View view) {
        String simpleName;
        c19297910Va.getClass();
        AlertDialogHelper alertDialogHelper = new AlertDialogHelper(c19297910Va.a.getWindowContext());
        alertDialogHelper.setItems(new String[]{c19297910Va.a.getWindowContext().getResources().getString(R.string.__res_0x7f110fb3), c19297910Va.a.getWindowContext().getResources().getString(R.string.__res_0x7f110cca)}, new ACListenerS560S0100000_38(c19297910Va, 9));
        try {
            alertDialogHelper.show();
            c19297910Va.LIZJ("click");
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.act1.ProfileCancelFollowRequestAction", "com_ss_android_ugc_aweme_profile_ui_action_ProfileCancelFollowRequestAction__onClick$___twin___", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c19297910Va.toString());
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
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.ui.act1.ProfileCancelFollowRequestAction", "com_ss_android_ugc_aweme_profile_ui_action_ProfileCancelFollowRequestAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
