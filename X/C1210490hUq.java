package X;

import Y.AUListenerS211S0100000_26;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0hUq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1210490hUq extends FrameLayout implements InterfaceC1209740hTd {
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;
    public ValueAnimator e;
    public int f;

    public final void setEnableFirstAnmTransition(boolean z) {
        this.b = z;
    }

    public final void setEnableHeightReduceTransition(boolean z) {
        this.c = z;
    }

    public final void LIZIZ(int i) {
        getLayoutParams().height = i;
        requestLayout();
    }

    @Override // X.InterfaceC1209740hTd
    public void setFixedHeightEnable(boolean z) {
        ValueAnimator valueAnimator;
        this.d = z;
        if (z && (valueAnimator = this.e) != null) {
            valueAnimator.cancel();
        }
    }

    public final void setEnableAnimation(boolean z) {
        this.a = z;
        if (!z) {
            ValueAnimator valueAnimator = this.e;
            if (valueAnimator != null) {
                valueAnimator.end();
            }
            this.e = null;
            if (this.d) {
                return;
            }
            LIZIZ(-2);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.con.car.ba.AnimatedFrameLayout", "com_ss_android_ugc_aweme_search_ai_specificbiz_container_card_base_AnimatedFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1210490hUq(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LIZ(int i, int i2) {
        if (i == -1) {
            if (this.b) {
                LIZIZ(0);
                LIZ(0, i2);
                return;
            } else {
                LIZIZ(i2);
                return;
            }
        }
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        LIZIZ(i);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(getHeight(), i2);
        valueAnimatorOfInt.setDuration(300L);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS211S0100000_26(this, 22));
        valueAnimatorOfInt.start();
        this.e = valueAnimatorOfInt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1210490hUq(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = true;
        this.f = -1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.0hUs
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                final C1210490hUq c1210490hUq = this.a;
                if (!c1210490hUq.d) {
                    TimonTransmit.android_view_View_post(c1210490hUq, new Runnable() { // from class: X.0hUr
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                            C1210490hUq c1210490hUq2;
                            int i2;
                            C1210490hUq c1210490hUq3 = c1210490hUq;
                            if (c1210490hUq3.d || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(c1210490hUq3, 0)) == null) {
                                return;
                            }
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.measure(View.MeasureSpec.makeMeasureSpec(c1210490hUq.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
                            int measuredHeight = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight();
                            if (measuredHeight > 0 && measuredHeight != (i2 = (c1210490hUq2 = c1210490hUq).f)) {
                                c1210490hUq2.f = measuredHeight;
                                if (c1210490hUq2.a) {
                                    if (i2 >= measuredHeight && !c1210490hUq2.c) {
                                        c1210490hUq2.LIZIZ(measuredHeight);
                                    } else {
                                        c1210490hUq2.LIZ(i2, measuredHeight);
                                    }
                                }
                            }
                        }
                    });
                }
                OnPreDrawLancet.cancelCount = 0;
                return true;
            }
        });
    }
}
