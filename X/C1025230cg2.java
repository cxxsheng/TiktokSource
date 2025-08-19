package X;

import Y.ACListenerS50S0100000_13;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.familiar.pitaya.FamiliarPitayaSnackBar;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.service.HomepageCommonService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* renamed from: X.0cg2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1025230cg2 extends C1025260cg5 {
    @Override // X.C1025260cg5
    public final int LIZJ() {
        Context context;
        int iLIZIZ = HomepageCommonService.LJII().LIZIZ();
        if (iLIZIZ == 0) {
            int i = C14HE.LJIIL;
            C14HE c14he = C920003bv.LIZ;
            View view = this.LIZJ;
            if (view != null) {
                context = view.getContext();
            } else {
                context = null;
            }
            c14he.getClass();
            iLIZIZ = UnitUtils.dp2px(C14HE.LJIIJ(context));
        }
        return iLIZIZ + UnitUtils.dp2px(15.0d);
    }

    @Override // X.C1025260cg5
    public final void LJFF() {
        View view = this.LIZJ;
        if (view != null) {
            TimonTransmit.android_view_View_postOnAnimationDelayed(view, new Runnable() { // from class: X.0cg3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1025260cg5.LIZLLL(this.a);
                }
            }, 6000L);
        }
        FamiliarPitayaSnackBar familiarPitayaSnackBar = FamiliarPitayaSnackBar.LIZ;
        familiarPitayaSnackBar.getClass();
        FamiliarPitayaSnackBar.LIZJ.LIZIZ(familiarPitayaSnackBar, FamiliarPitayaSnackBar.LIZIZ[0], String.valueOf(System.currentTimeMillis()));
        FamiliarPitayaSnackBar.LIZIZ("show");
    }

    @Override // X.C1025260cg5
    public final void LIZ(final View view) throws Resources.NotFoundException {
        AnimationSet animationSet;
        Intrinsics.checkNotNullParameter(view, "view");
        PopViewManager.LIZ.getClass();
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(PopViewManager.LIZJ(), R.anim.__res_0x7f010118);
        if ((animationLoadAnimation instanceof AnimationSet) && (animationSet = (AnimationSet) animationLoadAnimation) != null) {
            animationSet.setFillAfter(true);
            animationSet.setAnimationListener(new Animation.AnimationListener() { // from class: X.0cg4
                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation) {
                    view.setVisibility(8);
                }
            });
            view.startAnimation(animationSet);
        }
    }

    @Override // X.C1025260cg5
    public final void LIZIZ(final View view) throws Resources.NotFoundException {
        AnimationSet animationSet;
        Intrinsics.checkNotNullParameter(view, "view");
        PopViewManager.LIZ.getClass();
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(PopViewManager.LIZJ(), R.anim.__res_0x7f010115);
        if ((animationLoadAnimation instanceof AnimationSet) && (animationSet = (AnimationSet) animationLoadAnimation) != null) {
            animationSet.setFillAfter(true);
            animationSet.setAnimationListener(new Animation.AnimationListener() { // from class: X.0LP1
                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationStart(Animation animation) {
                    view.setAlpha(1.0f);
                    view.setVisibility(0);
                }
            });
            view.startAnimation(animationSet);
        }
    }

    public C1025230cg2(ViewStub viewStub) {
        DmtTextView dmtTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup.LayoutParams layoutParams;
        super(viewStub);
        FamiliarTabService.INSTANCE.getLandingService();
        View view = this.LIZJ;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            PopViewManager.LIZ.getClass();
            layoutParams.width = Math.min(DuxUnitExtensionKt.LIZJ(PopViewManager.LIZJ()) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 556, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        View view2 = this.LIZJ;
        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ynp)) != null) {
            C1065250dia.LIZIZ(28, 28, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS50S0100000_13(this, 89));
        }
        View view3 = this.LIZJ;
        if (view3 != null && (dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.ynu)) != null) {
            CharSequence text = dmtTextView.getText();
            SpannableString spannableString = new SpannableString(text);
            Intrinsics.checkNotNull(text);
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default(text, ' ', 0, false, 6, (Object) null);
            if (iIndexOf$default > 0 && iIndexOf$default < text.length()) {
                PopViewManager.LIZ.getClass();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(PopViewManager.LIZJ().getResources(), R.color.__res_0x7f06001c)), iIndexOf$default, text.length(), 33);
                dmtTextView.setText(spannableString, TextView.BufferType.SPANNABLE);
            }
        }
        C0M1E listener = new View.OnClickListener() { // from class: X.0M1E
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                ViewEventTracker.onViewClick(view4);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view4);
                } else {
                    OperateMonitor.onClick(view4, C0M1E.class.getName());
                    LIZ(this, view4);
                }
            }

            public static void LIZ(C0M1E c0m1e, View view4) {
                FragmentActivity fragmentActivity;
                c0m1e.getClass();
                FamiliarPitayaSnackBar.LIZ.getClass();
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                String simpleName = null;
                if ((currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null) {
                    C0M1D.LIZ(fragmentActivity).GW("HOME", new TabRouteConfig("back_2_homepage_main", "click_button", "FamiliarPitayaSnackBar_back2HomepageMain", 0));
                }
                FamiliarPitayaSnackBar.LIZIZ("click");
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(c0m1e.toString());
                        sb.append(',');
                        if (view4 != null) {
                            simpleName = view4.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.inn4.toptip.SnackBarTip$2", "com_ss_android_ugc_aweme_familiar_innerview_toptip_SnackBarTip$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
        Intrinsics.checkNotNullParameter(listener, "listener");
        View view4 = this.LIZJ;
        if (view4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, listener);
        }
    }
}
