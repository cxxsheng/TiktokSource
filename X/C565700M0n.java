package X;

import Y.ACListenerS40S0100000_2;
import Y.AUListenerS161S0300000_1;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.mix.refactor.inner.CompilationInnerPageFragment;
import com.ss.android.ugc.aweme.mix.refactor.param.CompilationPageParam;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0M0n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C565700M0n extends DetailFeedQPresenter<CompilationPageParam> {
    public final void T() {
        View view;
        Fragment fragmentP = getDetailFeedContext().getFeedContext().getFragmentP();
        if ((fragmentP instanceof CompilationInnerPageFragment) && fragmentP != null && (view = fragmentP.getView()) != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4i__res_0x7f0ac61d);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ig__res_0x7f0a3aac);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ihc);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rda);
            ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(150L);
            duration.addUpdateListener(new AUListenerS161S0300000_1(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, 2));
            Intrinsics.checkNotNull(duration);
            TimonTransmit.android_animation_Animator_addListener(duration, new Animator.AnimatorListener() { // from class: X.0M0m
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
                /* JADX WARN: Type inference failed for: r2v2, types: [android.app.Activity, androidx.fragment.app.FragmentActivity] */
                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    String activity = "acnul";
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    C565700M0n c565700M0n = this.a;
                    c565700M0n.getClass();
                    try {
                        FragmentActivity activity2 = c565700M0n.getDetailFeedContext().getActivity();
                        if (activity2 != null) {
                            activity2.finish();
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mix1.re.inn1.mod.com241", "acnul", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    C565700M0n c565700M0n2 = this.a;
                    c565700M0n2.getClass();
                    try {
                        activity = c565700M0n2.getDetailFeedContext().getActivity();
                        if (activity != 0) {
                            activity.overridePendingTransition(0, R.anim.__res_0x7f0100e8);
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.mix1.re.inn1.mod.com241", activity, "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            duration.start();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C565700M0n(IDetailFeedContext<CompilationPageParam> detailFeedContext) {
        super(detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter
    public final void onFirstBind(QModel qModel) {
        Fragment fragmentP;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (Intrinsics.areEqual(getFeedParam().getCompilationPageType(), "compilation_immersion_page")) {
            if (C3117012q.LIZ) {
                getQuery().gone();
                InterfaceC1659530tB6 feedContextNullable = getDetailFeedContext().getFeedContextNullable();
                if (feedContextNullable != null && (fragmentP = feedContextNullable.getFragmentP()) != null && (view = fragmentP.getView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.back_btn)) != null) {
                    ((ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setImageTintList(ColorStateList.valueOf(C555070Lj4.LIZ(R.color.ConstTextInverse)));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 3178));
                    return;
                }
                return;
            }
            getQuery().visible();
            getQuery().find(R.id.reb).clickListener(new ACListenerS40S0100000_2(this, 3179));
            return;
        }
        getQuery().gone();
    }
}
