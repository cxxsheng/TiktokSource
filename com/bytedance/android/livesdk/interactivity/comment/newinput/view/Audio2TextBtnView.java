package com.bytedance.android.livesdk.interactivity.comment.newinput.view;

import X.C0XNL;
import X.C1621630sBy;
import X.InterfaceC1394790mI6;
import X.RunnableC1394780mI5;
import Y.AUListenerS224S0200000_29;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.interactivity.comment.newinput.view.Audio2TextBtnView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class Audio2TextBtnView extends View {
    public final float a;
    public final float b;
    public final long c;
    public InterfaceC1394790mI6 d;
    public int e;
    public final Paint f;
    public final Paint g;
    public final Drawable h;
    public int i;
    public final ValueAnimator j;
    public final RunnableC1394780mI5 k;

    public final InterfaceC1394790mI6 getListener() {
        return this.d;
    }

    public final void LIZ() {
        this.e = 2;
        ValueAnimator valueAnimator = this.j;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.i = (int) this.a;
        invalidate();
    }

    public final void setListener(InterfaceC1394790mI6 interfaceC1394790mI6) {
        this.d = interfaceC1394790mI6;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float width = canvas.getWidth() / 2;
        if (this.e != 2) {
            canvas.drawCircle(width, width, this.i, this.f);
            canvas.drawCircle(width, width, this.b, this.g);
        }
        Drawable drawable = this.h;
        if (drawable != null) {
            drawable.draw(canvas);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Integer numValueOf;
        if (motionEvent != null) {
            numValueOf = Integer.valueOf(motionEvent.getAction());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == 0) {
                MainThreadPostUtils.LIZLLL(this.k);
                MainThreadPostUtils.LIZJ(this.k, this.c);
            } else if (numValueOf.intValue() == 1) {
                MainThreadPostUtils.LIZLLL(this.k);
                LIZ();
                InterfaceC1394790mI6 interfaceC1394790mI6 = this.d;
                if (interfaceC1394790mI6 != null) {
                    interfaceC1394790mI6.LIZJ(motionEvent);
                }
            } else if (numValueOf.intValue() != 2 && numValueOf.intValue() == 3) {
                MainThreadPostUtils.LIZLLL(this.k);
                LIZ();
                InterfaceC1394790mI6 interfaceC1394790mI62 = this.d;
                if (interfaceC1394790mI62 != null) {
                    interfaceC1394790mI62.LIZIZ();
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.new18.v.Audio2TextBtnView", "com_bytedance_android_livesdk_interactivity_comment_newinput_view_Audio2TextBtnView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0mI5] */
    public Audio2TextBtnView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 60.0f;
        this.b = 79.0f;
        this.c = 200L;
        this.e = 2;
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(C1621630sBy.LJ(R.color.__res_0x7f0621fd));
        this.f = paint;
        Paint paint2 = new Paint();
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(UtilityKotlinExtentionsKt.LJIIJ(1));
        paint2.setColor(C1621630sBy.LJ(R.color.__res_0x7f0621fd));
        this.g = paint2;
        Drawable drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086d46);
        if (drawableLJIIJJI != null) {
            int i = (int) (79.0f - 60.0f);
            int i2 = ((int) (2 * 60.0f)) + i;
            drawableLJIIJJI.setBounds(i, i, i2, i2);
        } else {
            drawableLJIIJJI = null;
        }
        this.h = drawableLJIIJJI;
        this.i = (int) 60.0f;
        this.k = new Runnable() { // from class: X.0mI5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Audio2TextBtnView audio2TextBtnView = this.a;
                audio2TextBtnView.e = 1;
                Drawable drawable = audio2TextBtnView.h;
                if (drawable != null) {
                    float f = audio2TextBtnView.b;
                    float f2 = audio2TextBtnView.a;
                    int i3 = (int) (f - f2);
                    int i4 = ((int) (f2 * 2)) + i3;
                    drawable.setBounds(i3, i3, i4, i4);
                }
                ValueAnimator valueAnimator = audio2TextBtnView.j;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                InterfaceC1394790mI6 listener = this.a.getListener();
                if (listener != null) {
                    listener.LIZ();
                }
            }
        };
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040713, R.attr.__res_0x7f04097f});
        if (typedArrayObtainStyledAttributes != null) {
            float dimension = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
            this.a = dimension;
            float dimension2 = typedArrayObtainStyledAttributes.getDimension(1, 0.0f);
            this.b = dimension2;
            if (drawableLJIIJJI != null) {
                int i3 = (int) (dimension2 - dimension);
                int i4 = ((int) (2 * dimension)) + i3;
                drawableLJIIJJI.setBounds(i3, i3, i4, i4);
            }
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt((int) dimension, (int) dimension2);
            valueAnimatorOfInt.setDuration(500L);
            valueAnimatorOfInt.setRepeatCount(-1);
            valueAnimatorOfInt.setRepeatMode(2);
            valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
            valueAnimatorOfInt.addUpdateListener(new AUListenerS224S0200000_29(valueAnimatorOfInt, this, 12));
            this.j = valueAnimatorOfInt;
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
