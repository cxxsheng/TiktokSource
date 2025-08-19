package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.gestureguide.DuxGuestureGuideLottieAnimationView;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.control.speed.util.LongPressLockSpeedHelper;
import com.ss.android.ugc.aweme.control.speed.util.LongPressSpeedSupportType;
import com.ss.android.ugc.aweme.control.speed.util.PinchLongPressHotAreaOptHelper;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.pinch.experiment.PinchLargeFontExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.LineProgressBar;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.pinch.ui.PinchRippleContainer;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import com.xiaomi.camera.sdk.BuildConfig;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.0tR1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1669400tR1 extends FrameLayout {
    public static final /* synthetic */ int N = 0;
    public final Lazy A;
    public C841580Wt7 B;
    public ObjectAnimator C;
    public ObjectAnimator D;
    public Aweme E;
    public String F;
    public boolean G;
    public boolean H;
    public final float I;

    /* renamed from: J, reason: collision with root package name */
    public final float f3608J;
    public final float K;
    public final float L;
    public final Lazy M;
    public final String a;
    public final View b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f3609m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f3610t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public boolean z;

    public final int getShowingGuideType() {
        return 0;
    }

    public final String getMode() {
        return this.a;
    }

    public final View getBottomLayout() {
        return getMBottomLayout();
    }

    private final View getMBottomContent() {
        return (View) this.h.getValue();
    }

    private final View getMBottomLayout() {
        Object value = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    private final PinchRippleContainer getMLeftRipple() {
        Object value = this.f3609m.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (PinchRippleContainer) value;
    }

    private final View getMLockBottomContent() {
        Object value = this.u.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    private final DuxGuestureGuideLottieAnimationView getMLockGuideLottie() {
        Object value = this.p.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxGuestureGuideLottieAnimationView) value;
    }

    private final LinearLayout getMLockSpeedGuideLayout() {
        Object value = this.o.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LinearLayout) value;
    }

    private final View getMLockSpeedGuideShadow() {
        Object value = this.r.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    private final TextView getMLockSpeedGuideText() {
        Object value = this.q.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final DuxImageView getMLockSpeedIcon() {
        Object value = this.v.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxImageView) value;
    }

    private final LottieAnimationView getMLockSpeedLottie() {
        Object value = this.w.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LottieAnimationView) value;
    }

    private final TextView getMLockSpeedText() {
        Object value = this.x.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final PinchRippleContainer getMRightRipple() {
        Object value = this.n.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (PinchRippleContainer) value;
    }

    private final TextView getMSpeedNumView() {
        return (TextView) this.i.getValue();
    }

    private final TextView getMSpeedText() {
        Object value = this.j.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final DuxTextView getMSubtitleTv() {
        Object value = this.y.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxTextView) value;
    }

    private final View getMTopToastLayout() {
        return (View) this.d.getValue();
    }

    private final LottieAnimationView getMTopToastLottie() {
        return (LottieAnimationView) this.e.getValue();
    }

    private final View getMTopToastRoot() {
        return (View) this.c.getValue();
    }

    private final TextView getMTopToastText() {
        return (TextView) this.f.getValue();
    }

    private final DuxGuestureGuideLottieAnimationView getPinchLongPressGuideLottie() {
        Object value = this.f3610t.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxGuestureGuideLottieAnimationView) value;
    }

    private final View getPinchLongPressSpeedGuideLayout() {
        Object value = this.s.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    private final boolean getSupportFastSpeed() {
        if (LongPressSpeedSupportType.LIZ(this.E, this.F) == LongPressSpeedSupportType.Type.NORMAL) {
            return true;
        }
        return false;
    }

    private final boolean getTopToastStyle() {
        return ((Boolean) this.M.getValue()).booleanValue();
    }

    public final LineProgressBar getLoadingProgressBar() {
        Object value = this.A.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LineProgressBar) value;
    }

    public final View getMNextTriangle() {
        Object value = this.l.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final View getMPreTriangle() {
        Object value = this.k.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    private final CharSequence getNotSupportSpeedHint() {
        InterfaceC1669460tR7 speedService = FeedPinchService.INSTANCE.getSpeedService();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return speedService.LJIIZILJ(context, this.E, this.G);
    }

    public final void LJFF() {
        PinchLongPressHotAreaOptHelper.LJFF = false;
        getPinchLongPressGuideLottie().pauseAnimation();
        getPinchLongPressSpeedGuideLayout().setVisibility(8);
        if (!C1669350tQw.LIZ) {
            setVisibility(8);
            this.H = false;
            LIZLLL();
        }
    }

    public final void LJIIIZ() {
        getPinchLongPressSpeedGuideLayout().setVisibility(0);
        getPinchLongPressGuideLottie().playAnimation();
        getPinchLongPressGuideLottie().addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.0tQt
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LJFF();
                if (!C1669350tQw.LIZ) {
                    this.a.setVisibility(8);
                    C1669400tR1 c1669400tR1 = this.a;
                    c1669400tR1.H = false;
                    c1669400tR1.LIZLLL();
                }
            }
        });
    }

    public final void LIZ() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getMNextTriangle(), "alpha", 1.0f, 0.5f, 0.2f);
        this.D = objectAnimatorOfFloat;
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setDuration(800L);
        }
        ObjectAnimator objectAnimator = this.D;
        if (objectAnimator != null) {
            objectAnimator.setRepeatCount(-1);
        }
        ObjectAnimator objectAnimator2 = this.D;
        if (objectAnimator2 != null) {
            objectAnimator2.setRepeatMode(2);
        }
        ObjectAnimator objectAnimator3 = this.D;
        if (objectAnimator3 != null) {
            objectAnimator3.start();
        }
    }

    public final void LIZIZ() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getMNextTriangle(), "alpha", 0.5f, 0.2f);
        objectAnimatorOfFloat.setDuration(400L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0tR6
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (this.a.getMNextTriangle().getVisibility() == 8) {
                    return;
                }
                C1669400tR1 c1669400tR1 = this.a;
                c1669400tR1.C = ObjectAnimator.ofFloat(c1669400tR1.getMPreTriangle(), "alpha", 0.2f, 0.5f, 1.0f);
                ObjectAnimator objectAnimator = this.a.C;
                if (objectAnimator != null) {
                    objectAnimator.setDuration(800L);
                }
                ObjectAnimator objectAnimator2 = this.a.C;
                if (objectAnimator2 != null) {
                    objectAnimator2.setRepeatCount(-1);
                }
                ObjectAnimator objectAnimator3 = this.a.C;
                if (objectAnimator3 != null) {
                    objectAnimator3.setRepeatMode(2);
                }
                ObjectAnimator objectAnimator4 = this.a.C;
                if (objectAnimator4 != null) {
                    objectAnimator4.start();
                }
            }
        });
        objectAnimatorOfFloat.start();
    }

    public final void LIZLLL() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        View mNextTriangle = getMNextTriangle();
        if (mNextTriangle != null) {
            mNextTriangle.clearAnimation();
        }
        View mNextTriangle2 = getMNextTriangle();
        if (mNextTriangle2 != null && (viewPropertyAnimatorAnimate2 = mNextTriangle2.animate()) != null) {
            viewPropertyAnimatorAnimate2.cancel();
        }
        ObjectAnimator objectAnimator = this.D;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        View mPreTriangle = getMPreTriangle();
        if (mPreTriangle != null) {
            mPreTriangle.clearAnimation();
        }
        View mPreTriangle2 = getMPreTriangle();
        if (mPreTriangle2 != null && (viewPropertyAnimatorAnimate = mPreTriangle2.animate()) != null) {
            viewPropertyAnimatorAnimate.cancel();
        }
        ObjectAnimator objectAnimator2 = this.C;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        getMLockGuideLottie().clearAnimation();
        getMLockSpeedLottie().clearAnimation();
        animate().cancel();
        clearAnimation();
    }

    public final void LJIIIIZZ() throws Resources.NotFoundException {
        String string;
        getMLockSpeedGuideLayout().setVisibility(0);
        TextView mLockSpeedGuideText = getMLockSpeedGuideText();
        int i = C1669440tR5.LIZ[FeedPinchService.INSTANCE.getSpeedService().LJIIL().ordinal()];
        if (i != 1) {
            if (i == 2) {
                string = getResources().getString(R.string.__res_0x7f112ed7);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            string = getResources().getString(R.string.__res_0x7f112ed8);
        }
        mLockSpeedGuideText.setText(string);
        getMLockGuideLottie().playAnimation();
        getMLockGuideLottie().addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.0tR9
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LJ(true);
            }
        });
    }

    private final void setTriangleVisible(boolean z) {
        ViewExtentionKt.LIZIZ(getMPreTriangle(), z);
        ViewExtentionKt.LIZIZ(getMNextTriangle(), z);
    }

    private final void setSpeedViewVisible(boolean z) {
        if (z) {
            TextView mSpeedNumView = getMSpeedNumView();
            if (mSpeedNumView != null) {
                mSpeedNumView.setVisibility(0);
                return;
            }
            return;
        }
        TextView mSpeedNumView2 = getMSpeedNumView();
        if (mSpeedNumView2 == null) {
            return;
        }
        mSpeedNumView2.setVisibility(8);
    }

    public final void LJ(boolean z) {
        Lazy<Keva> lazy = LongPressLockSpeedHelper.LJIIIIZZ;
        LongPressLockSpeedHelper.LJIIIZ = false;
        getMLockGuideLottie().pauseAnimation();
        getMLockSpeedGuideLayout().setVisibility(8);
        if (z) {
            getMLockSpeedGuideShadow().setVisibility(8);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 8) {
            Lazy<Keva> lazy = PinchLongPressHotAreaOptHelper.LJ;
            if (PinchLongPressHotAreaOptHelper.LJFF) {
                LJFF();
            }
        }
    }

    private final void setLockBottomContentVisible(boolean z) {
        if (getTopToastStyle()) {
            return;
        }
        if (z) {
            getMLockBottomContent().setVisibility(0);
            View mBottomContent = getMBottomContent();
            if (mBottomContent != null) {
                mBottomContent.setVisibility(8);
                return;
            }
            return;
        }
        getMLockBottomContent().setVisibility(8);
        View mBottomContent2 = getMBottomContent();
        if (mBottomContent2 == null) {
            return;
        }
        mBottomContent2.setVisibility(0);
    }

    public final void LJI(String str) {
        LottieAnimationView mTopToastLottie = getMTopToastLottie();
        if (mTopToastLottie != null) {
            mTopToastLottie.setVisibility(0);
            Object tag = mTopToastLottie.getTag(R.id.em8);
            if (!(tag instanceof String)) {
                tag = null;
            }
            if (mTopToastLottie.getComposition() == null || !Intrinsics.areEqual(tag, str)) {
                mTopToastLottie.setAnimation(str);
                mTopToastLottie.setTag(R.id.em8, str);
            }
            mTopToastLottie.playAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZIZ(true, motionEvent, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.con7.spe13.ui.LongPressSpeedView", "com_ss_android_ugc_aweme_control_speed_ui_LongPressSpeedView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.con7.spe13.ui.LongPressSpeedView", "com_ss_android_ugc_aweme_control_speed_ui_LongPressSpeedView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setTopToastStartDrawable(int i) {
        if (i == -1) {
            View mTopToastLayout = getMTopToastLayout();
            if (mTopToastLayout != null) {
                C299240BhP.LJFF(mTopToastLayout, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E6393B44")), Float.valueOf(TypedValue.applyDimension(1, 56, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            TextView mTopToastText = getMTopToastText();
            if (mTopToastText != null) {
                mTopToastText.setTextColor(-1);
            }
            TextView mTopToastText2 = getMTopToastText();
            if (mTopToastText2 != null) {
                mTopToastText2.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                return;
            }
            return;
        }
        View mTopToastLayout2 = getMTopToastLayout();
        if (mTopToastLayout2 != null) {
            C299240BhP.LJFF(mTopToastLayout2, -1, Float.valueOf(TypedValue.applyDimension(1, 56, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        TextView mTopToastText3 = getMTopToastText();
        if (mTopToastText3 != null) {
            mTopToastText3.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        }
        TextView mTopToastText4 = getMTopToastText();
        if (mTopToastText4 == null) {
            return;
        }
        mTopToastText4.setCompoundDrawablesRelativeWithIntrinsicBounds(ContextCompat.getDrawable(getContext(), i), (Drawable) null, (Drawable) null, (Drawable) null);
    }

    private final void setTopToastVisibility(boolean z) {
        Toast toast;
        if (z) {
            View mTopToastRoot = getMTopToastRoot();
            if (mTopToastRoot != null) {
                mTopToastRoot.setVisibility(0);
            }
            getMBottomLayout().setVisibility(8);
            View mBottomContent = getMBottomContent();
            if (mBottomContent != null) {
                mBottomContent.setVisibility(8);
            }
            WeakReference<Toast> weakReference = DuxToast.lastShownToast;
            if (weakReference != null && (toast = weakReference.get()) != null) {
                toast.cancel();
                return;
            }
            return;
        }
        View mTopToastRoot2 = getMTopToastRoot();
        if (mTopToastRoot2 != null) {
            mTopToastRoot2.setVisibility(8);
        }
        getMBottomLayout().setVisibility(0);
        View mBottomContent2 = getMBottomContent();
        if (mBottomContent2 == null) {
            return;
        }
        mBottomContent2.setVisibility(0);
    }

    public final void LJIIJJI(float f) {
        Object objValueOf;
        if (f % 1 == 0.0f) {
            objValueOf = Integer.valueOf((int) f);
        } else {
            objValueOf = Float.valueOf(f);
        }
        TextView mSpeedNumView = getMSpeedNumView();
        if (mSpeedNumView != null) {
            String str = String.format("%sx ", Arrays.copyOf(new Object[]{objValueOf}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            mSpeedNumView.setText(str);
        }
        if (C1669500tRB.LIZJ(this.E, this.F)) {
            if (f > 1.0f) {
                getMSpeedText().setText(getResources().getString(R.string.__res_0x7f112e17));
            } else {
                getMSpeedText().setText(getResources().getString(R.string.__res_0x7f112e16));
            }
        }
    }

    public final void LJIIJ(boolean z) throws Resources.NotFoundException {
        String string;
        String string2;
        String string3;
        String string4;
        if (!this.z) {
            if (!z) {
                if (getTopToastStyle()) {
                    if (getSupportFastSpeed()) {
                        LJI("common_feed_long_press_speed_top_arrow_up.json");
                        setTopToastStartDrawable(-1);
                        TextView mTopToastText = getMTopToastText();
                        if (mTopToastText != null) {
                            int i = C1669440tR5.LIZ[FeedPinchService.INSTANCE.getSpeedService().LJIIL().ordinal()];
                            if (i != 1) {
                                if (i == 2) {
                                    string4 = getResources().getString(R.string.__res_0x7f112e13);
                                } else {
                                    throw new NoWhenBranchMatchedException();
                                }
                            } else {
                                string4 = getResources().getString(R.string.__res_0x7f112e14);
                            }
                            mTopToastText.setText(string4);
                            return;
                        }
                        return;
                    }
                    return;
                }
                getMLockSpeedIcon().setVisibility(8);
                getMLockSpeedLottie().setVisibility(0);
                getMLockSpeedLottie().playAnimation();
                TextView mLockSpeedText = getMLockSpeedText();
                int i2 = C1669440tR5.LIZ[FeedPinchService.INSTANCE.getSpeedService().LJIIL().ordinal()];
                if (i2 != 1) {
                    if (i2 == 2) {
                        string3 = getResources().getString(R.string.__res_0x7f112e13);
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    string3 = getResources().getString(R.string.__res_0x7f112e14);
                }
                mLockSpeedText.setText(string3);
                return;
            }
            if (getTopToastStyle()) {
                if (!getSupportFastSpeed()) {
                    return;
                }
                LottieAnimationView mTopToastLottie = getMTopToastLottie();
                if (mTopToastLottie != null) {
                    mTopToastLottie.pauseAnimation();
                }
                LottieAnimationView mTopToastLottie2 = getMTopToastLottie();
                if (mTopToastLottie2 != null) {
                    mTopToastLottie2.setVisibility(8);
                }
                setTopToastStartDrawable(R.drawable.__res_0x7f082c68);
                TextView mTopToastText2 = getMTopToastText();
                if (mTopToastText2 == null) {
                    return;
                }
                mTopToastText2.setText(getResources().getString(R.string.__res_0x7f112e12));
                return;
            }
            getMLockSpeedIcon().setVisibility(0);
            getMLockSpeedLottie().pauseAnimation();
            getMLockSpeedLottie().setVisibility(8);
            getMLockSpeedText().setText(getResources().getString(R.string.__res_0x7f112e12));
            return;
        }
        if (!z) {
            if (getTopToastStyle()) {
                if (!getSupportFastSpeed()) {
                    return;
                }
                LJI("common_feed_long_press_speed_top_arrow_up.json");
                setTopToastStartDrawable(-1);
                TextView mTopToastText3 = getMTopToastText();
                if (mTopToastText3 == null) {
                    return;
                }
                int i3 = C1669440tR5.LIZ[FeedPinchService.INSTANCE.getSpeedService().LJIIL().ordinal()];
                if (i3 != 1) {
                    if (i3 == 2) {
                        string2 = getResources().getString(R.string.__res_0x7f112e1a);
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    string2 = getResources().getString(R.string.__res_0x7f112e1b);
                }
                mTopToastText3.setText(string2);
                return;
            }
            getMLockSpeedIcon().setVisibility(8);
            getMLockSpeedLottie().setVisibility(0);
            getMLockSpeedLottie().playAnimation();
            TextView mLockSpeedText2 = getMLockSpeedText();
            int i4 = C1669440tR5.LIZ[FeedPinchService.INSTANCE.getSpeedService().LJIIL().ordinal()];
            if (i4 != 1) {
                if (i4 == 2) {
                    string = getResources().getString(R.string.__res_0x7f112e1a);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                string = getResources().getString(R.string.__res_0x7f112e1b);
            }
            mLockSpeedText2.setText(string);
            return;
        }
        if (getTopToastStyle()) {
            if (!getSupportFastSpeed()) {
                return;
            }
            LottieAnimationView mTopToastLottie3 = getMTopToastLottie();
            if (mTopToastLottie3 != null) {
                mTopToastLottie3.pauseAnimation();
            }
            LottieAnimationView mTopToastLottie4 = getMTopToastLottie();
            if (mTopToastLottie4 != null) {
                mTopToastLottie4.setVisibility(8);
            }
            setTopToastStartDrawable(R.drawable.__res_0x7f082e2d);
            TextView mTopToastText4 = getMTopToastText();
            if (mTopToastText4 == null) {
                return;
            }
            mTopToastText4.setText(getResources().getString(R.string.__res_0x7f112e19));
            return;
        }
        getMLockSpeedIcon().setVisibility(0);
        getMLockSpeedLottie().playAnimation();
        getMLockSpeedLottie().setVisibility(8);
        getMLockSpeedText().setText(getResources().getString(R.string.__res_0x7f112e19));
    }

    public final void LJIIL(long j, String str) {
        if (TextUtils.isEmpty(str)) {
            getMSubtitleTv().setVisibility(8);
            return;
        }
        getMSubtitleTv().setVisibility(0);
        C841580Wt7 c841580Wt7 = this.B;
        if (c841580Wt7 == null) {
            return;
        }
        Intrinsics.checkNotNull(str);
        c841580Wt7.LIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 254, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), j, str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1669400tR1(Context context, String mode) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.a = mode;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d10c0, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.b = viewInflate;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 222));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 220));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 221));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 223));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 204));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 203));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 217));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 218));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 215));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 214));
        this.f3609m = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 205));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 216));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 208));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 207));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 210));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 209));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 225));
        this.f3610t = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 224));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 206));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 211));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 212));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 213));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 219));
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 202));
        this.I = ABManager.getInstance().getIntValue(true, "feed_long_press_hot_area_opt", 31744, 0);
        this.f3608J = 44.0f;
        this.K = ABManager.getInstance().getFloatValue(true, "feed_long_press_hot_area_opt_cm", 31744, 0.0f);
        this.L = 0.69f;
        this.M = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(440));
    }

    public final void LIZJ(final View view, final float f, final float f2, boolean z) {
        float f3;
        view.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        float[] fArr = new float[2];
        float f4 = 0.0f;
        if (z) {
            f3 = 0.0f;
        } else {
            f3 = 1.0f;
        }
        fArr[0] = f3;
        if (z) {
            f4 = 1.0f;
        }
        fArr[1] = f4;
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, "alpha", fArr), ObjectAnimator.ofFloat(view, "translationX", f, f2));
        animatorSet.setDuration(600L);
        animatorSet.setInterpolator(new InterpolatorC836940Wld(9));
        if (z) {
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0tR8
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.LIZJ(view, f2, f, false);
                }
            });
        }
        animatorSet.start();
    }

    public static void LJII(C1669400tR1 c1669400tR1, String str, Aweme aweme, boolean z, C1658270t94 mockPinchParams) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        float screenWidth;
        boolean z2;
        FragmentActivity fragmentActivity;
        C0XZ2 value;
        View mTopToastRoot;
        FontMode fontMode;
        Intrinsics.checkNotNullParameter(mockPinchParams, "mockPinchParams");
        c1669400tR1.F = str;
        c1669400tR1.E = aweme;
        c1669400tR1.G = z;
        ViewGroup.LayoutParams layoutParams = c1669400tR1.getMLeftRipple().getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        ViewGroup.LayoutParams layoutParams2 = c1669400tR1.getMRightRipple().getLayoutParams();
        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
        } else {
            marginLayoutParams2 = null;
        }
        ViewGroup.LayoutParams layoutParams3 = c1669400tR1.getMBottomLayout().getLayoutParams();
        Context context = c1669400tR1.getContext();
        int i = C14HE.LJIIL;
        C14HE c14he = C920003bv.LIZ;
        Context context2 = c1669400tR1.getContext();
        c14he.getClass();
        int iDip2Px = (int) UIUtils.dip2Px(context, C14HE.LJIIJ(context2));
        if (c14he.LJIIIIZZ) {
            if (marginLayoutParams != null) {
                marginLayoutParams.bottomMargin = iDip2Px;
            }
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.bottomMargin = iDip2Px;
            }
            layoutParams3.height = iDip2Px;
            c1669400tR1.getMBottomLayout().setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c1669400tR1.getResources(), R.color.__res_0x7f0603d9));
            View mBottomContent = c1669400tR1.getMBottomContent();
            if (mBottomContent != null) {
                mBottomContent.setBackground(null);
            }
        } else {
            if (marginLayoutParams != null) {
                marginLayoutParams.bottomMargin = 0;
            }
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.bottomMargin = 0;
            }
            layoutParams3.height = iDip2Px;
            c1669400tR1.getMBottomLayout().setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c1669400tR1.getResources(), R.color.transparent));
            View mBottomContent2 = c1669400tR1.getMBottomContent();
            if (mBottomContent2 != null) {
                mBottomContent2.setBackgroundResource(R.drawable.__res_0x7f081e59);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1669400tR1.getMLeftRipple(), marginLayoutParams);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1669400tR1.getMRightRipple(), marginLayoutParams2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1669400tR1.getMBottomLayout(), layoutParams3);
        c1669400tR1.LIZLLL();
        float fontScale = 1.0f;
        c1669400tR1.setAlpha(1.0f);
        c1669400tR1.setVisibility(0);
        c1669400tR1.getMPreTriangle().setAlpha(0.0f);
        c1669400tR1.getMNextTriangle().setAlpha(0.0f);
        c1669400tR1.getMLeftRipple().setAlpha(0.0f);
        c1669400tR1.getMRightRipple().setAlpha(0.0f);
        if (C1669430tR4.LIZJ()) {
            screenWidth = 150.0f;
        } else if (c1669400tR1.K > 0.0f) {
            if (ScreenUtils.getScreenWidth(c1669400tR1.getContext()) <= 320) {
                screenWidth = C1669430tR4.LIZ(c1669400tR1.L, c1669400tR1.getContext());
            } else {
                screenWidth = C1669430tR4.LIZ(c1669400tR1.K, c1669400tR1.getContext());
            }
        } else if (c1669400tR1.I > 0.0f) {
            if (ScreenUtils.getScreenWidth(c1669400tR1.getContext()) <= 320) {
                screenWidth = UIUtils.dip2Px(c1669400tR1.getContext(), c1669400tR1.f3608J);
            } else {
                screenWidth = UIUtils.dip2Px(c1669400tR1.getContext(), c1669400tR1.I);
            }
        } else {
            screenWidth = ScreenUtils.getScreenWidth(c1669400tR1.getContext()) * 0.12f;
        }
        int i2 = (int) screenWidth;
        c1669400tR1.getMLeftRipple().getLayoutParams().width = i2;
        c1669400tR1.getMRightRipple().getLayoutParams().width = i2;
        c1669400tR1.getMLeftRipple().invalidate();
        c1669400tR1.getMRightRipple().invalidate();
        c1669400tR1.getMLockSpeedGuideLayout().setVisibility(8);
        c1669400tR1.getMLockSpeedGuideShadow().setVisibility(8);
        c1669400tR1.getPinchLongPressSpeedGuideLayout().setVisibility(8);
        if (c1669400tR1.getTopToastStyle()) {
            c1669400tR1.setTopToastVisibility(true);
        }
        int i3 = C1669440tR5.LIZIZ[LongPressSpeedSupportType.LIZ(c1669400tR1.E, c1669400tR1.F).ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 == 3) {
                    if (c1669400tR1.getTopToastStyle()) {
                        View mTopToastRoot2 = c1669400tR1.getMTopToastRoot();
                        if (mTopToastRoot2 != null) {
                            mTopToastRoot2.setVisibility(8);
                        }
                        DuxToast.showText(c1669400tR1.getContext(), c1669400tR1.getNotSupportSpeedHint(), 48, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), -1, 0);
                    } else {
                        c1669400tR1.getMSpeedText().setText(c1669400tR1.getNotSupportSpeedHint());
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else if (c1669400tR1.getTopToastStyle()) {
                c1669400tR1.LJI("common_feed_long_press_speed_double_triangle.json");
                TextView mTopToastText = c1669400tR1.getMTopToastText();
                if (mTopToastText != null) {
                    mTopToastText.setText(c1669400tR1.getResources().getString(R.string.__res_0x7f112e10));
                }
                c1669400tR1.setTopToastStartDrawable(-1);
            } else {
                c1669400tR1.getMSpeedText().setText(c1669400tR1.getResources().getString(R.string.__res_0x7f112e10));
            }
        } else if (c1669400tR1.getTopToastStyle()) {
            LottieAnimationView mTopToastLottie = c1669400tR1.getMTopToastLottie();
            if (mTopToastLottie != null) {
                mTopToastLottie.setVisibility(8);
            }
            c1669400tR1.setTopToastStartDrawable(-1);
            TextView mTopToastText2 = c1669400tR1.getMTopToastText();
            if (mTopToastText2 != null) {
                mTopToastText2.setText(c1669400tR1.getResources().getString(R.string.__res_0x7f112e17));
            }
        } else {
            c1669400tR1.getMSpeedText().setText(c1669400tR1.getResources().getString(R.string.__res_0x7f112e17));
        }
        if (PinchLargeFontExperiment.LIZ()) {
            c1669400tR1.getMSpeedText().setTextSize(17.0f);
            TextView mSpeedNumView = c1669400tR1.getMSpeedNumView();
            if (mSpeedNumView != null) {
                mSpeedNumView.setTextSize(17.0f);
            }
        }
        C1656390t62 c1656390t62 = (C1656390t62) LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(c1669400tR1, 201)).getValue();
        if (c1656390t62 != null) {
            z2 = c1656390t62.f;
        } else {
            z2 = false;
        }
        c1669400tR1.z = z2;
        c1669400tR1.LJIIJ(false);
        if (c1669400tR1.z) {
            c1669400tR1.getMLockSpeedIcon().setImageResource(R.drawable.__res_0x7f082e2d);
        } else {
            c1669400tR1.getMLockSpeedIcon().setImageResource(R.drawable.__res_0x7f082c68);
        }
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        if (iLargeFontModeServiceLIZ != null && (fontMode = iLargeFontModeServiceLIZ.getFontMode()) != null) {
            fontScale = fontMode.getFontScale();
        }
        c1669400tR1.getMSubtitleTv().setTextSize(0, Math.min(fontScale, 1.15f) * MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        c1669400tR1.getMSubtitleTv().setVisibility(8);
        c1669400tR1.B = new C841580Wt7(c1669400tR1.getMSubtitleTv());
        Keva keva = C785010Uk4.LIZ;
        if (keva.getInt("long_press_highlight_show_times", 0) < 3 && !c1669400tR1.H && !C1669410tR2.LIZIZ.LJIIIIZZ(c1669400tR1.getContext(), str)) {
            c1669400tR1.LIZJ(c1669400tR1.getMLeftRipple(), -10.0f, 0.0f, true);
            c1669400tR1.LIZJ(c1669400tR1.getMRightRipple(), 10.0f, 0.0f, true);
            keva.storeInt("long_press_highlight_show_times", keva.getInt("long_press_highlight_show_times", 0) + 1);
        }
        if (c1669400tR1.getTopToastStyle() && (mTopToastRoot = c1669400tR1.getMTopToastRoot()) != null) {
            C1214150hak.LJIIIIZZ(mTopToastRoot, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, BuildConfig.VERSION_CODE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        if (C1669500tRB.LIZ(c1669400tR1.E, c1669400tR1.F)) {
            c1669400tR1.setLockBottomContentVisible(true);
        } else {
            c1669400tR1.setLockBottomContentVisible(false);
            if (PhotosService.LIZIZ.LJJIJIIJIL(c1669400tR1.E)) {
                c1669400tR1.setSpeedViewVisible(false);
                c1669400tR1.setTriangleVisible(true);
                c1669400tR1.LIZIZ();
                c1669400tR1.LIZ();
            } else if (C1669500tRB.LIZJ(c1669400tR1.E, c1669400tR1.F)) {
                c1669400tR1.setSpeedViewVisible(true);
                c1669400tR1.setTriangleVisible(true);
                c1669400tR1.LIZIZ();
                c1669400tR1.LIZ();
            } else {
                c1669400tR1.setTriangleVisible(false);
                c1669400tR1.setSpeedViewVisible(false);
            }
        }
        IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
        if (iPadMultiScreenDelegate.LJIIJJI() && !iPadMultiScreenDelegate.LJJIFFI()) {
            Context context3 = c1669400tR1.getContext();
            if ((context3 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context3) != null) {
                if (iPadMultiScreenDelegate.isMultiSplitScreenOpen(fragmentActivity)) {
                    LiveData<C0XZ2> liveDataLJJI = iPadMultiScreenDelegate.LJJI(fragmentActivity);
                    if (liveDataLJJI != null && (value = liveDataLJJI.getValue()) != null) {
                        c1669400tR1.getMBottomLayout().setTranslationX((-value.LIZ) / 2.0f);
                    }
                } else {
                    c1669400tR1.getMBottomLayout().setTranslationX(0.0f);
                }
            }
        }
        c1669400tR1.H = true;
    }
}
