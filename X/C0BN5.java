package X;

import Y.ACListenerS7S0300000_6;
import android.graphics.PointF;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.widget.Button;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.feed.model.AntiAddictionMask;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.antiaddiction.ui.AntiAddictionInterpolatorKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BN5, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BN5 {
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0BN8] */
    public static final C0BN8 LIZ(final ViewGroup container, AntiAddictionMask mask, C0B94 c0b94) throws Throwable {
        final ConstraintLayout constraintLayout;
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(mask, "mask");
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(container.getContext()), R.layout.__res_0x7f0d07d7, container, true);
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof ConstraintLayout) && (constraintLayout = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(constraintLayout.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.08GX
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    int fullScreenHeight;
                    ViewTreeObserver viewTreeObserver;
                    ConstraintLayout constraintLayout2 = constraintLayout;
                    Guideline guideline = (Guideline) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout2, R.id.kel);
                    int height = constraintLayout2.getHeight();
                    if (height > 0 && (fullScreenHeight = ScreenUtils.getFullScreenHeight(constraintLayout2.getContext())) > 0) {
                        float f = (0.6f / fullScreenHeight) * height;
                        if (f > 0.0f && f < 1.0f && guideline != null) {
                            guideline.setGuidelinePercent(f);
                        }
                        View view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                        if ((view instanceof ConstraintLayout) && view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this);
                        }
                    }
                }
            });
        }
        AppCompatTextView appCompatTextView = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._25r_res_0x7f0abd0c);
        if (appCompatTextView != null) {
            appCompatTextView.setText(mask.getTitle());
            C299240BhP.LIZJ(appCompatTextView);
        }
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._25q_res_0x7f0abd0b);
        if (appCompatTextView2 != null) {
            appCompatTextView2.setText(mask.getSubtitle());
            C299240BhP.LIZJ(appCompatTextView2);
        }
        Button button = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.cm4);
        if (button != null) {
            button.setText(mask.getPrimaryButton().getFirst());
            C299240BhP.LIZIZ(button);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS7S0300000_6(button, mask, c0b94, 30));
        }
        Button button2 = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.cm3);
        if (button2 != null) {
            button2.setText(mask.getSecondaryButton().getFirst());
            C299240BhP.LIZIZ(button2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button2, new ACListenerS7S0300000_6(button2, mask, c0b94, 31));
        }
        return new C0BN9(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, container) { // from class: X.0BN8
            public final /* synthetic */ View LIZIZ;
            public final /* synthetic */ ViewGroup LIZJ;

            @Override // X.C0BN9
            public final void LIZ(Pair<Integer, Integer> visibilityChange) {
                Intrinsics.checkNotNullParameter(visibilityChange, "visibilityChange");
                int iIntValue = visibilityChange.getSecond().intValue();
                if (iIntValue != 0) {
                    if (iIntValue != 4 && iIntValue != 8) {
                        return;
                    }
                    this.LIZIZ.clearAnimation();
                    this.LIZIZ.setVisibility(visibilityChange.getSecond().intValue());
                    return;
                }
                if (this.LIZIZ.getVisibility() == 0) {
                    return;
                }
                View view = this.LIZIZ;
                Intrinsics.checkNotNull(view);
                Pair pair = TuplesKt.to(Float.valueOf(0.0f), Float.valueOf(1.0f));
                Pair pair2 = TuplesKt.to(new PointF(0.0f, UIUtils.dip2Px(this.LIZJ.getContext(), 10.0f)), new PointF(0.0f, 0.0f));
                Interpolator interpolator = (Interpolator) AntiAddictionInterpolatorKt.LIZ.getValue();
                final View view2 = this.LIZIZ;
                C299240BhP.LIZ(view, pair, pair2, true, false, interpolator, new Animation.AnimationListener() { // from class: X.0BNA
                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationEnd(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationStart(Animation animation) {
                        view2.setVisibility(0);
                    }
                });
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                this.LIZIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                this.LIZJ = container;
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
        };
    }
}
