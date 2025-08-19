package X;

import Y.AUListenerS1S0100001_2;
import android.animation.ValueAnimator;
import android.os.Vibrator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.ViewOutlineProviderUtils;
import com.bytedance.android.live.core.widget.LiveTextView;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Yw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1414705Yw extends LiveRecyclableWidget {
    public String A;
    public LiveVerticalViewPager a;
    public View b;
    public LinearLayout c;
    public LinearLayout d;
    public LiveTextView e;
    public LiveTextView f;
    public LiveTextView g;
    public LiveTextView h;
    public ImageView i;
    public ImageView j;
    public RelativeLayout k;
    public RelativeLayout l;

    /* renamed from: m, reason: collision with root package name */
    public float f1183m;
    public float n;
    public float o;
    public float p = -1.0f;
    public float q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f1184t;
    public ValueAnimator u;
    public int v;
    public int w;
    public int x;
    public TransmitHandler y;
    public String z;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3eaf;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final LiveTextView Jg() {
        LiveTextView liveTextView = this.h;
        if (liveTextView != null) {
            return liveTextView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dragDownTv");
        return null;
    }

    public final ImageView Kg() {
        ImageView imageView = this.j;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("imageArrowDown");
        return null;
    }

    public final ImageView Lg() {
        ImageView imageView = this.i;
        if (imageView != null) {
            return imageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("imageArrowUp");
        return null;
    }

    public final LinearLayout th() {
        LinearLayout linearLayout = this.c;
        if (linearLayout != null) {
            return linearLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("linearBottom");
        return null;
    }

    public final LinearLayout uh() {
        LinearLayout linearLayout = this.d;
        if (linearLayout != null) {
            return linearLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("linearTop");
        return null;
    }

    public final RelativeLayout vh() {
        RelativeLayout relativeLayout = this.k;
        if (relativeLayout != null) {
            return relativeLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("relativeBottomView");
        return null;
    }

    public final RelativeLayout wh() {
        RelativeLayout relativeLayout = this.l;
        if (relativeLayout != null) {
            return relativeLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("relativeTopView");
        return null;
    }

    public final LiveTextView xh() {
        LiveTextView liveTextView = this.g;
        if (liveTextView != null) {
            return liveTextView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("swipeUpTv");
        return null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        C277840Anz c277840Anz = C277830Any.LIZ;
        View view = this.b;
        if (view != null) {
            view.clearAnimation();
        }
        ValueAnimator valueAnimator = this.u;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        TransmitHandler transmitHandler = this.y;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
        }
    }

    public final void Ig() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkSwipe is called, position = ");
        sb.append(this.v);
        sb.append(", upPositionOffset = ");
        sb.append(this.f1183m);
        sb.append(", isSlideUp = ");
        sb.append(this.s);
        C277830Any.LJII(StringBuilderCache.release(sb));
        if (this.v < 0) {
            return;
        }
        float f = this.f1183m;
        C277840Anz c277840Anz = C277830Any.LIZ;
        if (f >= c277840Anz.LJ()) {
            if (this.s) {
                this.v++;
            } else {
                this.v--;
            }
            if (this.n >= c277840Anz.LJ() && !this.r) {
                try {
                    Object systemService = getContext().getSystemService("vibrator");
                    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
                    ((Vibrator) systemService).vibrate(100L);
                    this.r = true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.fol37.rec96", "trvib", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e("InnerFeedEmptyRecommendGuideUtil", e);
                }
            } else if (this.n < c277840Anz.LJ() - 0.1d) {
                this.r = false;
            }
            RxBus.LIZJ().LIZ(new C1414805Yx(this.v, this.s));
            if (this.d != null) {
                if (this.s) {
                    UtilityKotlinExtentionsKt.LJIJI(th());
                } else {
                    UtilityKotlinExtentionsKt.LJIJI(uh());
                }
            }
            Ah(true, true);
        } else {
            Ah(true, false);
        }
        this.r = false;
    }

    public final void Bh(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendSwipeWidget setVisible = ");
        sb.append(z);
        sb.append(",  widget#hashcode = ");
        sb.append(hashCode());
        StringBuilderCache.release(sb);
        C277840Anz c277840Anz = C277830Any.LIZ;
        if (z) {
            ViewGroup viewGroup = this.containerView;
            if (viewGroup != null) {
                UtilityKotlinExtentionsKt.LJIL(viewGroup);
                return;
            }
            return;
        }
        ViewGroup viewGroup2 = this.containerView;
        if (viewGroup2 == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIJI(viewGroup2);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "RecommendSwipeWidget_onLoad_handler");
        this.y = transmitHandler;
        uh().setVisibility(8);
        th().setVisibility(8);
        xh().setAlpha(0.0f);
        Jg().setAlpha(0.0f);
    }

    public final void zh(boolean z) {
        float translationY;
        long j;
        float scaleX;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playAnimator isShowAnimator = ");
        sb.append(z);
        StringBuilderCache.release(sb);
        C277840Anz c277840Anz = C277830Any.LIZ;
        ValueAnimator valueAnimator = this.u;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        View view = this.b;
        if (view != null) {
            view.clearAnimation();
        }
        View view2 = this.b;
        if (view2 != null) {
            translationY = view2.getTranslationY();
        } else {
            translationY = 0.0f;
        }
        int i = this.w;
        if (i > 0) {
            j = (long) ((translationY / i) * 300);
        } else {
            j = 0;
        }
        long jAbs = Math.abs(j);
        if (jAbs > 0 && z) {
            View view3 = this.b;
            if (view3 != null) {
                scaleX = view3.getScaleX();
            } else {
                scaleX = 0.9f;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(translationY, 0.0f);
            this.u = valueAnimatorOfFloat;
            if (valueAnimatorOfFloat != null) {
                valueAnimatorOfFloat.setDuration(jAbs);
            }
            ValueAnimator valueAnimator2 = this.u;
            if (valueAnimator2 != null) {
                valueAnimator2.addUpdateListener(new AUListenerS1S0100001_2(this, scaleX, 4));
            }
            ValueAnimator valueAnimator3 = this.u;
            if (valueAnimator3 != null) {
                valueAnimator3.start();
                return;
            }
            return;
        }
        View view4 = this.b;
        if (view4 != null) {
            view4.setTranslationY(0.0f);
        }
        View view5 = this.b;
        if (view5 != null) {
            view5.setScaleX(1.0f);
        }
        View view6 = this.b;
        if (view6 != null) {
            view6.setScaleY(1.0f);
        }
        if (this.g != null) {
            xh().setAlpha(0.0f);
        }
        if (this.h != null) {
            Jg().setAlpha(0.0f);
        }
        Bh(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x01d9  */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onInit(java.lang.Object[] r8) {
        /*
            Method dump skipped, instructions count: 476
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1414705Yw.onInit(java.lang.Object[]):void");
    }

    public final void Ah(boolean z, boolean z2) {
        C277840Anz c277840Anz = C277830Any.LIZ;
        if (!z2) {
            zh(z);
        }
        this.f1183m = 0.0f;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setLiveVideoContainerRadius is called radius = ");
        sb.append(0);
        StringBuilderCache.release(sb);
        View view = this.b;
        if (view != null) {
            ViewOutlineProviderUtils.roundCorner(view, 0);
        }
        this.v = -1;
        this.w = 0;
        this.o = 0.0f;
    }

    public final void Ch(float f, float f2, float f3, int i, boolean z, boolean z2) {
        float f4;
        LiveVerticalViewPager liveVerticalViewPager;
        Float fValueOf;
        int iLIZJ;
        int measuredHeight;
        this.n = f;
        this.s = z;
        this.o = f2;
        this.v = i;
        this.f1184t = z2;
        this.q = f3;
        TransmitHandler transmitHandler = this.y;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
        }
        if (this.d != null) {
            if (this.s) {
                iLIZJ = C1621630sBy.LIZJ(72.0f) + Lg().getMeasuredHeight() + xh().getMeasuredHeight();
                LiveTextView liveTextView = this.e;
                if (liveTextView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomDescTv");
                    liveTextView = null;
                }
                measuredHeight = liveTextView.getMeasuredHeight();
            } else {
                iLIZJ = C1621630sBy.LIZJ(72.0f) + Kg().getMeasuredHeight() + Jg().getMeasuredHeight();
                LiveTextView liveTextView2 = this.f;
                if (liveTextView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("topDescTv");
                    liveTextView2 = null;
                }
                measuredHeight = liveTextView2.getMeasuredHeight();
            }
            int i2 = iLIZJ + measuredHeight;
            int i3 = this.w;
            if (i3 <= 0 || i3 != i2) {
                this.w = i2;
                this.x = C1621630sBy.LIZJ(40.0f);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateViewHeight is called viewHeight = ");
                sb.append(this.w);
                sb.append(", scaleHeight = ");
                sb.append(this.x);
                StringBuilderCache.release(sb);
                C277840Anz c277840Anz = C277830Any.LIZ;
            }
        }
        if (this.d != null) {
            if (this.f1184t) {
                if (this.s) {
                    LiveTextView liveTextView3 = this.e;
                    if (liveTextView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bottomDescTv");
                        liveTextView3 = null;
                    }
                    int measuredHeight2 = liveTextView3.getMeasuredHeight();
                    int measuredHeight3 = Lg().getMeasuredHeight();
                    int measuredHeight4 = xh().getMeasuredHeight();
                    int i4 = measuredHeight2 + measuredHeight3;
                    float f5 = i4;
                    if (Math.abs(this.q) > f5 && i4 > 0) {
                        ViewGroup.LayoutParams layoutParams = vh().getLayoutParams();
                        layoutParams.height = Math.min(C1621630sBy.LIZJ(8.0f) + measuredHeight4 + measuredHeight3, (int) (Math.abs(this.q) - measuredHeight2));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(vh(), layoutParams);
                        Lg().setAlpha(Math.min(1.0f, (((Math.abs(this.q) - f5) * 1.0f) / measuredHeight3) + 0.2f));
                        int i5 = i4 + measuredHeight4;
                        float f6 = i5;
                        if (Math.abs(this.q) > f6) {
                            ViewGroup.LayoutParams layoutParams2 = vh().getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) layoutParams2;
                            layoutParams3.bottomMargin = (int) Math.min(C1621630sBy.LIZJ(24.0f) * 1.0f, Math.abs(this.q) - f6);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(vh(), layoutParams3);
                            xh().setAlpha(Math.min(1.0f, (((Math.abs(this.q) - f6) * 1.0f) / measuredHeight4) + 0.2f));
                        } else {
                            ViewGroup.LayoutParams layoutParams4 = vh().getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                            LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) layoutParams4;
                            layoutParams5.bottomMargin = 0;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(vh(), layoutParams5);
                            xh().setAlpha(0.0f);
                        }
                        float fLIZJ = i5 + C1621630sBy.LIZJ(24.0f);
                        if (Math.abs(this.q) > fLIZJ) {
                            ViewGroup.LayoutParams layoutParams6 = Lg().getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams6, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                            RelativeLayout.LayoutParams layoutParams7 = (RelativeLayout.LayoutParams) layoutParams6;
                            layoutParams7.bottomMargin = (int) Math.min(C1621630sBy.LIZJ(8.0f) * 1.0f, Math.abs(this.q) - fLIZJ);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(Lg(), layoutParams7);
                        } else {
                            ViewGroup.LayoutParams layoutParams8 = Lg().getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams8, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                            RelativeLayout.LayoutParams layoutParams9 = (RelativeLayout.LayoutParams) layoutParams8;
                            layoutParams9.bottomMargin = 0;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(Lg(), layoutParams9);
                        }
                    } else {
                        ViewGroup.LayoutParams layoutParams10 = vh().getLayoutParams();
                        layoutParams10.height = measuredHeight3;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(vh(), layoutParams10);
                        ViewGroup.LayoutParams layoutParams11 = Lg().getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams11, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                        RelativeLayout.LayoutParams layoutParams12 = (RelativeLayout.LayoutParams) layoutParams11;
                        layoutParams12.bottomMargin = 0;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(Lg(), layoutParams12);
                        Lg().setAlpha(0.0f);
                        xh().setAlpha(0.0f);
                    }
                } else {
                    LiveTextView liveTextView4 = this.f;
                    if (liveTextView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("topDescTv");
                        liveTextView4 = null;
                    }
                    int measuredHeight5 = liveTextView4.getMeasuredHeight();
                    int measuredHeight6 = Kg().getMeasuredHeight();
                    int measuredHeight7 = Jg().getMeasuredHeight();
                    int i6 = measuredHeight5 + measuredHeight6;
                    float f7 = i6;
                    if (Math.abs(this.q) > f7 && i6 > 0) {
                        ViewGroup.LayoutParams layoutParams13 = wh().getLayoutParams();
                        layoutParams13.height = Math.min(C1621630sBy.LIZJ(8.0f) + measuredHeight7 + measuredHeight6, (int) (Math.abs(this.q) - measuredHeight5));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(wh(), layoutParams13);
                        Kg().setAlpha(Math.min(1.0f, (((Math.abs(this.q) - f7) * 1.0f) / measuredHeight6) + 0.2f));
                        int i7 = i6 + measuredHeight7;
                        float f8 = i7;
                        if (Math.abs(this.q) > f8) {
                            ViewGroup.LayoutParams layoutParams14 = wh().getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams14, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                            LinearLayout.LayoutParams layoutParams15 = (LinearLayout.LayoutParams) layoutParams14;
                            layoutParams15.topMargin = (int) Math.min(C1621630sBy.LIZJ(24.0f) * 1.0f, Math.abs(this.q) - f8);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(wh(), layoutParams15);
                            Jg().setAlpha(Math.min(1.0f, (((Math.abs(this.q) - f8) * 1.0f) / measuredHeight7) + 0.2f));
                        } else {
                            Jg().setAlpha(0.0f);
                            ViewGroup.LayoutParams layoutParams16 = wh().getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams16, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                            LinearLayout.LayoutParams layoutParams17 = (LinearLayout.LayoutParams) layoutParams16;
                            layoutParams17.topMargin = 0;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(wh(), layoutParams17);
                        }
                        float fLIZJ2 = i7 + C1621630sBy.LIZJ(24.0f);
                        if (Math.abs(this.q) > fLIZJ2) {
                            ViewGroup.LayoutParams layoutParams18 = Kg().getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams18, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                            RelativeLayout.LayoutParams layoutParams19 = (RelativeLayout.LayoutParams) layoutParams18;
                            layoutParams19.topMargin = (int) Math.min(C1621630sBy.LIZJ(8.0f) * 1.0f, Math.abs(this.q) - fLIZJ2);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(Kg(), layoutParams19);
                        } else {
                            ViewGroup.LayoutParams layoutParams20 = Kg().getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams20, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                            RelativeLayout.LayoutParams layoutParams21 = (RelativeLayout.LayoutParams) layoutParams20;
                            layoutParams21.topMargin = 0;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(Kg(), layoutParams21);
                        }
                    } else {
                        ViewGroup.LayoutParams layoutParams22 = wh().getLayoutParams();
                        layoutParams22.height = measuredHeight6;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(wh(), layoutParams22);
                        ViewGroup.LayoutParams layoutParams23 = Kg().getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams23, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                        RelativeLayout.LayoutParams layoutParams24 = (RelativeLayout.LayoutParams) layoutParams23;
                        layoutParams24.bottomMargin = 0;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(Kg(), layoutParams24);
                        Kg().setAlpha(0.0f);
                        Jg().setAlpha(0.0f);
                    }
                }
            }
            View view = this.b;
            float fLIZJ3 = C1621630sBy.LIZJ(8.0f) * this.o;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("createRectangleDrawable is called, radius = ");
            sb2.append(fLIZJ3);
            StringBuilderCache.release(sb2);
            C277840Anz c277840Anz2 = C277830Any.LIZ;
            if (view != null) {
                ViewOutlineProviderUtils.roundCorner(view, (int) fLIZJ3);
            }
            if (this.f1184t) {
                if (this.s) {
                    uh().setVisibility(8);
                    th().setVisibility(0);
                } else {
                    uh().setVisibility(0);
                    th().setVisibility(8);
                }
                float f9 = this.q;
                if (f9 > 0.0f) {
                    f4 = 1.0f;
                } else {
                    f4 = -1.0f;
                }
                this.p = f4;
                float fAbs = Math.abs(f9);
                int i8 = this.w;
                float f10 = i8 - this.x;
                if (fAbs >= f10 && i8 > 0) {
                    View view2 = this.b;
                    if (view2 != null) {
                        view2.setTranslationY(f10 * this.p);
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("updateViewHeight if is called viewHeight = ");
                    sb3.append(this.w);
                    sb3.append(", scaleHeight = ");
                    sb3.append(this.x);
                    sb3.append(", translationY = ");
                    View view3 = this.b;
                    if (view3 != null) {
                        fValueOf = Float.valueOf(view3.getTranslationY());
                    } else {
                        fValueOf = null;
                    }
                    sb3.append(fValueOf);
                    StringBuilderCache.release(sb3);
                    LiveVerticalViewPager liveVerticalViewPager2 = this.a;
                    if (liveVerticalViewPager2 != null) {
                        liveVerticalViewPager2.setDampingFactor(Math.max(this.n, 0.5f), true);
                    }
                } else {
                    LiveVerticalViewPager liveVerticalViewPager3 = this.a;
                    if (liveVerticalViewPager3 != null) {
                        liveVerticalViewPager3.setDampingFactor(Math.max(this.n, 0.5f), false);
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("updateViewHeight else is called viewHeight = ");
                    sb4.append(this.w);
                    sb4.append(", scaleHeight = ");
                    sb4.append(this.x);
                    sb4.append(", translationY = ");
                    sb4.append(this.q);
                    StringBuilderCache.release(sb4);
                    View view4 = this.b;
                    if (view4 != null) {
                        view4.setTranslationY(this.q);
                    }
                }
                View view5 = this.b;
                if (view5 != null) {
                    view5.setScaleX(this.o);
                }
                View view6 = this.b;
                if (view6 != null) {
                    view6.setScaleY(this.o);
                }
                LiveVerticalViewPager liveVerticalViewPager4 = this.a;
                if (liveVerticalViewPager4 != null) {
                    liveVerticalViewPager4.setCanChangePage(true);
                }
                if (this.n >= C277830Any.LIZ.LJ() && (liveVerticalViewPager = this.a) != null) {
                    liveVerticalViewPager.setCanChangePage(false);
                }
            } else {
                uh().setVisibility(8);
                th().setVisibility(8);
            }
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("setStateData is called diff = ");
        sb5.append(f3);
        sb5.append(", scaleFactor = ");
        sb5.append(f2);
        sb5.append(", positionOffset = ");
        sb5.append(f);
        sb5.append(", isSlideUp = ");
        sb5.append(z);
        sb5.append(", position = ");
        sb5.append(i);
        sb5.append(", isScale = ");
        sb5.append(z2);
        sb5.append(',');
        StringBuilderCache.release(sb5);
        C277840Anz c277840Anz3 = C277830Any.LIZ;
    }
}
