package X;

import Y.AUListenerS207S0100000_22;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.LiveLifeModel;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExtendArea;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.widget.extendarea.utils.ExtendViewFlipper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0a2q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C924050a2q implements InterfaceC922920a11 {
    public final C922910a10 LIZIZ;
    public final TranslateAnimation LIZJ;
    public final int LIZLLL;

    public C924050a2q(C922910a10 itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LIZIZ = itemView;
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, 0.0f);
        translateAnimation.setDuration(500L);
        this.LIZJ = translateAnimation;
        this.LIZLLL = C915890Zpg.LIZIZ(5);
    }

    @Override // X.InterfaceC922920a11
    public final void LIZ(PreviewExtendArea previewExtendArea) {
        List<String> list;
        ViewGroup.LayoutParams layoutParams;
        ConstraintLayout.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        ViewGroup.LayoutParams layoutParams4;
        ConstraintLayout.LayoutParams layoutParams5;
        ViewGroup.LayoutParams layoutParams6;
        ViewGroup.LayoutParams layoutParams7;
        ViewGroup.LayoutParams layoutParams8;
        ViewGroup.LayoutParams layoutParams9;
        if (previewExtendArea == null) {
            return;
        }
        this.LIZIZ.setAlpha(1.0f);
        ViewGroup bottomGroup = this.LIZIZ.getBottomGroup();
        if (bottomGroup != null) {
            bottomGroup.setAlpha(1.0f);
        }
        ViewGroup midGroup = this.LIZIZ.getMidGroup();
        if (midGroup != null) {
            midGroup.setAlpha(1.0f);
        }
        ViewGroup bottomGroup2 = this.LIZIZ.getBottomGroup();
        ConstraintLayout.LayoutParams layoutParams10 = null;
        if (bottomGroup2 != null) {
            ViewGroup bottomGroup3 = this.LIZIZ.getBottomGroup();
            if (bottomGroup3 != null) {
                layoutParams9 = bottomGroup3.getLayoutParams();
            } else {
                layoutParams9 = null;
            }
            Intrinsics.checkNotNull(layoutParams9, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams9;
            marginLayoutParams.bottomMargin = 0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(bottomGroup2, marginLayoutParams);
        }
        ViewGroup midGroup2 = this.LIZIZ.getMidGroup();
        if (midGroup2 != null) {
            ViewGroup midGroup3 = this.LIZIZ.getMidGroup();
            if (midGroup3 != null) {
                layoutParams8 = midGroup3.getLayoutParams();
            } else {
                layoutParams8 = null;
            }
            Intrinsics.checkNotNull(layoutParams8, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams8;
            marginLayoutParams2.topMargin = 0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(midGroup2, marginLayoutParams2);
        }
        ViewGroup midGroup4 = this.LIZIZ.getMidGroup();
        if (midGroup4 != null) {
            ViewGroup midGroup5 = this.LIZIZ.getMidGroup();
            if (midGroup5 != null) {
                layoutParams7 = midGroup5.getLayoutParams();
            } else {
                layoutParams7 = null;
            }
            Intrinsics.checkNotNull(layoutParams7, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams7;
            marginLayoutParams3.leftMargin = this.LIZLLL;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(midGroup4, marginLayoutParams3);
        }
        FrameLayout mPreIconContainer = this.LIZIZ.getMPreIconContainer();
        if (mPreIconContainer != null) {
            mPreIconContainer.setVisibility(0);
        }
        this.LIZIZ.clearAnimation();
        ViewGroup bottomGroup4 = this.LIZIZ.getBottomGroup();
        if (bottomGroup4 != null) {
            bottomGroup4.clearAnimation();
        }
        ViewGroup midGroup6 = this.LIZIZ.getMidGroup();
        if (midGroup6 != null) {
            midGroup6.clearAnimation();
        }
        FrameLayout mPreIconContainer2 = this.LIZIZ.getMPreIconContainer();
        if (mPreIconContainer2 != null) {
            mPreIconContainer2.clearAnimation();
        }
        FrameLayout mPreIconContainer3 = this.LIZIZ.getMPreIconContainer();
        if (mPreIconContainer3 != null) {
            mPreIconContainer3.setBackground(null);
        }
        SmartImageView preIcon = this.LIZIZ.getPreIcon();
        if (preIcon != null) {
            preIcon.setPadding(0, 0, 0, 0);
        }
        ImageModel extendIcon = previewExtendArea.getExtendIcon();
        if (extendIcon != null) {
            list = extendIcon.mUrls;
        } else {
            list = null;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(list));
        lightenImageRequestBuilderLoad.into(this.LIZIZ.getPreIcon());
        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_INSIDE);
        LiveLifeModel liveLifeModel = previewExtendArea.getLiveLifeModel();
        if (liveLifeModel != null && liveLifeModel.c == 1) {
            CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
            builderNewBuilder.roundAsCircle(true);
            lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
            SmartImageView preIcon2 = this.LIZIZ.getPreIcon();
            if (preIcon2 != null) {
                preIcon2.setPadding((int) C915890Zpg.LIZ(4.0f), (int) C915890Zpg.LIZ(4.0f), (int) C915890Zpg.LIZ(4.0f), (int) C915890Zpg.LIZ(4.0f));
            }
        } else {
            lightenImageRequestBuilderLoad.resize(C915890Zpg.LIZIZ(20), C915890Zpg.LIZIZ(20));
            SmartImageView preIcon3 = this.LIZIZ.getPreIcon();
            if (preIcon3 != null) {
                preIcon3.setPadding(0, 0, 0, 0);
            }
        }
        FrameLayout mPreIconContainer4 = this.LIZIZ.getMPreIconContainer();
        if (mPreIconContainer4 != null) {
            mPreIconContainer4.setBackground(AppCompatResources.getDrawable(this.LIZIZ.getContext(), R.drawable.__res_0x7f084353));
        }
        InterfaceC922920a11.LIZ.getClass();
        if (C922930a12.LIZ(previewExtendArea)) {
            FrameLayout mPreIconContainer5 = this.LIZIZ.getMPreIconContainer();
            if (mPreIconContainer5 != null) {
                FrameLayout mPreIconContainer6 = this.LIZIZ.getMPreIconContainer();
                if (mPreIconContainer6 != null && (layoutParams6 = mPreIconContainer6.getLayoutParams()) != null) {
                    layoutParams6.height = C915890Zpg.LIZIZ(38);
                    layoutParams6.width = C915890Zpg.LIZIZ(38);
                } else {
                    layoutParams6 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(mPreIconContainer5, layoutParams6);
            }
            ViewGroup midGroup7 = this.LIZIZ.getMidGroup();
            if (midGroup7 != null) {
                ViewGroup midGroup8 = this.LIZIZ.getMidGroup();
                if (midGroup8 != null) {
                    layoutParams4 = midGroup8.getLayoutParams();
                } else {
                    layoutParams4 = null;
                }
                if ((layoutParams4 instanceof ConstraintLayout.LayoutParams) && (layoutParams5 = (ConstraintLayout.LayoutParams) layoutParams4) != null) {
                    layoutParams5.bottomToBottom = -1;
                    layoutParams10 = layoutParams5;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(midGroup7, layoutParams10);
            }
        } else {
            FrameLayout mPreIconContainer7 = this.LIZIZ.getMPreIconContainer();
            if (mPreIconContainer7 != null) {
                FrameLayout mPreIconContainer8 = this.LIZIZ.getMPreIconContainer();
                if (mPreIconContainer8 != null && (layoutParams3 = mPreIconContainer8.getLayoutParams()) != null) {
                    layoutParams3.height = C915890Zpg.LIZIZ(28);
                    layoutParams3.width = C915890Zpg.LIZIZ(28);
                } else {
                    layoutParams3 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(mPreIconContainer7, layoutParams3);
            }
            ViewGroup midGroup9 = this.LIZIZ.getMidGroup();
            if (midGroup9 != null) {
                ViewGroup midGroup10 = this.LIZIZ.getMidGroup();
                if (midGroup10 != null) {
                    layoutParams = midGroup10.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams) != null) {
                    layoutParams2.bottomToBottom = 0;
                    layoutParams10 = layoutParams2;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(midGroup9, layoutParams10);
            }
        }
        lightenImageRequestBuilderLoad.display();
    }

    public final void LIZJ(boolean z, boolean z2, final ExtendViewFlipper extendViewFlipper) {
        int measuredHeight;
        int[] iArr;
        float[] fArr;
        int[] iArr2;
        int iLIZ = (int) C915890Zpg.LIZ(28.0f);
        ViewGroup bottomGroup = this.LIZIZ.getBottomGroup();
        int i = 0;
        if (bottomGroup != null) {
            measuredHeight = bottomGroup.getMeasuredHeight();
        } else {
            measuredHeight = 0;
        }
        int i2 = (iLIZ - measuredHeight) / 2;
        if (z) {
            iArr = new int[]{i2, 0};
            fArr = new float[]{0.0f, 1.0f};
            iArr2 = new int[]{C915890Zpg.LIZIZ(28), C915890Zpg.LIZIZ(38)};
        } else {
            iArr = new int[]{0, i2};
            fArr = new float[]{1.0f, 0.0f};
            iArr2 = new int[]{C915890Zpg.LIZIZ(38), C915890Zpg.LIZIZ(28)};
        }
        if (z != z2) {
            this.LIZIZ.setVisibility(0);
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(Arrays.copyOf(iArr, iArr.length));
            valueAnimatorOfInt.setDuration(200L);
            valueAnimatorOfInt.addUpdateListener(new AUListenerS207S0100000_22(this, 16));
            valueAnimatorOfInt.start();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(Arrays.copyOf(fArr, fArr.length));
            valueAnimatorOfFloat.setDuration(200L);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS207S0100000_22(this, 17));
            valueAnimatorOfFloat.start();
            ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(Arrays.copyOf(iArr2, iArr2.length));
            FrameLayout mPreIconContainer = this.LIZIZ.getMPreIconContainer();
            if (mPreIconContainer != null) {
                mPreIconContainer.setVisibility(0);
            }
            valueAnimatorOfInt2.setDuration(200L);
            valueAnimatorOfInt2.addUpdateListener(new AUListenerS207S0100000_22(this, 18));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt2, new AnimatorListenerAdapter() { // from class: X.0a2u
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    extendViewFlipper.showNext();
                }
            });
            valueAnimatorOfInt2.start();
            return;
        }
        FrameLayout mPreIconContainer2 = this.LIZIZ.getMPreIconContainer();
        if (mPreIconContainer2 != null) {
            if (z) {
                i = 4;
            }
            mPreIconContainer2.setVisibility(i);
        }
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(Arrays.copyOf(fArr, fArr.length));
        valueAnimatorOfFloat2.setDuration(200L);
        if (!z) {
            valueAnimatorOfFloat2.setStartDelay(50L);
        }
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.0a16
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LIZIZ.setVisibility(0);
            }
        });
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS207S0100000_22(this, 19));
        valueAnimatorOfFloat2.start();
    }

    @Override // X.InterfaceC922920a11
    public final void LIZIZ(PreviewExtendArea previewExtendArea, PreviewExtendArea previewExtendArea2, boolean z, ExtendViewFlipper flipperView) throws Resources.NotFoundException {
        Animation animationLoadAnimation;
        AlphaAnimation alphaAnimation;
        Intrinsics.checkNotNullParameter(flipperView, "flipperView");
        C1EWD.LIZJ(4, "ExtendAreaWidget_UIStyle1", String.valueOf(z));
        flipperView.setInAnimation(null);
        flipperView.setOutAnimation(null);
        InterfaceC922920a11.LIZ.getClass();
        if (C922930a12.LIZ(previewExtendArea) && C922930a12.LIZ(previewExtendArea2)) {
            if (z) {
                animationLoadAnimation = AnimationUtils.loadAnimation(this.LIZIZ.getContext(), R.anim.__res_0x7f0101e6);
            } else {
                animationLoadAnimation = AnimationUtils.loadAnimation(this.LIZIZ.getContext(), R.anim.__res_0x7f0101e5);
            }
            if (z) {
                alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                alphaAnimation.setDuration(0L);
                alphaAnimation.setStartOffset(200L);
                alphaAnimation.setFillAfter(true);
            } else {
                alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                alphaAnimation.setDuration(0L);
                alphaAnimation.setFillAfter(true);
            }
            ViewGroup midGroup = this.LIZIZ.getMidGroup();
            if (midGroup != null) {
                midGroup.startAnimation(animationLoadAnimation);
            }
            ViewGroup bottomGroup = this.LIZIZ.getBottomGroup();
            if (bottomGroup != null) {
                bottomGroup.startAnimation(animationLoadAnimation);
            }
            FrameLayout mPreIconContainer = this.LIZIZ.getMPreIconContainer();
            if (mPreIconContainer != null) {
                mPreIconContainer.startAnimation(alphaAnimation);
            }
            if (!z) {
                TimonTransmit.android_view_View_postDelayed(this.LIZIZ, new Runnable() { // from class: X.0a15
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        FrameLayout mPreIconContainer2 = this.a.LIZIZ.getMPreIconContainer();
                        if (mPreIconContainer2 != null) {
                            mPreIconContainer2.clearAnimation();
                        }
                    }
                }, 200L);
                return;
            }
            flipperView.setInAnimation(this.LIZJ);
            flipperView.setOutAnimation(this.LIZJ);
            flipperView.showNext();
            return;
        }
        if (!C922930a12.LIZ(previewExtendArea) && !C922930a12.LIZ(previewExtendArea2)) {
            if (!z) {
                return;
            }
            flipperView.showNext();
        } else if (!C922930a12.LIZ(previewExtendArea)) {
            LIZJ(true, z, flipperView);
        } else {
            LIZJ(false, z, flipperView);
        }
    }
}
