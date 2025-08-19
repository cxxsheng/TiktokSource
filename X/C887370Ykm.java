package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.alibaba.android.vlayout.graduallyrender.GraduallyRenderCard;
import com.alibaba.android.vlayout.graduallyrender.GraduallyRenderCardRoot;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ykm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C887370Ykm extends LinearLayout implements InterfaceC881400Yb9, GraduallyRenderCardRoot, C0YN3, InterfaceC872210Y3k {
    public InterfaceC887040YkF a;
    public InterfaceC887040YkF b;
    public boolean c;
    public final Lazy d;
    public C0ZHL e;
    public final Lazy f;

    public final boolean getInterceptTouchEvent() {
        return this.c;
    }

    @Override // X.InterfaceC872210Y3k
    public C0ZHL getModuleContext() {
        return this.e;
    }

    public final InterfaceC887040YkF getOnDispatchTouchEventListener() {
        return this.a;
    }

    public final InterfaceC887040YkF getOnDispatchTouchEventListenerForDouble() {
        return this.b;
    }

    public final C0ZHL get_moduleContext() {
        return this.e;
    }

    @Override // com.alibaba.android.vlayout.graduallyrender.GraduallyRenderCardRoot
    public GraduallyRenderCard getGraduallyRenderCard() {
        return getCard();
    }

    private final GraduallyRenderCard getCard() {
        return (GraduallyRenderCard) this.f.getValue();
    }

    private final View getRoundCornerMask() {
        return (View) this.d.getValue();
    }

    private final boolean getShouldAddCornerMask() {
        if (getRoundCornerMask().getBackground() != null) {
            return true;
        }
        return false;
    }

    public final void setInterceptTouchEvent(boolean z) {
        this.c = z;
    }

    public final void setOnDispatchTouchEventListener(InterfaceC887040YkF interfaceC887040YkF) {
        this.a = interfaceC887040YkF;
    }

    public final void setOnDispatchTouchEventListenerForDouble(InterfaceC887040YkF interfaceC887040YkF) {
        this.b = interfaceC887040YkF;
    }

    public final void set_moduleContext(C0ZHL c0zhl) {
        this.e = c0zhl;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        InterfaceC887040YkF interfaceC887040YkF = this.a;
        if (interfaceC887040YkF != null) {
            interfaceC887040YkF.onDispatchTouchEvent(ev);
        }
        InterfaceC887040YkF interfaceC887040YkF2 = this.b;
        if (interfaceC887040YkF2 != null) {
            interfaceC887040YkF2.onDispatchTouchEvent(ev);
        }
        return super.dispatchTouchEvent(ev);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C887370Ykm(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.d = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS852S0100000_21(context, 589));
        this.f = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS852S0100000_21(this, 588));
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEvent;
        if (this.c) {
            zOnInterceptTouchEvent = true;
        } else {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mix1.MixWrapContentLayout", "com_ss_android_ugc_aweme_discover_ui_feedcontainer_mix_MixWrapContentLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mix1.MixWrapContentLayout", "com_ss_android_ugc_aweme_discover_ui_feedcontainer_mix_MixWrapContentLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (getShouldAddCornerMask() && getRoundCornerMask().getParent() != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, getRoundCornerMask());
        }
        super.onMeasure(i, i2);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        C887380Ykn c887380Ykn;
        super.onLayout(z, i, i2, i3, i4);
        if (getShouldAddCornerMask()) {
            if (getRoundCornerMask().getParent() == null) {
                addView(getRoundCornerMask());
            }
            getRoundCornerMask().measure(View.MeasureSpec.makeMeasureSpec(getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getHeight(), 1073741824));
            Drawable background = getRoundCornerMask().getBackground();
            if ((background instanceof C887380Ykn) && (c887380Ykn = (C887380Ykn) background) != null) {
                c887380Ykn.LIZIZ.LIZIZ(getRoundCornerMask().getMeasuredWidth(), getRoundCornerMask().getMeasuredHeight());
            }
            getRoundCornerMask().layout(getPaddingLeft(), getPaddingTop(), getPaddingLeft() + getWidth(), getPaddingTop() + getHeight());
        }
    }

    @Override // X.C0YN3
    public final void LIZ(int i, float f, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        C887390Yko c887390Yko = new C887390Yko();
        c887390Yko.LIZIZ(f, f);
        c887390Yko.LIZ(i);
        if (c887390Yko.LJFF != z) {
            c887390Yko.LJFF = z;
            z5 = true;
        } else {
            z5 = false;
        }
        if (c887390Yko.LJI != z2) {
            c887390Yko.LJI = z2;
            z5 = true;
        }
        if (c887390Yko.LJII != z3) {
            c887390Yko.LJII = z3;
            z5 = true;
        }
        if (c887390Yko.LJIIIIZZ != z4) {
            c887390Yko.LJIIIIZZ = z4;
        } else {
            if (z5) {
            }
            getRoundCornerMask().setBackground(c887390Yko);
        }
        c887390Yko.LIZJ = true;
        c887390Yko.invalidateSelf();
        getRoundCornerMask().setBackground(c887390Yko);
    }
}
