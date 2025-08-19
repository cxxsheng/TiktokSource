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

/* renamed from: X.0a2r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C924060a2r implements InterfaceC922920a11 {
    public final C922910a10 LIZIZ;
    public final TranslateAnimation LIZJ;

    public C924060a2r(C922910a10 itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LIZIZ = itemView;
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, 0.0f);
        translateAnimation.setDuration(500L);
        this.LIZJ = translateAnimation;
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
        if (previewExtendArea == null) {
            return;
        }
        ViewGroup bottomGroup = this.LIZIZ.getBottomGroup();
        if (bottomGroup != null) {
            bottomGroup.setAlpha(1.0f);
        }
        ViewGroup midGroup = this.LIZIZ.getMidGroup();
        ConstraintLayout.LayoutParams layoutParams8 = null;
        if (midGroup != null) {
            ViewGroup midGroup2 = this.LIZIZ.getMidGroup();
            if (midGroup2 != null) {
                layoutParams7 = midGroup2.getLayoutParams();
            } else {
                layoutParams7 = null;
            }
            Intrinsics.checkNotNull(layoutParams7, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams7;
            marginLayoutParams.topMargin = 0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(midGroup, marginLayoutParams);
        }
        SmartImageView preIcon = this.LIZIZ.getPreIcon();
        if (preIcon != null) {
            preIcon.setPadding(0, 0, 0, 0);
        }
        this.LIZIZ.clearAnimation();
        ViewGroup bottomGroup2 = this.LIZIZ.getBottomGroup();
        if (bottomGroup2 != null) {
            bottomGroup2.clearAnimation();
        }
        ViewGroup midGroup3 = this.LIZIZ.getMidGroup();
        if (midGroup3 != null) {
            midGroup3.clearAnimation();
        }
        FrameLayout mPreIconContainer = this.LIZIZ.getMPreIconContainer();
        if (mPreIconContainer != null) {
            mPreIconContainer.clearAnimation();
        }
        FrameLayout mPreIconContainer2 = this.LIZIZ.getMPreIconContainer();
        if (mPreIconContainer2 != null) {
            mPreIconContainer2.setBackground(null);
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
        FrameLayout mPreIconContainer3 = this.LIZIZ.getMPreIconContainer();
        if (mPreIconContainer3 != null) {
            mPreIconContainer3.setBackground(AppCompatResources.getDrawable(this.LIZIZ.getContext(), R.drawable.__res_0x7f084353));
        }
        InterfaceC922920a11.LIZ.getClass();
        if (C922930a12.LIZ(previewExtendArea)) {
            FrameLayout mPreIconContainer4 = this.LIZIZ.getMPreIconContainer();
            if (mPreIconContainer4 != null) {
                FrameLayout mPreIconContainer5 = this.LIZIZ.getMPreIconContainer();
                if (mPreIconContainer5 != null && (layoutParams6 = mPreIconContainer5.getLayoutParams()) != null) {
                    layoutParams6.height = C915890Zpg.LIZIZ(38);
                    layoutParams6.width = C915890Zpg.LIZIZ(38);
                } else {
                    layoutParams6 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(mPreIconContainer4, layoutParams6);
            }
            ViewGroup midGroup4 = this.LIZIZ.getMidGroup();
            if (midGroup4 != null) {
                ViewGroup midGroup5 = this.LIZIZ.getMidGroup();
                if (midGroup5 != null) {
                    layoutParams4 = midGroup5.getLayoutParams();
                } else {
                    layoutParams4 = null;
                }
                if ((layoutParams4 instanceof ConstraintLayout.LayoutParams) && (layoutParams5 = (ConstraintLayout.LayoutParams) layoutParams4) != null) {
                    layoutParams5.bottomToBottom = -1;
                    layoutParams8 = layoutParams5;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(midGroup4, layoutParams8);
            }
        } else {
            FrameLayout mPreIconContainer6 = this.LIZIZ.getMPreIconContainer();
            if (mPreIconContainer6 != null) {
                FrameLayout mPreIconContainer7 = this.LIZIZ.getMPreIconContainer();
                if (mPreIconContainer7 != null && (layoutParams3 = mPreIconContainer7.getLayoutParams()) != null) {
                    layoutParams3.height = C915890Zpg.LIZIZ(28);
                    layoutParams3.width = C915890Zpg.LIZIZ(28);
                } else {
                    layoutParams3 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(mPreIconContainer6, layoutParams3);
            }
            ViewGroup midGroup6 = this.LIZIZ.getMidGroup();
            if (midGroup6 != null) {
                ViewGroup midGroup7 = this.LIZIZ.getMidGroup();
                if (midGroup7 != null) {
                    layoutParams = midGroup7.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams) != null) {
                    layoutParams2.bottomToBottom = 0;
                    layoutParams8 = layoutParams2;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(midGroup6, layoutParams8);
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
        ViewGroup midGroup = this.LIZIZ.getMidGroup();
        if (midGroup != null) {
            measuredHeight = midGroup.getMeasuredHeight();
        } else {
            measuredHeight = 0;
        }
        int i = (iLIZ - measuredHeight) / 2;
        if (z) {
            iArr = new int[]{i, 0};
            fArr = new float[]{0.0f, 1.0f};
            iArr2 = new int[]{C915890Zpg.LIZIZ(28), C915890Zpg.LIZIZ(38)};
        } else {
            iArr = new int[]{0, i};
            fArr = new float[]{1.0f, 0.0f};
            iArr2 = new int[]{C915890Zpg.LIZIZ(38), C915890Zpg.LIZIZ(28)};
        }
        if (z != z2) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(Arrays.copyOf(iArr, iArr.length));
            valueAnimatorOfInt.setDuration(200L);
            valueAnimatorOfInt.addUpdateListener(new AUListenerS207S0100000_22(this, 13));
            valueAnimatorOfInt.start();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(Arrays.copyOf(fArr, fArr.length));
            valueAnimatorOfFloat.setDuration(150L);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS207S0100000_22(this, 14));
            valueAnimatorOfFloat.start();
            ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(Arrays.copyOf(iArr2, iArr2.length));
            valueAnimatorOfInt2.setDuration(200L);
            valueAnimatorOfInt2.addUpdateListener(new AUListenerS207S0100000_22(this, 15));
            if (!z) {
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt2, new AnimatorListenerAdapter() { // from class: X.0a2t
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        extendViewFlipper.showNext();
                    }
                });
            } else {
                extendViewFlipper.showNext();
            }
            valueAnimatorOfInt2.start();
            return;
        }
        if (z) {
            return;
        }
        this.LIZIZ.setVisibility(4);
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
                TimonTransmit.android_view_View_postDelayed(this.LIZIZ, new Runnable() { // from class: X.0a14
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
