package com.bytedance.android.livesdk.chatroom.view;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SharePanelPreviewProgressBar extends View {
    public static final int e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF");
    public float a;
    public float b;
    public final Lazy c;
    public final Paint d;

    private final float getMStrokeWidth() {
        return ((Number) this.c.getValue()).floatValue();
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
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.v.SharePanelPreviewProgressBar", "com_bytedance_android_livesdk_chatroom_view_SharePanelPreviewProgressBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        this.b = (getMeasuredWidth() * this.a) / 100;
        float f = 2;
        float paddingTop = (getPaddingTop() / f) + (getMeasuredHeight() / f);
        canvas.drawLine(0.0f, paddingTop, this.b, paddingTop, this.d);
        float f2 = this.b;
        float mStrokeWidth = getMStrokeWidth() / f;
        canvas.drawArc(new RectF(f2 - mStrokeWidth, paddingTop - mStrokeWidth, f2 + mStrokeWidth, paddingTop + mStrokeWidth), -90.0f, 180.0f, true, this.d);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharePanelPreviewProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(context, 18));
        Paint paint = new Paint(1);
        paint.setAlpha(255);
        paint.setStrokeWidth(getMStrokeWidth());
        paint.setColor(e);
        this.d = paint;
    }
}
