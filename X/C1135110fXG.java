package X;

import Y.AUListenerS189S0100000_1;
import Y.AUListenerS210S0100000_25;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ug_common.fromat_text.FormatTextView;
import com.ss.android.ugc.aweme.ui.UIExtKt;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.0fXG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1135110fXG extends FrameLayout {
    public static final /* synthetic */ int F = 0;
    public TimeInterpolator A;
    public long B;
    public final Map<String, View> C;
    public boolean D;
    public float E;
    public boolean a;
    public ViewGroup b;
    public View c;
    public View d;
    public LinearLayout e;
    public FormatTextView f;
    public FormatTextView g;
    public ViewGroup h;
    public View i;
    public View j;
    public C1133130fU4 k;
    public Animator l;

    /* renamed from: m, reason: collision with root package name */
    public Animator f2952m;
    public final Set<InterfaceC1133320fUN> n;
    public final Set<InterfaceC1133320fUN> o;
    public final Set<InterfaceC1133320fUN> p;
    public final Set<InterfaceC1133320fUN> q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f2953t;
    public boolean u;
    public long v;
    public TimeInterpolator w;
    public long x;
    public long y;
    public long z;

    public final long getHideContentDuration() {
        return this.B;
    }

    public final long getHideExtendDuration() {
        return this.z;
    }

    public final TimeInterpolator getHideExtendTimeInterpolator() {
        return this.A;
    }

    public final float getPendantSizeScale() {
        return this.E;
    }

    public final long getShowContentDelay() {
        return this.y;
    }

    public final long getShowContentDuration() {
        return this.x;
    }

    public final long getShowExtendDuration() {
        return this.v;
    }

    public final TimeInterpolator getShowExtendTimeInterpolator() {
        return this.w;
    }

    public final FormatTextView getSubTitleView() {
        return this.g;
    }

    public final FormatTextView getTitleView() {
        return this.f;
    }

    public final int getPendantSizeDip() {
        return MathKt__MathJVMKt.roundToInt(this.E * 48.0d);
    }

    public final void LIZ() {
        Animator animator = this.l;
        if (animator != null) {
            animator.cancel();
        }
        Animator animator2 = this.f2952m;
        if (animator2 != null) {
            animator2.cancel();
        }
        this.l = null;
        this.f2952m = null;
    }

    public final int getFullExtendWidth() {
        int measuredWidth;
        LinearLayout linearLayout = this.e;
        if (linearLayout != null) {
            UIExtKt.LJ(linearLayout);
            measuredWidth = linearLayout.getMeasuredWidth();
        } else {
            measuredWidth = 0;
        }
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, getPendantSizeDip(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + this.s + measuredWidth + this.f2953t;
    }

    public final void setExtendOnRight(boolean z) {
        this.u = z;
    }

    public final void setHideContentDuration(long j) {
        this.B = j;
    }

    public final void setHideExtendDuration(long j) {
        this.z = j;
    }

    public final void setShowContentDelay(long j) {
        this.y = j;
    }

    public final void setShowContentDuration(long j) {
        this.x = j;
    }

    public final void setShowExtendDuration(long j) {
        this.v = j;
    }

    public final void setSubTitleView(FormatTextView formatTextView) {
        this.g = formatTextView;
    }

    public final void setTitleView(FormatTextView formatTextView) {
        this.f = formatTextView;
    }

    public final void setHideExtendTimeInterpolator(TimeInterpolator timeInterpolator) {
        Intrinsics.checkNotNullParameter(timeInterpolator, "<set-?>");
        this.A = timeInterpolator;
    }

    public final void setShowExtendTimeInterpolator(TimeInterpolator timeInterpolator) {
        Intrinsics.checkNotNullParameter(timeInterpolator, "<set-?>");
        this.w = timeInterpolator;
    }

    public final void setExtendWidth(int i) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup viewGroup = this.b;
        if (viewGroup != null && (layoutParams = viewGroup.getLayoutParams()) != null) {
            layoutParams.width = i;
            ViewGroup viewGroup2 = this.b;
            if (viewGroup2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, layoutParams);
            }
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ug_.ext4.PendantExtendView", "com_ss_android_ugc_aweme_ug_common_extend_PendantExtendView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setPendantSizeScale(float f) {
        if (f != this.E) {
            this.D = true;
            this.E = f;
            if (this.a) {
                LJFF(this.u, this.k);
                FormatTextView formatTextView = this.f;
                if (formatTextView != null) {
                    formatTextView.setFontScale(f);
                }
                FormatTextView formatTextView2 = this.g;
                if (formatTextView2 != null) {
                    formatTextView2.setFontScale(f);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1135110fXG(Context context) {
        super(context, null, 0, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.n = new LinkedHashSet();
        this.o = new LinkedHashSet();
        this.p = new LinkedHashSet();
        this.q = new LinkedHashSet();
        this.v = 233L;
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.28f, 0.0f, 0.47f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
        this.w = interpolatorCreate;
        this.x = 83L;
        this.y = 150L;
        this.z = 200L;
        Interpolator interpolatorCreate2 = PathInterpolatorCompat.create(0.53f, 0.01f, 0.72f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(interpolatorCreate2, "create(...)");
        this.A = interpolatorCreate2;
        this.B = 83L;
        this.C = new LinkedHashMap();
        this.E = 1.0f;
    }

    public static void LIZLLL(FormatTextView formatTextView, C1132900fTh c1132900fTh) {
        if (c1132900fTh != null && c1132900fTh.LIZ()) {
            if (formatTextView != null) {
                formatTextView.setText(c1132900fTh);
                formatTextView.setVisibility(0);
                return;
            }
            return;
        }
        if (formatTextView == null) {
            return;
        }
        formatTextView.setVisibility(8);
    }

    public static void LIZJ(View view, C1135130fXI c1135130fXI) {
        String str;
        String str2;
        if (c1135130fXI == null || (((str = c1135130fXI.LIZ) == null || str.length() == 0) && ((str2 = c1135130fXI.LIZJ) == null || str2.length() == 0))) {
            if (view != null) {
                view.setVisibility(8);
            }
        } else {
            c1135130fXI.LIZ(view);
            if (view == null) {
                return;
            }
            view.setVisibility(0);
        }
    }

    public final void LIZIZ(boolean z, final InterfaceC1133320fUN interfaceC1133320fUN) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        int fullExtendWidth;
        if (z && (viewGroup2 = this.b) != null && viewGroup2.getVisibility() == 0) {
            if (this.f2952m == null) {
                LIZ();
                ViewGroup viewGroup3 = this.b;
                if (viewGroup3 != null) {
                    fullExtendWidth = viewGroup3.getWidth();
                } else {
                    fullExtendWidth = getFullExtendWidth();
                }
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(fullExtendWidth, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, getPendantSizeDip(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                valueAnimatorOfInt.setDuration(this.z);
                valueAnimatorOfInt.setInterpolator(this.A);
                valueAnimatorOfInt.addUpdateListener(new AUListenerS189S0100000_1((Object) this, 7));
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new AnimatorListenerAdapter() { // from class: X.0fXY
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        ViewGroup viewGroup4 = this.a.b;
                        if (viewGroup4 != null) {
                            viewGroup4.setVisibility(8);
                        }
                    }
                });
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                valueAnimatorOfFloat.setDuration(this.B);
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS210S0100000_25(this, 0));
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0fXX
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        LinearLayout linearLayout = this.a.e;
                        if (linearLayout != null) {
                            linearLayout.setVisibility(8);
                        }
                    }
                });
                if (interfaceC1133320fUN != null) {
                    interfaceC1133320fUN.LIZIZ(true);
                }
                Iterator<InterfaceC1133320fUN> it = this.q.iterator();
                while (it.hasNext()) {
                    it.next().LIZIZ(true);
                }
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(valueAnimatorOfInt, valueAnimatorOfFloat);
                TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0fXF
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        C1135110fXG c1135110fXG = this.a;
                        c1135110fXG.f2952m = null;
                        c1135110fXG.k = null;
                        InterfaceC1133320fUN interfaceC1133320fUN2 = interfaceC1133320fUN;
                        if (interfaceC1133320fUN2 != null) {
                            interfaceC1133320fUN2.LIZJ(true);
                        }
                        Iterator<InterfaceC1133320fUN> it2 = this.a.o.iterator();
                        while (it2.hasNext()) {
                            it2.next().LIZJ(true);
                        }
                        this.a.o.clear();
                        Iterator<InterfaceC1133320fUN> it3 = this.a.q.iterator();
                        while (it3.hasNext()) {
                            it3.next().LIZJ(true);
                        }
                    }
                });
                animatorSet.start();
                this.f2952m = animatorSet;
                return;
            }
            if (interfaceC1133320fUN != null) {
                interfaceC1133320fUN.LIZIZ(true);
                this.o.add(interfaceC1133320fUN);
                return;
            }
            return;
        }
        LIZ();
        if (interfaceC1133320fUN != null) {
            interfaceC1133320fUN.LIZIZ(false);
        }
        Iterator<InterfaceC1133320fUN> it2 = this.q.iterator();
        while (it2.hasNext()) {
            it2.next().LIZIZ(false);
        }
        if (this.f2952m == null && (viewGroup = this.b) != null) {
            viewGroup.setVisibility(8);
        }
        this.k = null;
        if (interfaceC1133320fUN != null) {
            interfaceC1133320fUN.LIZJ(false);
        }
        Iterator<InterfaceC1133320fUN> it3 = this.q.iterator();
        while (it3.hasNext()) {
            it3.next().LIZJ(false);
        }
    }

    public final void LJFF(boolean z, C1133130fU4 c1133130fU4) {
        int i;
        int i2;
        int i3;
        ViewGroup.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        ViewGroup.LayoutParams layoutParams4;
        ViewGroup.LayoutParams layoutParams5;
        ViewGroup.LayoutParams layoutParams6;
        ViewGroup.LayoutParams layoutParams7;
        FrameLayout.LayoutParams layoutParams8;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int iRoundToInt;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        int iRoundToInt2;
        LinearLayout.LayoutParams layoutParams9;
        int i4;
        LinearLayout.LayoutParams layoutParams10;
        int i5;
        FrameLayout.LayoutParams layoutParams11;
        int i6;
        int i7;
        int i8;
        int i9;
        ViewGroup.LayoutParams layoutParams12;
        int iRoundToInt3 = 0;
        if (c1133130fU4 != null) {
            i = c1133130fU4.LIZJ;
        } else {
            i = 0;
        }
        int iRoundToInt4 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        if (c1133130fU4 != null) {
            i2 = c1133130fU4.LIZLLL;
        } else {
            i2 = 8;
        }
        int iRoundToInt5 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        if (c1133130fU4 != null) {
            i3 = c1133130fU4.LJ;
        } else {
            i3 = 16;
        }
        int iRoundToInt6 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        if (z != this.u || iRoundToInt4 != this.r || iRoundToInt5 != this.s || iRoundToInt6 != this.f2953t || this.D) {
            this.D = false;
            this.u = z;
            this.r = iRoundToInt4;
            this.s = iRoundToInt5;
            this.f2953t = iRoundToInt6;
            ViewGroup viewGroup = this.b;
            if (viewGroup != null && (layoutParams12 = viewGroup.getLayoutParams()) != null) {
                layoutParams12.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, getPendantSizeDip(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                ViewGroup viewGroup2 = this.b;
                if (viewGroup2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, layoutParams12);
                }
            }
            View view = this.d;
            ViewGroup.LayoutParams layoutParams13 = null;
            if (view != null) {
                layoutParams = view.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams instanceof FrameLayout.LayoutParams) {
                layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            } else {
                layoutParams2 = null;
            }
            int i10 = 8388611;
            if (layoutParams2 != null) {
                layoutParams2.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, getPendantSizeDip(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, getPendantSizeDip(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                if (z) {
                    i9 = 8388611;
                } else {
                    i9 = 8388613;
                }
                layoutParams2.gravity = i9;
                View view2 = this.d;
                if (view2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams2);
                }
            }
            LinearLayout linearLayout = this.e;
            if (linearLayout != null) {
                layoutParams3 = linearLayout.getLayoutParams();
            } else {
                layoutParams3 = null;
            }
            if ((layoutParams3 instanceof FrameLayout.LayoutParams) && (layoutParams11 = (FrameLayout.LayoutParams) layoutParams3) != null) {
                if (z) {
                    i6 = 8388629;
                } else {
                    i6 = 8388627;
                }
                layoutParams11.gravity = i6;
                if (z) {
                    i7 = 0;
                } else {
                    i7 = iRoundToInt6;
                }
                layoutParams11.setMarginStart(i7);
                if (z) {
                    i8 = iRoundToInt6;
                } else {
                    i8 = 0;
                }
                layoutParams11.setMarginEnd(i8);
                LinearLayout linearLayout2 = this.e;
                if (linearLayout2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, layoutParams11);
                }
            }
            FormatTextView formatTextView = this.f;
            if (formatTextView != null) {
                layoutParams4 = formatTextView.getLayoutParams();
            } else {
                layoutParams4 = null;
            }
            if ((layoutParams4 instanceof LinearLayout.LayoutParams) && (layoutParams10 = (LinearLayout.LayoutParams) layoutParams4) != null) {
                if (z) {
                    i5 = 8388611;
                } else {
                    i5 = 8388613;
                }
                layoutParams10.gravity = i5;
                FormatTextView formatTextView2 = this.f;
                if (formatTextView2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(formatTextView2, layoutParams10);
                }
            }
            FormatTextView formatTextView3 = this.g;
            if (formatTextView3 != null) {
                layoutParams5 = formatTextView3.getLayoutParams();
            } else {
                layoutParams5 = null;
            }
            if ((layoutParams5 instanceof LinearLayout.LayoutParams) && (layoutParams9 = (LinearLayout.LayoutParams) layoutParams5) != null) {
                if (z) {
                    i4 = 8388611;
                } else {
                    i4 = 8388613;
                }
                layoutParams9.gravity = i4;
                layoutParams9.topMargin = iRoundToInt4;
                FormatTextView formatTextView4 = this.g;
                if (formatTextView4 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(formatTextView4, layoutParams9);
                }
            }
            ViewGroup viewGroup3 = this.h;
            if (viewGroup3 != null) {
                layoutParams6 = viewGroup3.getLayoutParams();
            } else {
                layoutParams6 = null;
            }
            if ((layoutParams6 instanceof FrameLayout.LayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams6) != null) {
                if (z) {
                    iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, getPendantSizeDip(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + iRoundToInt5;
                } else {
                    iRoundToInt2 = iRoundToInt6;
                }
                marginLayoutParams2.setMarginStart(iRoundToInt2);
                if (!z) {
                    iRoundToInt6 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, getPendantSizeDip(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + iRoundToInt5;
                }
                marginLayoutParams2.setMarginEnd(iRoundToInt6);
                ViewGroup viewGroup4 = this.h;
                if (viewGroup4 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup4, marginLayoutParams2);
                }
            }
            View view3 = this.i;
            if (view3 != null) {
                layoutParams7 = view3.getLayoutParams();
            } else {
                layoutParams7 = null;
            }
            if ((layoutParams7 instanceof FrameLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams7) != null) {
                if (z) {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, getPendantSizeDip(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                } else {
                    iRoundToInt = 0;
                }
                marginLayoutParams.setMarginStart(iRoundToInt);
                if (!z) {
                    iRoundToInt3 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, getPendantSizeDip(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                marginLayoutParams.setMarginEnd(iRoundToInt3);
                View view4 = this.i;
                if (view4 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, marginLayoutParams);
                }
            }
            View view5 = this.j;
            if (view5 != null) {
                layoutParams13 = view5.getLayoutParams();
            }
            if ((layoutParams13 instanceof FrameLayout.LayoutParams) && (layoutParams8 = (FrameLayout.LayoutParams) layoutParams13) != null) {
                layoutParams8.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, getPendantSizeDip(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams8.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, getPendantSizeDip(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                if (!z) {
                    i10 = 8388613;
                }
                layoutParams8.gravity = i10;
                View view6 = this.j;
                if (view6 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view6, layoutParams8);
                }
            }
        }
    }

    public final void LJ(final boolean z, final boolean z2, final C1133130fU4 c1133130fU4, final InterfaceC1133320fUN interfaceC1133320fUN) {
        C1132900fTh c1132900fTh;
        C1132900fTh c1132900fTh2;
        if (c1133130fU4 != null && (((c1132900fTh = c1133130fU4.LIZ) != null && c1132900fTh.LIZ()) || ((c1132900fTh2 = c1133130fU4.LIZIZ) != null && c1132900fTh2.LIZ()))) {
            C537801wT.LIZIZ(new Runnable() { // from class: X.0fXH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    C1135130fXI c1135130fXI;
                    C1135130fXI c1135130fXI2;
                    C1132900fTh c1132900fTh3;
                    C1132900fTh c1132900fTh4;
                    ViewGroup viewGroup;
                    final C1135110fXG c1135110fXG = this.a;
                    if (!c1135110fXG.a) {
                        c1135110fXG.a = true;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(c1135110fXG.getContext()), R.layout.__res_0x7f0d43de, c1135110fXG, true);
                        c1135110fXG.b = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1135110fXG, R.id.h4d);
                        c1135110fXG.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1135110fXG, R.id.ajq);
                        c1135110fXG.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1135110fXG, R.id.c_o_res_0x7f0a1952);
                        c1135110fXG.e = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1135110fXG, R.id.h4f);
                        c1135110fXG.f = (FormatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1135110fXG, R.id.h4k);
                        c1135110fXG.g = (FormatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1135110fXG, R.id.h4j);
                        c1135110fXG.h = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1135110fXG, R.id.ctt);
                        c1135110fXG.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1135110fXG, R.id._0n9_res_0x7f0aada1);
                        c1135110fXG.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1135110fXG, R.id.c_r_res_0x7f0a1955);
                        View view = c1135110fXG.i;
                        if (view != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new DebounceOnClickListener() { // from class: X.0fXf
                                {
                                    super(1000L);
                                }

                                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                                public final void doClick(View view2) {
                                    View.OnClickListener onClickListener;
                                    C1133130fU4 c1133130fU42 = c1135110fXG.k;
                                    if (c1133130fU42 != null && (onClickListener = c1133130fU42.LJII) != null) {
                                        onClickListener.onClick(view2);
                                    }
                                }
                            });
                        }
                        View view2 = c1135110fXG.j;
                        if (view2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new DebounceOnClickListener() { // from class: X.0fXg
                                {
                                    super(1000L);
                                }

                                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                                public final void doClick(View view3) {
                                    View.OnClickListener onClickListener;
                                    C1133130fU4 c1133130fU42 = c1135110fXG.k;
                                    if (c1133130fU42 != null && (onClickListener = c1133130fU42.LJIIIIZZ) != null) {
                                        onClickListener.onClick(view3);
                                    }
                                }
                            });
                        }
                    }
                    C1135110fXG c1135110fXG2 = this.a;
                    C1133130fU4 c1133130fU42 = c1133130fU4;
                    c1135110fXG2.k = c1133130fU42;
                    c1135110fXG2.LJFF(z2, c1133130fU42);
                    C1135110fXG c1135110fXG3 = this.a;
                    C1133130fU4 c1133130fU43 = c1133130fU4;
                    View view3 = c1135110fXG3.c;
                    View.OnClickListener onClickListener = null;
                    if (c1133130fU43 != null) {
                        c1135130fXI = c1133130fU43.LJFF;
                    } else {
                        c1135130fXI = null;
                    }
                    C1135110fXG.LIZJ(view3, c1135130fXI);
                    View view4 = c1135110fXG3.d;
                    if (c1133130fU43 != null) {
                        c1135130fXI2 = c1133130fU43.LJI;
                    } else {
                        c1135130fXI2 = null;
                    }
                    C1135110fXG.LIZJ(view4, c1135130fXI2);
                    C1135110fXG c1135110fXG4 = this.a;
                    C1133130fU4 c1133130fU44 = c1133130fU4;
                    FormatTextView formatTextView = c1135110fXG4.f;
                    if (formatTextView != null) {
                        formatTextView.setFontScale(c1135110fXG4.E);
                    }
                    FormatTextView formatTextView2 = c1135110fXG4.g;
                    if (formatTextView2 != null) {
                        formatTextView2.setFontScale(c1135110fXG4.E);
                    }
                    FormatTextView formatTextView3 = c1135110fXG4.f;
                    if (c1133130fU44 != null) {
                        c1132900fTh3 = c1133130fU44.LIZ;
                    } else {
                        c1132900fTh3 = null;
                    }
                    C1135110fXG.LIZLLL(formatTextView3, c1132900fTh3);
                    FormatTextView formatTextView4 = c1135110fXG4.g;
                    if (c1133130fU44 != null) {
                        c1132900fTh4 = c1133130fU44.LIZIZ;
                    } else {
                        c1132900fTh4 = null;
                    }
                    C1135110fXG.LIZLLL(formatTextView4, c1132900fTh4);
                    C1135110fXG c1135110fXG5 = this.a;
                    C1133130fU4 c1133130fU45 = c1133130fU4;
                    if (c1133130fU45 != null) {
                        c1135110fXG5.getClass();
                        onClickListener = c1133130fU45.LJII;
                    }
                    if (onClickListener != null) {
                        View view5 = c1135110fXG5.i;
                        if (view5 != null) {
                            view5.setVisibility(0);
                        }
                    } else {
                        View view6 = c1135110fXG5.i;
                        if (view6 != null) {
                            view6.setVisibility(8);
                        }
                    }
                    if (c1133130fU45 != null && c1133130fU45.LJIIIIZZ != null) {
                        View view7 = c1135110fXG5.j;
                        if (view7 != null) {
                            view7.setVisibility(0);
                        }
                    } else {
                        View view8 = c1135110fXG5.j;
                        if (view8 != null) {
                            view8.setVisibility(8);
                        }
                    }
                    if (z && ((viewGroup = this.a.b) == null || viewGroup.getVisibility() != 0)) {
                        C1135110fXG c1135110fXG6 = this.a;
                        if (c1135110fXG6.l == null) {
                            c1135110fXG6.LIZ();
                            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.a.getPendantSizeDip(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            int fullExtendWidth = this.a.getFullExtendWidth();
                            this.a.setExtendWidth(iRoundToInt);
                            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iRoundToInt, fullExtendWidth);
                            final C1135110fXG c1135110fXG7 = this.a;
                            valueAnimatorOfInt.setDuration(c1135110fXG7.getShowExtendDuration());
                            valueAnimatorOfInt.setInterpolator(c1135110fXG7.getShowExtendTimeInterpolator());
                            valueAnimatorOfInt.addUpdateListener(new AUListenerS189S0100000_1((Object) c1135110fXG7, 8));
                            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new AnimatorListenerAdapter() { // from class: X.0fXQ
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                }

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    ViewGroup viewGroup2 = c1135110fXG7.b;
                                    if (viewGroup2 != null) {
                                        viewGroup2.setVisibility(0);
                                    }
                                    LinearLayout linearLayout = c1135110fXG7.e;
                                    if (linearLayout != null) {
                                        linearLayout.setVisibility(8);
                                    }
                                }
                            });
                            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            final C1135110fXG c1135110fXG8 = this.a;
                            valueAnimatorOfFloat.setDuration(c1135110fXG8.getShowContentDuration());
                            valueAnimatorOfFloat.setStartDelay(c1135110fXG8.getShowContentDelay());
                            valueAnimatorOfFloat.addUpdateListener(new AUListenerS210S0100000_25(c1135110fXG8, 1));
                            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0fXZ
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    LinearLayout linearLayout = c1135110fXG8.e;
                                    if (linearLayout != null) {
                                        linearLayout.setVisibility(0);
                                    }
                                }
                            });
                            InterfaceC1133320fUN interfaceC1133320fUN2 = interfaceC1133320fUN;
                            if (interfaceC1133320fUN2 != null) {
                                interfaceC1133320fUN2.LIZIZ(true);
                            }
                            Iterator<InterfaceC1133320fUN> it = this.a.p.iterator();
                            while (it.hasNext()) {
                                it.next().LIZIZ(true);
                            }
                            C1135110fXG c1135110fXG9 = this.a;
                            AnimatorSet animatorSet = new AnimatorSet();
                            final C1135110fXG c1135110fXG10 = this.a;
                            final InterfaceC1133320fUN interfaceC1133320fUN3 = interfaceC1133320fUN;
                            animatorSet.playTogether(valueAnimatorOfInt, valueAnimatorOfFloat);
                            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0fXK
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    c1135110fXG10.l = null;
                                    InterfaceC1133320fUN interfaceC1133320fUN4 = interfaceC1133320fUN3;
                                    if (interfaceC1133320fUN4 != null) {
                                        interfaceC1133320fUN4.LIZJ(true);
                                    }
                                    Iterator<InterfaceC1133320fUN> it2 = c1135110fXG10.n.iterator();
                                    while (it2.hasNext()) {
                                        it2.next().LIZJ(true);
                                    }
                                    c1135110fXG10.n.clear();
                                    Iterator<InterfaceC1133320fUN> it3 = c1135110fXG10.p.iterator();
                                    while (it3.hasNext()) {
                                        it3.next().LIZJ(true);
                                    }
                                }
                            });
                            animatorSet.start();
                            c1135110fXG9.l = animatorSet;
                            return;
                        }
                    }
                    if (z && this.a.l != null) {
                        InterfaceC1133320fUN interfaceC1133320fUN4 = interfaceC1133320fUN;
                        if (interfaceC1133320fUN4 != null) {
                            interfaceC1133320fUN4.LIZIZ(true);
                        }
                        InterfaceC1133320fUN interfaceC1133320fUN5 = interfaceC1133320fUN;
                        if (interfaceC1133320fUN5 != null) {
                            this.a.n.add(interfaceC1133320fUN5);
                            return;
                        }
                        return;
                    }
                    this.a.LIZ();
                    InterfaceC1133320fUN interfaceC1133320fUN6 = interfaceC1133320fUN;
                    if (interfaceC1133320fUN6 != null) {
                        interfaceC1133320fUN6.LIZIZ(false);
                    }
                    Iterator<InterfaceC1133320fUN> it2 = this.a.p.iterator();
                    while (it2.hasNext()) {
                        it2.next().LIZIZ(false);
                    }
                    C1135110fXG c1135110fXG11 = this.a;
                    if (c1135110fXG11.l == null) {
                        c1135110fXG11.setExtendWidth(c1135110fXG11.getFullExtendWidth());
                        ViewGroup viewGroup2 = this.a.b;
                        if (viewGroup2 != null) {
                            viewGroup2.setVisibility(0);
                        }
                        LinearLayout linearLayout = this.a.e;
                        if (linearLayout != null) {
                            linearLayout.setVisibility(0);
                        }
                        LinearLayout linearLayout2 = this.a.e;
                        if (linearLayout2 != null) {
                            linearLayout2.setAlpha(1.0f);
                        }
                    }
                    InterfaceC1133320fUN interfaceC1133320fUN7 = interfaceC1133320fUN;
                    if (interfaceC1133320fUN7 != null) {
                        interfaceC1133320fUN7.LIZJ(false);
                    }
                    Iterator<InterfaceC1133320fUN> it3 = this.a.p.iterator();
                    while (it3.hasNext()) {
                        it3.next().LIZJ(false);
                    }
                }
            });
        } else {
            if (interfaceC1133320fUN == null) {
                return;
            }
            interfaceC1133320fUN.onFailed();
        }
    }
}
