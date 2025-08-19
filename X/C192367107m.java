package X;

import Y.AContinuationS318S0200000_38;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.api.EnterpriseVerifyInfoApi;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.ProfileEditEnterpriseVerifyInfoActivity;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.107m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192367107m extends C107W {
    public EnterpriseVerifyInfoApi.EnterpriseVerifyReviewInfo f;

    @Override // X.C107W
    public final boolean LJIIJ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        return false;
    }

    @Override // X.C107W
    public final void LJIIIIZZ() {
        EventBusWrapper.register(this);
    }

    @Override // X.C107W
    public final void LJIIIZ() {
        EventBusWrapper.unregister(this);
    }

    public final void LJIIL() {
        User curUser = AccountProxyService.userService().getCurUser();
        if (!C192374107t.LIZIZ(curUser)) {
            LIZJ().setVisibility(8);
            return;
        }
        LIZJ().setVisibility(0);
        LJII("edit_profile_enterprise_verify_info_show");
        EnterpriseVerifyInfoApi.LIZ().continueWith(new AContinuationS318S0200000_38(this, curUser, 1), Task.UI_THREAD_EXECUTOR);
    }

    @Override // X.C107W
    public final void LJI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        LJIIL();
        LIZJ().setLeftText(LJ(R.string.__res_0x7f112bf5));
        LIZJ().setHintText("");
    }

    @Override // X.C107W, android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJIIJJI(this, view);
        } else {
            OperateMonitor.onClick(view, C192367107m.class.getName());
            LJIIJJI(this, view);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onUpdateEnterpriseVerifyInfoSuccess(C192368107n event) {
        Intrinsics.checkNotNullParameter(event, "event");
        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), event.LIZ).show();
        LJIIL();
    }

    public static void LJIIJJI(C192367107m c192367107m, View view) {
        Boolean boolValueOf;
        String forbidUpdateReason;
        c192367107m.LJII("edit_profile_enterprise_verify_info_click");
        EnterpriseVerifyInfoApi.EnterpriseVerifyReviewInfo enterpriseVerifyReviewInfo = c192367107m.f;
        String simpleName = null;
        if (enterpriseVerifyReviewInfo != null && enterpriseVerifyReviewInfo.getReviewStatus() != 2) {
            EnterpriseVerifyInfoApi.EnterpriseVerifyReviewInfo enterpriseVerifyReviewInfo2 = c192367107m.f;
            if (enterpriseVerifyReviewInfo2 != null) {
                boolValueOf = Boolean.valueOf(enterpriseVerifyReviewInfo2.getCanUpdateNow());
            } else {
                boolValueOf = null;
            }
            if (C098S.LIZ(boolValueOf)) {
                EnterpriseVerifyInfoApi.EnterpriseVerifyReviewInfo enterpriseVerifyReviewInfo3 = c192367107m.f;
                if (enterpriseVerifyReviewInfo3 != null) {
                    forbidUpdateReason = enterpriseVerifyReviewInfo3.getForbidUpdateReason();
                } else {
                    forbidUpdateReason = null;
                }
                Context context = c192367107m.LIZJ().getContext();
                if (forbidUpdateReason == null) {
                    forbidUpdateReason = "";
                }
                DmtToast.makeNeutralToast(context, forbidUpdateReason).show();
            } else {
                FragmentActivity activity = c192367107m.LIZIZ().getActivity();
                String enterpriseVerifyReason = AccountProxyService.userService().getCurUser().getEnterpriseVerifyReason();
                if (activity != null) {
                    Intent intent = new Intent(activity, (Class<?>) ProfileEditEnterpriseVerifyInfoActivity.class);
                    intent.putExtra("verify_info", enterpriseVerifyReason);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c192367107m.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.edi.fra.mod.VerifyInfoItemModule", "com_ss_android_ugc_aweme_profile_edit_fragment_module_VerifyInfoItemModule_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
