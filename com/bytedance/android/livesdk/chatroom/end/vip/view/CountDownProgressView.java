package com.bytedance.android.livesdk.chatroom.end.vip.view;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CountDownProgressView extends View {
    public final Paint a;
    public final RectF b;
    public final float c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    public final Paint.FontMetrics g;
    public float h;

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setContentDescription("会员直播开启中");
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.end.vip.v.CountDownProgressView", "com_bytedance_android_livesdk_chatroom_end_vip_view_CountDownProgressView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float f = 2;
        this.b.offsetTo((getWidth() - this.b.width()) / f, (getHeight() - this.b.height()) / f);
        RectF rectF = this.b;
        float f2 = this.c;
        canvas.drawRoundRect(rectF, f2, f2, this.a);
        canvas.save();
        canvas.clipRect(0, 0, (int) (this.h * getWidth()), getHeight());
        RectF rectF2 = this.b;
        float f3 = this.c;
        canvas.drawRoundRect(rectF2, f3, f3, this.d);
        RectF rectF3 = this.b;
        float f4 = this.c;
        canvas.drawRoundRect(rectF3, f4, f4, this.e);
        canvas.restore();
        float fCenterX = this.b.centerX();
        float fCenterY = this.b.centerY();
        Paint.FontMetrics fontMetrics = this.g;
        canvas.drawText("会员直播开启中", fCenterX, fCenterY - ((fontMetrics.ascent + fontMetrics.descent) / f), this.f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CountDownProgressView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        float f = getResources().getDisplayMetrics().density;
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setAntiAlias(true);
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
        paint.setStrokeWidth(0.5f * f);
        paint.setAlpha(102);
        this.a = paint;
        RectF rectF = new RectF(0.0f, 0.0f, 106 * f, 32 * f);
        this.b = rectF;
        this.c = 16 * f;
        int[] iArr = {GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#29FFFFFF"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#7FFFFFFF"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF")};
        float f2 = rectF.left;
        float f3 = rectF.top;
        LinearGradient linearGradient = new LinearGradient(f2, f3, rectF.right, f3, iArr, new float[]{0.0721f, 0.9984f, 1.0f}, Shader.TileMode.CLAMP);
        Paint paint2 = new Paint();
        paint2.setColor(-1);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setShader(linearGradient);
        this.d = paint2;
        Paint paint3 = new Paint();
        paint3.setColor(-1);
        paint3.setStrokeWidth(1 * f);
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setAntiAlias(true);
        this.e = paint3;
        Paint paint4 = new Paint();
        paint4.setColor(-1);
        paint4.setStyle(Paint.Style.FILL);
        paint4.setTextSize(13 * f);
        paint4.setTextAlign(Paint.Align.CENTER);
        paint4.setFakeBoldText(true);
        paint4.setAlpha(230);
        paint4.setAntiAlias(true);
        this.f = paint4;
        this.g = paint4.getFontMetrics();
    }
}
