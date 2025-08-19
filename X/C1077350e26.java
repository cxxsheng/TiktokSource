package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dsp.playpage.widget.custom.ViewTooltip;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e26, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public class C1077350e26 extends ConstraintLayout {
    public final HandlerC1077370e28 a;
    public int b;
    public Window c;
    public int d;
    public FrameLayout e;
    public View f;
    public View g;
    public TextView h;
    public ViewTooltip.Position i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public long f2918m;
    public InterfaceC1077380e29 n;
    public Rect o;
    public int p;
    public final float q;
    public volatile boolean r;

    public final void setListenerDisplay(InterfaceC1077340e25 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    public final FrameLayout getContentView() {
        return this.e;
    }

    public final View getDownIcon$aweme_dsp_impl_release() {
        return this.g;
    }

    public final float getIconMinMarginEdge() {
        return this.q;
    }

    public final boolean getMIsShowing() {
        return this.r;
    }

    public final View getUpIcon$aweme_dsp_impl_release() {
        return this.f;
    }

    public final Window getWindow() {
        return this.c;
    }

    public final void H1() {
        float fCenterX;
        int i = C774390UJe.LIZ[this.i.ordinal()];
        float fCenterX2 = 0.0f;
        if (i != 1) {
            if (i == 2) {
                Rect rect = this.o;
                if (rect != null) {
                    fCenterX = rect.centerX();
                } else {
                    fCenterX = 0.0f;
                }
                setPivotX(fCenterX - (this.g.getWidth() / 2.0f));
                setPivotY(0.0f);
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        Rect rect2 = this.o;
        if (rect2 != null) {
            fCenterX2 = rect2.centerX();
        }
        setPivotX(fCenterX2 - (this.g.getWidth() / 2.0f));
        setPivotY(getHeight());
    }

    public final void setAutoHide(boolean z) {
        this.l = z;
    }

    public final void setClickToHide(boolean z) {
        this.j = z;
    }

    public final void setDistanceWithView(int i) {
        this.p = i;
    }

    public final void setDuration(long j) {
        this.f2918m = j;
    }

    public final void setMIsShowing(boolean z) {
        this.r = z;
    }

    public final void setTouchOutsideClose(boolean z) {
        this.k = z;
    }

    public final void setWindow(Window window) {
        this.c = window;
    }

    public final void setContentBackgroundDrawable(Drawable drawable) {
        this.e.setBackground(drawable);
    }

    public final void setContentView(FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(frameLayout, "<set-?>");
        this.e = frameLayout;
    }

    public final void setDownIcon$aweme_dsp_impl_release(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.g = view;
    }

    public final void setListenerHide(InterfaceC1077380e29 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.n = listener;
    }

    public final void setTipTextBackgroundDrawable(Drawable drawable) {
        TextView textView = this.h;
        if (textView != null) {
            textView.setBackground(drawable);
        }
    }

    public final void setUpIcon$aweme_dsp_impl_release(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.f = view;
    }

    public final void setColor(int i) {
        TextView textView = this.h;
        if (textView != null) {
            textView.setTextColor(i);
        }
        postInvalidate();
    }

    public final void setMaxLines(int i) {
        TextView textView = this.h;
        if (textView != null) {
            textView.setMaxLines(i);
        }
        postInvalidate();
    }

    public final void setText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        TextView textView = this.h;
        if (textView != null) {
            textView.setText(text);
        }
        postInvalidate();
    }

    public final void setContentMargin(int i) {
        ViewGroup.LayoutParams layoutParams = this.e.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.leftMargin = i;
        marginLayoutParams.rightMargin = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.e, marginLayoutParams);
        this.b = i;
    }

    public final void setCustomView(View customView) {
        Intrinsics.checkNotNullParameter(customView, "customView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.e);
        this.h = null;
        this.e.addView(customView, -2, -2);
    }

    public final void D1(Rect rect) {
        setupPosition(rect);
        H1();
        if (!this.r) {
            this.r = true;
            Window window = this.c;
            if (window != null) {
                C566960M5j.LIZ(true, window, this, new AnimatorListenerAdapter() { // from class: X.0QTG
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        this.a.getClass();
                    }
                });
            }
        }
        if (this.l) {
            sendEmptyMessageDelayed(1, this.f2918m);
        }
    }

    public final void E1(final ViewTooltip.HideReason hideReason) {
        Intrinsics.checkNotNullParameter(hideReason, "hideReason");
        QmiHandler.removeMessages2(this.a, 1);
        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: X.0e27
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                C1077350e26 c1077350e26 = this.a;
                InterfaceC1077380e29 interfaceC1077380e29 = c1077350e26.n;
                if (interfaceC1077380e29 != null) {
                    interfaceC1077380e29.LIZ(c1077350e26, hideReason);
                }
                C1077350e26 c1077350e262 = this.a;
                if (c1077350e262.getParent() != null && c1077350e262.getParent().getParent() != null) {
                    ViewParent parent = c1077350e262.getParent().getParent();
                    Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                    Object parent2 = c1077350e262.getParent();
                    Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.ViewGroup");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, (View) parent2);
                }
            }
        };
        H1();
        if (this.r) {
            this.r = false;
            Window window = this.c;
            if (window != null) {
                C566960M5j.LIZ(false, window, this, animatorListenerAdapter);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla9.w.cus2.ViewTooltip$TooltipView", "com_ss_android_ugc_aweme_dsp_playpage_widget_custom_ViewTooltip$TooltipView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setContentLayoutGravity(int r5) {
        /*
            r4 = this;
            r4.d = r5
            android.widget.FrameLayout r0 = r4.e
            android.view.ViewGroup$LayoutParams r3 = r0.getLayoutParams()
            java.lang.String r0 = "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r0)
            androidx.constraintlayout.widget.ConstraintLayout$LayoutParams r3 = (androidx.constraintlayout.widget.ConstraintLayout.LayoutParams) r3
            r0 = 1
            r2 = 2131369174(0x7f0a1cd6, float:1.8358319E38)
            if (r5 == r0) goto L3a
            r0 = 3
            r1 = -1
            if (r5 == r0) goto L35
            r0 = 5
            if (r5 == r0) goto L30
            r0 = 17
            if (r5 == r0) goto L3a
            r0 = 8388611(0x800003, float:1.1754948E-38)
            if (r5 == r0) goto L35
            r0 = 8388613(0x800005, float:1.175495E-38)
            if (r5 == r0) goto L30
        L2a:
            android.widget.FrameLayout r0 = r4.e
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r0, r3)
            return
        L30:
            r3.startToStart = r1
            r3.endToEnd = r2
            goto L2a
        L35:
            r3.startToStart = r2
            r3.endToEnd = r1
            goto L2a
        L3a:
            r3.startToStart = r2
            r3.endToEnd = r2
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1077350e26.setContentLayoutGravity(int):void");
    }

    public final void setPosition(ViewTooltip.Position position) {
        Intrinsics.checkNotNullParameter(position, "position");
        this.i = position;
        int i = C774390UJe.LIZ[position.ordinal()];
        if (i != 1) {
            if (i == 2) {
                this.f.setVisibility(0);
                this.g.setVisibility(8);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            this.g.setVisibility(0);
            this.f.setVisibility(8);
        }
        postInvalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1077350e26(Context context) throws Throwable {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0e28
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    super.handleMessage(msg);
                    if (msg.what == 1) {
                        this.r.E1(ViewTooltip.HideReason.AUTO_CLOSE);
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "ViewTooltip$TooltipView_<init>_uiThreadHandler");
        this.a = (HandlerC1077370e28) transmitHandler;
        this.b = (int) UIUtils.dip2Px(context, 12.0f);
        this.d = 8388611;
        this.i = ViewTooltip.Position.BOTTOM;
        this.k = true;
        this.l = true;
        this.f2918m = 2500L;
        this.q = UIUtils.dip2Px(context, 10.0f);
        setWillNotDraw(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d43f1, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vvk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.e = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0l4_res_0x7f0aad4c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0lp_res_0x7f0aad3d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zpi);
        setContentLayoutGravity(this.d);
        setContentMargin(this.b);
        C2189431Afi.LIZLLL(R.color.__res_0x7f0601d2, this.e);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setup(android.graphics.Rect r8) {
        /*
            r7 = this;
            java.lang.String r0 = "anchorViewRect"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>(r8)
            r7.o = r0
            android.graphics.Rect r3 = new android.graphics.Rect
            r3.<init>(r8)
            android.graphics.Rect r6 = new android.graphics.Rect
            r6.<init>()
            android.widget.FrameLayout r0 = r7.e
            r0.getGlobalVisibleRect(r6)
            android.widget.FrameLayout r0 = r7.e
            android.view.ViewGroup$LayoutParams r4 = r0.getLayoutParams()
            int r1 = r7.d
            r0 = 3
            r5 = 1
            if (r1 == r0) goto L57
            r0 = 5
            if (r1 == r0) goto L72
            r0 = 8388611(0x800003, float:1.1754948E-38)
            if (r1 == r0) goto L57
            r0 = 8388613(0x800005, float:1.175495E-38)
            if (r1 == r0) goto L72
        L34:
            r2 = 0
        L35:
            int r1 = r7.getWidth()
            int r0 = r7.b
            int r0 = r0 << r5
            int r1 = r1 - r0
            android.widget.FrameLayout r0 = r7.e
            int r0 = r0.getWidth()
            if (r0 <= r1) goto L55
            r4.width = r1
        L47:
            android.widget.FrameLayout r0 = r7.e
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r0, r4)
            r7.postInvalidate()
            if (r5 != 0) goto L84
            r7.D1(r3)
            return
        L55:
            r5 = r2
            goto L47
        L57:
            int r0 = r6.right
            int r2 = r3.right
            if (r0 >= r2) goto L34
            int r1 = r7.getWidth()
            int r0 = r7.b
            int r1 = r1 - r0
            if (r2 <= r1) goto L6f
            int r1 = r3.right
            int r1 = r1 - r0
        L69:
            int r0 = r6.left
            int r1 = r1 - r0
            r4.width = r1
            goto L82
        L6f:
            int r1 = r3.right
            goto L69
        L72:
            int r0 = r6.left
            int r1 = r3.left
            if (r0 <= r1) goto L34
            int r0 = r7.b
            if (r1 >= r0) goto L7d
            r1 = r0
        L7d:
            int r0 = r6.right
            int r0 = r0 - r1
            r4.width = r0
        L82:
            r2 = 1
            goto L35
        L84:
            android.view.ViewTreeObserver r1 = r7.getViewTreeObserver()
            X.0e1c r0 = new X.0e1c
            r0.<init>()
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1077350e26.setup(android.graphics.Rect):void");
    }

    public final void setupPosition(Rect anchorViewRect) {
        int height;
        float fCenterX;
        int width;
        Intrinsics.checkNotNullParameter(anchorViewRect, "anchorViewRect");
        ViewTooltip.Position position = this.i;
        ViewTooltip.Position position2 = ViewTooltip.Position.BOTTOM;
        if (position == position2) {
            height = (anchorViewRect.bottom + this.p) - (this.f.getHeight() / 2);
            Rect rect = this.o;
            Intrinsics.checkNotNull(rect);
            fCenterX = rect.centerX();
            width = this.f.getWidth();
        } else {
            height = (((anchorViewRect.top - getHeight()) - this.p) + (this.g.getHeight() / 2)) - 1;
            Rect rect2 = this.o;
            Intrinsics.checkNotNull(rect2);
            fCenterX = rect2.centerX();
            width = this.g.getWidth();
        }
        float width2 = fCenterX - (width / 2.0f);
        int i = this.b;
        if (width2 < (i << 1)) {
            width2 += i;
        } else {
            int width3 = getWidth();
            int i2 = this.b;
            if (width2 > width3 - (i2 << 1)) {
                width2 -= i2;
            }
        }
        float f = this.q;
        if (width2 < f) {
            width2 = f;
        } else if (width2 > getWidth() - this.q) {
            width2 = getWidth() - this.q;
        }
        if (this.i == position2) {
            this.f.setTranslationX(width2);
        } else {
            this.g.setTranslationX(width2);
        }
        setTranslationY(height);
    }
}
