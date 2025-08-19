package X;

import Y.ACallableS141S0200000_50;
import Y.AObjectS185S0100000_50;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.NullValueException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.apt.sharedpref.HomeSpManager;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils;
import com.ss.android.ugc.aweme.global.config.settings.pojo.UgAwemeActivitySetting;
import com.ss.android.ugc.aweme.global.config.settings.pojo.UrlModel;
import com.ss.android.ugc.aweme.main.MainTabPreferences;
import com.ss.android.ugc.aweme.share.viewmodel.FeedPanelStateViewModel;
import com.ss.android.ugc.aweme.specact.experiment.FestivalCodeOptimize;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1FQp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2310841FQp implements InterfaceC1313930kBg {
    public final FragmentActivity LIZ;
    public final UgAwemeActivitySetting LIZIZ;
    public final View LIZJ;
    public final FeedPanelStateViewModel LIZLLL;
    public String LJ;
    public UrlModel LJFF;
    public final int LJI;
    public C2251208l9 LJII;
    public boolean LJIIIIZZ;

    @Override // X.InterfaceC1313930kBg
    public final void LIZIZ() {
        C2251208l9 c2251208l9 = this.LJII;
        if (c2251208l9 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c2251208l9);
        }
    }

    public final void LIZLLL() {
        if (this.LJ != null) {
            FragmentActivity fragmentActivity = this.LIZ;
            View view = this.LIZJ;
            String str = this.LJ;
            Intrinsics.checkNotNull(str, "null cannot be cast to non-null type kotlin.String");
            final C2251208l9 c2251208l9 = new C2251208l9(fragmentActivity, view, str, this.LJFF, this.LJI);
            View view2 = c2251208l9.LIZ;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAsDropDown_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAsDropDown_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(c2251208l9, view2, c2251208l9.LJI, -(view2.getHeight() + c2251208l9.LIZLLL + c2251208l9.LJFF), 51);
                TimonTransmit.android_view_View_post(c2251208l9.LJ, new Runnable() { // from class: X.08Iv
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C2251208l9 c2251208l92 = c2251208l9;
                        c2251208l92.getClass();
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(ObjectAnimator.ofFloat(c2251208l92.LJ, "scaleX", 0.0f, 1.0f), ObjectAnimator.ofFloat(c2251208l92.LJ, "scaleY", 0.0f, 1.0f), ObjectAnimator.ofFloat(c2251208l92.LJ, "alpha", 0.0f, 1.0f));
                        animatorSet.setDuration(300L);
                        animatorSet.start();
                    }
                });
                long j = c2251208l9.LIZIZ;
                TimonTransmit.android_view_View_removeCallbacks(c2251208l9.getContentView(), c2251208l9.LIZJ);
                TimonTransmit.android_view_View_postDelayed(c2251208l9.getContentView(), c2251208l9.LIZJ, j);
            }
            C2310591FPq c2310591FPq = C19920412q7.LIZ;
            FragmentActivity context = this.LIZ;
            c2310591FPq.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            c2310591FPq.LJIIL().storeBoolean("bubble_state", true);
            this.LJII = c2251208l9;
        }
    }

    @Override // X.InterfaceC1313930kBg
    public final void LIZ(Boolean bool) {
        if (FestivalCodeOptimize.LIZ()) {
            Task.callInBackground(new ACallableS141S0200000_50(this, bool, 7));
        } else {
            if (!LIZJ(this.LIZIZ, bool)) {
                return;
            }
            LIZLLL();
        }
    }

    public final boolean LIZJ(UgAwemeActivitySetting ugAwemeActivitySetting, Boolean bool) {
        if (this.LJII != null || ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            return false;
        }
        Boolean value = this.LIZLLL.getCommentPanelShowing().getValue();
        Boolean value2 = this.LIZLLL.getSharePanelShowing().getValue();
        Boolean value3 = this.LIZLLL.getStoryPageShowing().getValue();
        if (value != null && value.booleanValue()) {
            return false;
        }
        if (value2 != null && value2.booleanValue()) {
            return false;
        }
        if ((value3 != null && value3.booleanValue()) || this.LJIIIIZZ || this.LIZ == null || ugAwemeActivitySetting == null) {
            return false;
        }
        try {
            this.LJ = ugAwemeActivitySetting.getProfileTabGuide().getBubble().getText();
            if (!TextUtils.isEmpty(r0)) {
                C2310591FPq c2310591FPq = C19920412q7.LIZ;
                FragmentActivity context = this.LIZ;
                c2310591FPq.getClass();
                Intrinsics.checkNotNullParameter(context, "context");
                if (c2310591FPq.LJIIL().getBoolean("bubble_state", false) || ((MainTabPreferences) HomeSpManager.getSP(this.LIZ, MainTabPreferences.class)).hasClosedActivityLink(false)) {
                    return false;
                }
                try {
                    if (!ugAwemeActivitySetting.getOverallSwitch().booleanValue() || !SpecActUtilImpl.LIZIZ().LIZ(ugAwemeActivitySetting.getStartTime(), ugAwemeActivitySetting.getEndTime(), "\"我的\"气泡入口") || Feed0VVManagerUtils.isFirstInstallAndFirstLaunch().booleanValue()) {
                        return false;
                    }
                    String text = ugAwemeActivitySetting.getProfileTabGuide().getBubble().getText();
                    if (TextUtils.isEmpty(text) || !Intrinsics.areEqual(bool, Boolean.TRUE)) {
                        return false;
                    }
                    this.LJ = text;
                    try {
                        this.LJFF = ugAwemeActivitySetting.getProfileTabGuide().getBubble().getResourceUrl();
                        return true;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.min31.nin", "shosfispopwi", "java/lang/Exception", ProfileManager.VERSION);
                        return true;
                    }
                } catch (NullValueException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.spe.min31.nin", "shosfispopwi", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    return false;
                }
            }
        } catch (NullValueException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.spe.min31.nin", "judpopfset", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
        }
        return false;
    }

    public C2310841FQp(View anchor, FragmentActivity activity, UgAwemeActivitySetting ugAwemeActivitySetting) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        this.LIZ = activity;
        this.LIZIZ = ugAwemeActivitySetting;
        this.LIZJ = anchor;
        FeedPanelStateViewModel feedPanelStateViewModel = (FeedPanelStateViewModel) ViewModelProviders.of(activity).get(FeedPanelStateViewModel.class);
        this.LIZLLL = feedPanelStateViewModel;
        feedPanelStateViewModel.getCommentPanelShowing().observe(activity, new AObjectS185S0100000_50(this, 38));
        feedPanelStateViewModel.getLoginPanelShowing().observe(activity, new AObjectS185S0100000_50(this, 39));
        feedPanelStateViewModel.getSharePanelShowing().observe(activity, new AObjectS185S0100000_50(this, 40));
        feedPanelStateViewModel.getStoryPageShowing().observe(activity, new AObjectS185S0100000_50(this, 41));
        feedPanelStateViewModel.getPrivacyPolicyDialogShowing().observe(activity, new AObjectS185S0100000_50(this, 42));
        this.LJ = "";
        this.LJI = 5000;
    }
}
