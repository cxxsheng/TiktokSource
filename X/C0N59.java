package X;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N59, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N59 extends FrameLayout {
    public final C2268708ny a;
    public final C2268708ny b;
    public final SimpleDraweeView c;
    public final AppCompatTextView d;
    public AnimatorSet e;
    public AnimatorSet f;
    public AnimatorSet g;

    public final SimpleDraweeView getAvatarSdView() {
        return this.c;
    }

    public final AppCompatTextView getTagView() {
        return this.d;
    }

    public final void LIZIZ() {
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2;
        AnimatorSet animatorSet3 = null;
        if (this.e == null) {
            Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(getContext(), R.animator.__res_0x7f02003b);
            if (animatorLoadAnimator instanceof AnimatorSet) {
                animatorSet2 = (AnimatorSet) animatorLoadAnimator;
            } else {
                animatorSet2 = null;
            }
            this.e = animatorSet2;
            if (animatorSet2 != null) {
                animatorSet2.setTarget(this.a);
            }
        }
        if (this.f == null) {
            Animator animatorLoadAnimator2 = AnimatorInflater.loadAnimator(getContext(), R.animator.__res_0x7f02003c);
            if (animatorLoadAnimator2 instanceof AnimatorSet) {
                animatorSet = (AnimatorSet) animatorLoadAnimator2;
            } else {
                animatorSet = null;
            }
            this.f = animatorSet;
            if (animatorSet != null) {
                animatorSet.setTarget(this.b);
            }
        }
        if (this.g == null) {
            Animator animatorLoadAnimator3 = AnimatorInflater.loadAnimator(getContext(), R.animator.__res_0x7f02003a);
            if (animatorLoadAnimator3 instanceof AnimatorSet) {
                animatorSet3 = (AnimatorSet) animatorLoadAnimator3;
            }
            this.g = animatorSet3;
            if (animatorSet3 != null) {
                animatorSet3.setTarget(this.c);
            }
        }
        LIZJ(this.f);
        LIZJ(this.e);
        LIZJ(this.g);
    }

    public static void LIZ(AnimatorSet animatorSet) {
        if (animatorSet == null) {
            return;
        }
        boolean zIsStarted = animatorSet.isStarted();
        boolean zIsPaused = animatorSet.isPaused();
        if (zIsStarted && !zIsPaused) {
            animatorSet.pause();
        }
    }

    public static void LIZJ(AnimatorSet animatorSet) {
        if (animatorSet == null) {
            return;
        }
        boolean zIsStarted = animatorSet.isStarted();
        boolean zIsPaused = animatorSet.isPaused();
        if (zIsStarted) {
            if (zIsPaused) {
                animatorSet.resume();
                return;
            }
            return;
        }
        animatorSet.start();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.hea1.cha1.ite3.ChannelItemLive", "com_bytedance_android_shopping_mall_homepage_card_headercard_channel_itemview_ChannelItemLive_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0N59(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
        Context context2 = getContext();
        eCDensityUtil.getClass();
        int iLIZJ = ECDensityUtil.LIZJ(54, context2, true);
        int iLIZJ2 = ECDensityUtil.LIZJ(46, getContext(), true);
        C2268708ny c2268708ny = new C2268708ny(context);
        c2268708ny.setStrokeWidth(ECDensityUtil.LIZJ(1, getContext(), true));
        c2268708ny.setStartColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0619ea));
        c2268708ny.setEndColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0619d3));
        this.a = c2268708ny;
        C2268708ny c2268708ny2 = new C2268708ny(context);
        c2268708ny2.setStrokeWidth(ECDensityUtil.LIZJ(2, getContext(), true));
        c2268708ny2.setStartColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0619ea));
        c2268708ny2.setEndColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0619d3));
        this.b = c2268708ny2;
        SimpleDraweeView simpleDraweeView = new SimpleDraweeView(context);
        GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilderNewInstance = GenericDraweeHierarchyBuilder.newInstance(context.getResources());
        RoundingParams roundingParams = new RoundingParams();
        roundingParams.setRoundAsCircle(true);
        genericDraweeHierarchyBuilderNewInstance.setRoundingParams(roundingParams);
        simpleDraweeView.setHierarchy(genericDraweeHierarchyBuilderNewInstance.build());
        this.c = simpleDraweeView;
        AppCompatTextView appCompatTextView = new AppCompatTextView(context);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColors(new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0619ec), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0619e9)});
        gradientDrawable.setGradientType(0);
        gradientDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
        gradientDrawable.setCornerRadius(ECDensityUtil.LIZJ(100, getContext(), true));
        gradientDrawable.setStroke(ECDensityUtil.LIZJ(1, getContext(), true), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0619ed));
        appCompatTextView.setBackground(gradientDrawable);
        appCompatTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0619ed));
        ViewCompat.setPaddingRelative(appCompatTextView, ECDensityUtil.LIZJ(5, getContext(), true), ECDensityUtil.LIZJ(1, getContext(), true), ECDensityUtil.LIZJ(5, getContext(), true), 0);
        appCompatTextView.setSingleLine();
        appCompatTextView.setTextSize(0, ECDensityUtil.LIZJ(10, getContext(), true));
        C0N3M.LIZLLL(appCompatTextView);
        appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
        this.d = appCompatTextView;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        addView(c2268708ny, layoutParams);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(iLIZJ, iLIZJ);
        layoutParams2.gravity = 17;
        addView(c2268708ny2, layoutParams2);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(iLIZJ2, iLIZJ2);
        layoutParams3.gravity = 17;
        addView(simpleDraweeView, layoutParams3);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, ECDensityUtil.LIZJ(16, getContext(), true));
        layoutParams4.gravity = 81;
        addView(appCompatTextView, layoutParams4);
    }
}
