package X;

import Y.AObjectS162S0100000_24;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.lottie.LottieAnimationView;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0dqI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1070030dqI extends SharePanelModel {
    @Override // X.C1069070dok
    public final C1069070dok LIZIZ(int i, AbstractC1069140dor channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        return this;
    }

    @Override // X.C1069070dok
    public final C1069070dok LIZJ(C1069070dok item, int i) {
        Intrinsics.checkNotNullParameter(item, "item");
        return this;
    }

    public C1070030dqI(boolean z) {
        super(R.layout.__res_0x7f0d33be, new QPresenter() { // from class: X.0dqH
            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                DialogFragment dialogFragment;
                C1081060e85 c1081060e85;
                float fontScale;
                FontMode fontMode;
                if (!(qModel instanceof SharePanelModel) || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getQContext().getUiManager().rootView(), R.id.zlx)) == null) {
                    return;
                }
                C1069070dok c1069070dok = (C1069070dok) qModel;
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                LottieAnimationView lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.p9t);
                final TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id._0ew_res_0x7f0aac28);
                AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: X.07mo
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                        TextView textView2 = textView;
                        if (textView2 != null) {
                            textView2.setVisibility(8);
                        }
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                        TextView textView2 = textView;
                        if (textView2 != null) {
                            textView2.setVisibility(8);
                        }
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        final TextView textView2 = textView;
                        if (textView2 != null) {
                            TimonTransmit.android_view_View_postDelayed(textView2, new Runnable() { // from class: X.07mp
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    textView2.setVisibility(8);
                                }
                            }, 3500L);
                        }
                    }
                };
                if (lottieAnimationView != null) {
                    lottieAnimationView.setAnimation("share_panel_swipe_guide/finger_swipe_left_light.json");
                    lottieAnimationView.setImageAssetsFolder("share_panel_swipe_guide/images");
                    lottieAnimationView.setRepeatCount(1);
                    lottieAnimationView.addAnimatorListener(animatorListenerAdapter);
                    lottieAnimationView.playAnimation();
                }
                if (textView != null && c1069070dok.c) {
                    float f = 14;
                    ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
                    if (iLargeFontModeServiceLIZ != null && (fontMode = iLargeFontModeServiceLIZ.getFontMode()) != null) {
                        fontScale = fontMode.getFontScale();
                    } else {
                        fontScale = 1.0f;
                    }
                    textView.setTextSize(1, f * fontScale);
                }
                AbstractC1069060doj abstractC1069060doj = c1069070dok.l;
                if (abstractC1069060doj != null && (dialogFragment = abstractC1069060doj.LIZLLL) != null && (c1081060e85 = (C1081060e85) abstractC1069060doj.LIZJ(C1081060e85.class, dialogFragment)) != null) {
                    IMExtKt.LJIIJ(c1081060e85.c, dialogFragment, new AObjectS162S0100000_24(lottieAnimationView, 134));
                }
            }
        }, z);
    }
}
