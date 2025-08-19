package Y;

import X.C0XNL;
import X.C820880W1z;
import android.view.View;
import androidx.appcompat.app.AppCompatDialog;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.ISettingControlItemDialog;
import com.ss.android.ugc.aweme.setting.utils.RecommendStatusHelper;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class ACListenerS5S1300000_19 implements View.OnClickListener {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS5S1300000_19 aCListenerS5S1300000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS5S1300000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS5S1300000_19.class.getName());
            LIZ$0(aCListenerS5S1300000_19, view);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$0(ACListenerS5S1300000_19 aCListenerS5S1300000_19, View curItemView) {
        aCListenerS5S1300000_19.getClass();
        Intrinsics.checkNotNullParameter(curItemView, "curItemView");
        if (((ISettingControlItemDialog) aCListenerS5S1300000_19.l1) instanceof BottomSheetDialog) {
            if (curItemView.getId() == R.id.uoh) {
                ((PrivacySettingViewModel) aCListenerS5S1300000_19.l2).getClass();
                Integer num = (Integer) PrivacySettingViewModel.gl1().getValue();
                if (num != null && num.intValue() == 0) {
                    ((AppCompatDialog) ((ISettingControlItemDialog) aCListenerS5S1300000_19.l1)).dismiss();
                } else {
                    C820880W1z.LIZ(aCListenerS5S1300000_19.s0, "click_mutual");
                    RecommendStatusHelper.LIZ(0, (FragmentActivity) aCListenerS5S1300000_19.l3, new ALambdaS492S0200000_19((ISettingControlItemDialog) aCListenerS5S1300000_19.l1, curItemView, 115));
                    ((AppCompatDialog) ((ISettingControlItemDialog) aCListenerS5S1300000_19.l1)).dismiss();
                }
            } else if (curItemView.getId() == R.id.uog) {
                ((PrivacySettingViewModel) aCListenerS5S1300000_19.l2).getClass();
                Integer num2 = (Integer) PrivacySettingViewModel.gl1().getValue();
                if (num2 != null && num2.intValue() == 1) {
                    ((AppCompatDialog) ((ISettingControlItemDialog) aCListenerS5S1300000_19.l1)).dismiss();
                } else {
                    C820880W1z.LIZ(aCListenerS5S1300000_19.s0, "click_fans");
                    RecommendStatusHelper.LIZ(1, (FragmentActivity) aCListenerS5S1300000_19.l3, new ALambdaS492S0200000_19((ISettingControlItemDialog) aCListenerS5S1300000_19.l1, curItemView, 115));
                    ((AppCompatDialog) ((ISettingControlItemDialog) aCListenerS5S1300000_19.l1)).dismiss();
                }
            } else {
                ((AppCompatDialog) ((ISettingControlItemDialog) aCListenerS5S1300000_19.l1)).dismiss();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS5S1300000_19.toString() + ',' + curItemView.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ut.RecommendDialogHelper$setRecommendPermissionData$listener$1", "com_ss_android_ugc_aweme_setting_utils_RecommendDialogHelper$setRecommendPermissionData$listener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onClick$1(Y.ACListenerS5S1300000_19 r19, android.view.View r20) {
        /*
            r0 = r19
            java.lang.Object r1 = r0.l1
            android.view.View$OnClickListener r1 = (android.view.View.OnClickListener) r1
            java.lang.Object r3 = r0.l2
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = (com.ss.android.ugc.aweme.feed.model.Aweme) r3
            java.lang.String r7 = r0.s0
            java.lang.Object r4 = r0.l3
            com.ss.android.ugc.aweme.feed.model.AwemeRiskModel r4 = (com.ss.android.ugc.aweme.feed.model.AwemeRiskModel) r4
            r5 = r20
            boolean r0 = com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils.isDoubleClick(r5)
            if (r0 != 0) goto Lb8
            if (r1 == 0) goto L1d
            r1.onClick(r5)
        L1d:
            r2 = 0
            if (r3 == 0) goto Lbc
            com.ss.android.ugc.aweme.feed.model.AwemeRiskModel r1 = r3.getAwemeRiskModel()
            if (r1 == 0) goto Lbd
            java.lang.String r13 = r1.getUrl()
            java.lang.String r2 = r1.getIconUrl()
            int r10 = r1.getType()
        L32:
            java.lang.String r12 = ""
            if (r3 == 0) goto L3c
            java.lang.String r11 = r3.getAid()
            if (r11 != 0) goto L3d
        L3c:
            r11 = r12
        L3d:
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
            java.lang.String r9 = r0.getUid()
            if (r9 != 0) goto L4c
            r9 = r12
        L4c:
            if (r1 == 0) goto L54
            java.lang.String r8 = r1.getContent()
            if (r8 != 0) goto L55
        L54:
            r8 = r12
        L55:
            if (r2 == 0) goto Lb9
            int r0 = r2.length()
            if (r0 == 0) goto Lb9
            java.lang.String r1 = "prompt_label"
        L5f:
            long r2 = java.lang.System.currentTimeMillis()
            java.lang.String r14 = "click_feed_warning_strip"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r6 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r0 = "group_id"
            r6.appendParam(r0, r11)
            java.lang.String r0 = "user_id"
            r6.appendParam(r0, r9)
            java.lang.String r0 = "warn_type"
            r6.appendParam(r0, r10)
            java.lang.String r0 = "strip_text"
            r6.appendParam(r0, r8)
            java.lang.String r0 = "strip_type"
            r6.appendParam(r0, r1)
            java.lang.String r1 = X.C815180Vrd.LIZ(r13)
            java.lang.String r0 = "href_type"
            r6.appendParam(r0, r1)
            java.lang.String r0 = "time"
            r6.appendParam(r0, r2)
            if (r7 != 0) goto L93
            r7 = r12
        L93:
            java.lang.String r0 = "enter_from"
            r6.appendParam(r0, r7)
            java.util.Map r15 = r6.builder()
            java.lang.String r16 = "com.ss.android.ugc.aweme.feed.quick.helper.FeedReportWarnMobHelper"
            java.lang.String r17 = "com.ss.android.ugc.aweme.feed.quick.helper.FeedReportWarnMobHelper"
            java.lang.String r18 = "mobClickWarnStrip"
            java.lang.String r19 = "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V"
            java.lang.String r20 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r14, r15, r16, r17, r18, r19, r20)
            android.content.Context r1 = r5.getContext()
            java.lang.String r0 = r4.getUrl()
            com.bytedance.router.SmartRoute r0 = com.bytedance.router.SmartRouter.buildRoute(r1, r0)
            r0.open()
        Lb8:
            return
        Lb9:
            java.lang.String r1 = "default_exclamation_mark"
            goto L5f
        Lbc:
            r1 = r2
        Lbd:
            r13 = r2
            r10 = -1
            goto L32
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS5S1300000_19.onClick$1(Y.ACListenerS5S1300000_19, android.view.View):void");
    }

    public ACListenerS5S1300000_19(Object obj, Object obj2, String str, Object obj3, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l2 = obj2;
        this.s0 = str;
        this.l3 = obj3;
    }
}
