package com.bytedance.android.livesdk.interactivity.comment.newinput.view;

import X.C0XNL;
import X.C1621630sBy;
import X.InterfaceC671220QEj;
import X.RunnableC671210QEi;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.interactivity.comment.newinput.view.AudioRecordBtnView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class AudioRecordBtnView extends View {
    public InterfaceC671220QEj a;
    public boolean b;
    public final int c;
    public final long d;
    public int e;
    public final Paint f;
    public final Paint g;
    public final Drawable h;
    public int i;
    public final ValueAnimator j;
    public final RunnableC671210QEi k;

    public final InterfaceC671220QEj getListener() {
        return this.a;
    }

    public final void LIZ() {
        this.e = 2;
        this.j.cancel();
        this.i = C1621630sBy.LIZJ(60.0f);
        invalidate();
    }

    public final void setListener(InterfaceC671220QEj interfaceC671220QEj) {
        this.a = interfaceC671220QEj;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float width = canvas.getWidth() / 2;
        if (this.e != 2) {
            canvas.drawCircle(width, width, this.i, this.f);
            canvas.drawCircle(width, width, (int) UtilityKotlinExtentionsKt.LJIIIZ(79.0f), this.g);
        }
        Drawable drawable = this.h;
        if (drawable != null) {
            drawable.draw(canvas);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Integer numValueOf;
        boolean z;
        if (motionEvent != null) {
            numValueOf = Integer.valueOf(motionEvent.getAction());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == 0) {
                MainThreadPostUtils.LIZLLL(this.k);
                MainThreadPostUtils.LIZJ(this.k, this.d);
            } else if (numValueOf.intValue() == 1) {
                MainThreadPostUtils.LIZLLL(this.k);
                LIZ();
                InterfaceC671220QEj interfaceC671220QEj = this.a;
                if (interfaceC671220QEj != null) {
                    interfaceC671220QEj.LIZJ(motionEvent);
                }
            } else if (numValueOf.intValue() == 2) {
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, iArr);
                int i = iArr[0];
                int i2 = iArr[1];
                if (motionEvent.getRawX() >= i && motionEvent.getRawX() <= i + getWidth() && motionEvent.getRawY() >= i2 - this.c && motionEvent.getRawY() <= i2 + getHeight() + this.c) {
                    z = true;
                } else {
                    z = false;
                }
                if (z != this.b) {
                    this.b = z;
                    if (z) {
                        InterfaceC671220QEj interfaceC671220QEj2 = this.a;
                        if (interfaceC671220QEj2 != null) {
                            interfaceC671220QEj2.LIZLLL(false);
                        }
                    } else {
                        InterfaceC671220QEj interfaceC671220QEj3 = this.a;
                        if (interfaceC671220QEj3 != null) {
                            interfaceC671220QEj3.LIZLLL(true);
                        }
                    }
                }
            } else if (numValueOf.intValue() == 3) {
                MainThreadPostUtils.LIZLLL(this.k);
                this.b = true;
                LIZ();
                InterfaceC671220QEj interfaceC671220QEj4 = this.a;
                if (interfaceC671220QEj4 != null) {
                    interfaceC671220QEj4.LIZIZ();
                }
            }
        }
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(true, motionEvent, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.new18.v.AudioRecordBtnView", "com_bytedance_android_livesdk_interactivity_comment_newinput_view_AudioRecordBtnView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.0QEi] */
    public AudioRecordBtnView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = true;
        this.c = 50;
        this.d = 200L;
        this.e = 2;
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(C1621630sBy.LJ(R.color.__res_0x7f0621fe));
        this.f = paint;
        Paint paint2 = new Paint();
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(UtilityKotlinExtentionsKt.LJIIJ(1));
        paint2.setColor(C1621630sBy.LJ(R.color.__res_0x7f0621fe));
        this.g = paint2;
        Drawable drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086d49);
        if (drawableLJIIJJI != null) {
            int iLIZJ = C1621630sBy.LIZJ(19.0f);
            int iLIZJ2 = C1621630sBy.LIZJ(120.0f) + iLIZJ;
            drawableLJIIJJI.setBounds(iLIZJ, iLIZJ, iLIZJ2, iLIZJ2);
        } else {
            drawableLJIIJJI = null;
        }
        this.h = drawableLJIIJJI;
        this.i = C1621630sBy.LIZJ(60.0f);
        final ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(C1621630sBy.LIZJ(60.0f), C1621630sBy.LIZJ(79.0f));
        valueAnimatorOfInt.setDuration(500L);
        valueAnimatorOfInt.setRepeatCount(-1);
        valueAnimatorOfInt.setRepeatMode(2);
        valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0QEh
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Intrinsics.checkNotNullParameter(it, "it");
                AudioRecordBtnView audioRecordBtnView = this.a;
                Object animatedValue = valueAnimatorOfInt.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                audioRecordBtnView.i = ((Integer) animatedValue).intValue();
                this.a.invalidate();
            }
        });
        this.j = valueAnimatorOfInt;
        this.k = new Runnable() { // from class: X.0QEi
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AudioRecordBtnView audioRecordBtnView = this.a;
                audioRecordBtnView.e = 1;
                audioRecordBtnView.j.start();
                InterfaceC671220QEj listener = this.a.getListener();
                if (listener != null) {
                    listener.LIZ();
                }
            }
        };
    }
}
