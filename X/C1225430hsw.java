package X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import androidx.appcompat.content.res.AppCompatResources;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.llm.assist.PrinterTextView;
import com.ss.android.ugc.aweme.feed.llm.assist.RAKeyWordsListView;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.0hsw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1225430hsw extends FrameLayout implements C1ET8 {
    public final C1225440hsx a;
    public int b;
    public final Rect c;
    public final Rect d;
    public final PrinterTextView e;
    public final RAKeyWordsListView f;

    @Override // X.C1ET8
    public final void LIZIZ() {
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        this.a.a.draw(canvas);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable who) {
        Intrinsics.checkNotNullParameter(who, "who");
        super.verifyDrawable(who);
        return Intrinsics.areEqual(who, this.a.a);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.llm.ass36.AnimPrintContainerLayout", "com_ss_android_ugc_aweme_feed_llm_assist_AnimPrintContainerLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1225430hsw(Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Rect rect = new Rect();
        this.c = rect;
        this.d = new Rect();
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0923, this);
        setWillNotDraw(false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.yca);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        PrinterTextView printerTextView = (PrinterTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.e = printerTextView;
        printerTextView.LJIJJLI(this);
        float f = 16;
        float f2 = 12;
        setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nw__res_0x7f0a5d21);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.f = (RAKeyWordsListView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Drawable drawable = AppCompatResources.getDrawable(context, R.drawable.__res_0x7f0814e1);
        this.a = new C1225440hsx(this, drawable == null ? new GradientDrawable() : drawable);
        setBackground(null);
        rect.set(0, 0, getPaddingStart() + getPaddingEnd(), getPaddingTop() + getPaddingBottom());
    }

    @Override // X.C1ET8
    public final void LIZ(int i, int i2) {
        LJ(i, i2, 0L, false);
    }

    @Override // X.C1ET8
    public final void LIZJ(int i, int i2) {
        if (this.b == 1) {
            LJ(i, i2, 30L, true);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.b == 0) {
            LJ((getMeasuredWidth() - getPaddingStart()) - getPaddingEnd(), (getMeasuredHeight() - getPaddingBottom()) - getPaddingTop(), 0L, false);
        }
    }

    @Override // X.C1ET8
    public final void LIZLLL(int i, int i2) {
        final long j;
        List<C1ETO> list;
        if (this.b == 1) {
            LJ(i, i2, 0L, false);
            final RAKeyWordsListView rAKeyWordsListView = this.f;
            AnimatorSet animatorSet = rAKeyWordsListView.c;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            rAKeyWordsListView.c = null;
            C1ETW c1etw = rAKeyWordsListView.a;
            if (c1etw != null && (list = c1etw.f) != null && list.isEmpty()) {
                j = 0;
            } else {
                rAKeyWordsListView.c = new AnimatorSet();
                int childCount = rAKeyWordsListView.getChildCount();
                long j2 = 150;
                for (int i3 = 0; i3 < childCount; i3++) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(rAKeyWordsListView, i3);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "getChildAt(...)");
                    if (ViewExtensionsKt.isVisibile(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(rAKeyWordsListView, i3);
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.setAlpha(0.0f);
                        ViewPropertyAnimator viewPropertyAnimatorAnimate = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.animate();
                        viewPropertyAnimatorAnimate.setDuration(160L);
                        viewPropertyAnimatorAnimate.alpha(1.0f);
                        viewPropertyAnimatorAnimate.setStartDelay(j2);
                        j2 += 120;
                        viewPropertyAnimatorAnimate.start();
                    }
                }
                AnimatorSet animatorSet2 = rAKeyWordsListView.c;
                if (animatorSet2 != null) {
                    TimonTransmit.android_animation_Animator_addListener(animatorSet2, new Animator.AnimatorListener() { // from class: X.08fF
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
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

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                            int childCount2 = rAKeyWordsListView.getChildCount();
                            for (int i4 = 0; i4 < childCount2; i4++) {
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(rAKeyWordsListView, i4);
                                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3, "getChildAt(...)");
                                if (ViewExtensionsKt.isVisibile(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt3)) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(rAKeyWordsListView, i4).setAlpha(1.0f);
                                }
                            }
                        }
                    });
                }
                j = (j2 - 120) + 160;
            }
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "AnimPrintContainerLayout_onPrintStop");
            AsyncStackHandler.postAtFrontOfQueue(transmitHandler, new Runnable() { // from class: X.0hsy
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    boolean z;
                    C1225430hsw c1225430hsw = this.a;
                    int measuredWidth = (c1225430hsw.getMeasuredWidth() - this.a.getPaddingStart()) - this.a.getPaddingEnd();
                    int measuredHeight = (this.a.getMeasuredHeight() - this.a.getPaddingBottom()) - this.a.getPaddingTop();
                    long j3 = j;
                    if (j3 != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c1225430hsw.LJ(measuredWidth, measuredHeight, j3, z);
                }
            });
        }
    }

    public final void LJ(int i, int i2, long j, boolean z) {
        this.d.set(0, 0, i, i2);
        Rect rect = this.d;
        Rect rect2 = this.c;
        rect.right += rect2.width();
        rect.bottom += rect2.height();
        C1225440hsx c1225440hsx = this.a;
        int iWidth = this.d.width();
        int iHeight = this.d.height();
        c1225440hsx.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setDestBounds width=");
        sb.append(iWidth);
        sb.append(",height=");
        sb.append(iHeight);
        sb.append(",needAnim=");
        sb.append(z);
        sb.append(",duration=");
        sb.append(j);
        C1225470ht0.LIZ("AnimGradientDrawable", StringBuilderCache.release(sb));
        if (z) {
            C1225460hsz c1225460hsz = c1225440hsx.c;
            if (c1225460hsz != null) {
                c1225460hsz.cancel();
            }
            C1225460hsz c1225460hsz2 = new C1225460hsz(c1225440hsx.a.getBounds().width(), iWidth, c1225440hsx.a.getBounds().height(), iHeight);
            c1225460hsz2.setFloatValues(0.0f, 1.0f);
            c1225460hsz2.setDuration(j);
            TimonTransmit.android_animation_Animator_addListener(c1225460hsz2, c1225440hsx);
            c1225460hsz2.addUpdateListener(c1225440hsx);
            c1225460hsz2.start();
            c1225440hsx.c = c1225460hsz2;
            return;
        }
        C1225460hsz c1225460hsz3 = c1225440hsx.c;
        if (c1225460hsz3 != null) {
            c1225460hsz3.cancel();
        }
        c1225440hsx.c = null;
        c1225440hsx.a.setBounds(0, 0, iWidth, iHeight);
        c1225440hsx.b.invalidate();
    }
}
