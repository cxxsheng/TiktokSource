package com.bytedance.android.livesdk.chatroom.replay.cache.ui.customui;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class CacheProgressBar extends View {
    public float a;
    public float b;
    public boolean c;
    public float d;
    public final Paint e;
    public final Paint f;
    public final Paint g;
    public final RectF h;
    public final RectF i;

    public final void setBarRadius(float f) {
        this.d = f;
        invalidate();
    }

    public final void setProgressRange(float f) {
        this.b = f;
        invalidate();
    }

    public final void setCurrentProgress(float f) {
        if (f < 0.0f) {
            return;
        }
        this.a = f;
        invalidate();
    }

    public final void setBarBgColor(int i) {
        if (this.e.getColor() != i) {
            this.e.setColor(i);
            invalidate();
        }
    }

    public final void setBarStartColor(int i) {
        if (this.g.getColor() != i) {
            this.g.setColor(i);
            invalidate();
        }
    }

    public final void setBarStopColor(int i) {
        if (this.f.getColor() != i) {
            this.f.setColor(i);
            invalidate();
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.ca.ui.customui.CacheProgressBar", "com_bytedance_android_livesdk_chatroom_replay_cache_ui_customui_CacheProgressBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        RectF rectF = this.h;
        rectF.left = 0.0f;
        rectF.right = getWidth();
        RectF rectF2 = this.h;
        rectF2.top = 0.0f;
        rectF2.bottom = getHeight();
        RectF rectF3 = this.h;
        float f = this.d;
        canvas.drawRoundRect(rectF3, f, f, this.e);
        RectF rectF4 = this.i;
        rectF4.left = 0.0f;
        rectF4.right = (this.a / this.b) * getWidth();
        RectF rectF5 = this.i;
        rectF5.top = 0.0f;
        rectF5.bottom = getHeight();
        RectF rectF6 = this.i;
        float f2 = this.d;
        if (this.c) {
            paint = this.f;
        } else {
            paint = this.g;
        }
        canvas.drawRoundRect(rectF6, f2, f2, paint);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CacheProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = 100.0f;
        this.d = 1.0f;
        this.e = new Paint();
        this.f = new Paint();
        this.g = new Paint();
        this.h = new RectF();
        this.i = new RectF();
    }
}
