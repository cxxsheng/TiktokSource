package X;

import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.State;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.widget.TabIndicator;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0CvV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C333460CvV extends LinearLayout {
    public static final int x = C357840Dtj.LIZ(34);
    public static final String y = "bottom_left_find_same";
    public final InterfaceC333270CvC a;
    public final Paint b;
    public final RectF c;
    public boolean d;
    public boolean e;
    public final ImageView f;
    public final TextView g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final ValueAnimator l;

    /* renamed from: m, reason: collision with root package name */
    public final ValueAnimator f1477m;
    public final ValueAnimator n;
    public boolean o;
    public boolean p;
    public boolean q;
    public final Interpolator r;
    public final int s;

    /* renamed from: t, reason: collision with root package name */
    public final int f1478t;
    public final int u;
    public Float v;
    public final RunnableC333470CvW w;

    public final boolean getBubbleIsShown() {
        return this.e;
    }

    public final AbstractC333320CvH getLayerItem() {
        final C333310CvG c333310CvG = new C333310CvG(true, 1, true, true, false, 48);
        return new AbstractC333320CvH(c333310CvG) { // from class: X.0CvU
            @Override // X.AbstractC333320CvH
            public final boolean LIZ(int i) {
                InterfaceC333270CvC interfaceC333270CvC = this.LIZJ.a;
                int i2 = C333460CvV.x;
                return interfaceC333270CvC.isFindSimilarVisible(C333460CvV.y, Integer.valueOf(i));
            }

            @Override // X.AbstractC333320CvH
            public final void LIZIZ(RectF rectF) {
                if (rectF != null) {
                    C333460CvV c333460CvV = this.LIZJ;
                    c333460CvV.d = true;
                    int childCount = c333460CvV.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        c333460CvV.getChildAt(i).setAlpha(1.0f);
                    }
                    this.LIZJ.invalidate();
                    if (rectF.height() > 0.0f) {
                        float f = rectF.bottom;
                        float f2 = C333460CvV.x;
                        Float fValueOf = Float.valueOf((f - f2) - C357840Dtj.LIZ(12));
                        C333460CvV c333460CvV2 = this.LIZJ;
                        float fFloatValue = fValueOf.floatValue();
                        if (c333460CvV2.p) {
                            c333460CvV2.setTranslationY((fFloatValue + f2) - c333460CvV2.k);
                        } else {
                            c333460CvV2.setTranslationY(fFloatValue);
                            c333460CvV2.v = Float.valueOf(fFloatValue);
                        }
                    }
                }
            }

            @Override // X.AbstractC333320CvH
            public final void LIZLLL(boolean z) {
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("-----xias");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("isShow: ");
                sb.append(z);
                ILogger.DefaultImpls.e$default(eCLoggerTag, StringBuilderCache.release(sb), null, 2, null);
                if (z) {
                    C333460CvV c333460CvV = this.LIZJ;
                    if (!c333460CvV.o) {
                        if (!c333460CvV.q) {
                            c333460CvV.q = true;
                            if (!c333460CvV.a.checkBubbleShow(TabIndicator.LJIILL)) {
                                C333460CvV c333460CvV2 = this.LIZJ;
                                TimonTransmit.android_view_View_postDelayed(c333460CvV2, c333460CvV2.w, C333150Cv0.LIZLLL * 1000);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (c333460CvV.p) {
                        return;
                    }
                    c333460CvV.LIZIZ();
                    return;
                }
                ValueAnimator valueAnimator = this.LIZJ.l;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimator2 = this.LIZJ.f1477m;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                ValueAnimator valueAnimator3 = this.LIZJ.n;
                if (valueAnimator3 != null) {
                    valueAnimator3.cancel();
                }
                C333460CvV c333460CvV3 = this.LIZJ;
                if (c333460CvV3 != null) {
                    TimonTransmit.android_view_View_removeCallbacks(c333460CvV3, c333460CvV3.w);
                }
                this.LIZJ.LIZIZ();
            }
        };
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        TimonTransmit.android_view_View_removeCallbacks(this, this.w);
        ValueAnimator valueAnimator = this.l;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.f1477m;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        ValueAnimator valueAnimator3 = this.n;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        super.onDetachedFromWindow();
    }

    public final void LIZIZ() {
        ViewGroup.LayoutParams layoutParams;
        int iLIZ = C357840Dtj.LIZ(12);
        ImageView imageView = this.f;
        if (imageView != null && (layoutParams = imageView.getLayoutParams()) != null) {
            layoutParams.width = iLIZ;
            layoutParams.height = iLIZ;
            ImageView imageView2 = this.f;
            if (imageView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, layoutParams);
            }
        }
        TextView textView = this.g;
        if (textView != null) {
            textView.setText("找同款");
        }
        TextView textView2 = this.g;
        if (textView2 != null) {
            textView2.setTextSize(1, 10.0f);
        }
        ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.width = this.i;
            layoutParams2.height = this.k;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams2);
        }
        int i = this.f1478t;
        setPadding(i, 0, i, 0);
        Float f = this.v;
        if (f != null) {
            setTranslationY((f.floatValue() + x) - this.k);
        }
        this.p = true;
        this.a.onShowAnimEnd(State.SHOW);
    }

    public final void setBubbleIsShown(boolean z) {
        this.e = z;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (i == 0) {
            InterfaceC333270CvC interfaceC333270CvC = this.a;
            int i2 = TabIndicator.LJIILJJIL;
            if (interfaceC333270CvC.checkBubbleShow(TabIndicator.LJIILL)) {
                LIZIZ();
            }
        }
        super.setVisibility(i);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea13.gal.w.FindSimilarLayoutV2", "com_bytedance_android_shopping_anchorv4_voavhs_headv2_gallery_widget_FindSimilarLayoutV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.d) {
            this.b.setColor(1461065763);
            float height = getHeight() / 2.0f;
            float dpFloat = DimensUtilKt.getDpFloat(Double.valueOf(0.5d));
            this.b.setStyle(Paint.Style.FILL);
            this.c.set(0.0f, 0.0f, getWidth(), getHeight());
            this.c.inset(dpFloat, dpFloat);
            canvas.drawRoundRect(this.c, height, height, this.b);
            this.c.set(0.0f, 0.0f, getWidth(), getHeight());
            this.b.setStrokeWidth(dpFloat);
            this.b.setStyle(Paint.Style.STROKE);
            this.b.setColor(536870911);
            canvas.drawRoundRect(this.c, height, height, this.b);
        }
        super.dispatchDraw(canvas);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v48, types: [X.0CvW] */
    public C333460CvV(FragmentActivity context, InterfaceC333270CvC callback) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = callback;
        Paint paint = new Paint(1);
        paint.setColor(1461065763);
        paint.setStyle(Paint.Style.FILL);
        this.b = paint;
        this.c = new RectF();
        int iLIZ = C357840Dtj.LIZ(153);
        int iLIZ2 = C357840Dtj.LIZ(46);
        this.h = iLIZ2;
        int iLIZ3 = C357840Dtj.LIZ(32);
        int iLIZ4 = C357840Dtj.LIZ(64);
        this.i = iLIZ4;
        this.j = C357840Dtj.LIZ(34);
        this.k = C357840Dtj.LIZ(20);
        float f = iLIZ;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, iLIZ2);
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "ofFloat(...)");
        this.l = valueAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat2, "ofFloat(...)");
        this.f1477m = valueAnimatorOfFloat2;
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(iLIZ3, iLIZ4);
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat3, "ofFloat(...)");
        this.n = valueAnimatorOfFloat3;
        this.r = new PathInterpolator(0.2f, 0.0f, 0.4f, 1.0f);
        int iLIZ5 = C357840Dtj.LIZ(14);
        this.s = iLIZ5;
        this.f1478t = C357840Dtj.LIZ(10);
        int iLIZ6 = C357840Dtj.LIZ(18);
        this.u = iLIZ6;
        setOrientation(0);
        setGravity(17);
        setPadding(iLIZ5, 0, iLIZ5, 0);
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(R.drawable.__res_0x7f080430);
        addView(imageView, new LinearLayout.LayoutParams(iLIZ6, iLIZ6));
        TextView textView = new TextView(context);
        this.g = textView;
        textView.setText("找图片同款商品");
        textView.setTextColor(-1);
        textView.setSingleLine();
        textView.setTextSize(1, 15.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = C357840Dtj.LIZ(2);
        addView(textView, layoutParams);
        LIZ(valueAnimatorOfFloat, new ALambdaS891S0100000_7(this, 257), new ALambdaS838S0100000_7(this, 469));
        LIZ(valueAnimatorOfFloat2, new ALambdaS891S0100000_7(this, 258), new ALambdaS838S0100000_7(this, 470));
        LIZ(valueAnimatorOfFloat3, new ALambdaS891S0100000_7(this, 259), new ALambdaS838S0100000_7(this, 471));
        float f2 = this.d ? 1.0f : 0.0f;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).setAlpha(f2);
        }
        this.w = new Runnable() { // from class: X.0CvW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ECSPService.INSTANCE.setLong("anchor_v4_find_similar_button_last_show_time", System.currentTimeMillis() / 1000);
                C333460CvV c333460CvV = this.a;
                c333460CvV.o = true;
                c333460CvV.setBubbleIsShown(true);
                ValueAnimator valueAnimator = this.a.l;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
            }
        };
    }

    public final void LIZ(ValueAnimator valueAnimator, Function1<? super Float, Unit> function1, final Function0<Unit> function0) {
        if (valueAnimator != null) {
            valueAnimator.setDuration(260L);
            valueAnimator.setInterpolator(this.r);
            valueAnimator.addUpdateListener(new AUListenerS189S0100000_1(function1, 58));
            TimonTransmit.android_animation_Animator_addListener(valueAnimator, new Animator.AnimatorListener() { // from class: X.0CvX
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.LIZIZ();
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    function0.invoke();
                }
            });
        }
    }
}
