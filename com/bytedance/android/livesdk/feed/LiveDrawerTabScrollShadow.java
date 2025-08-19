package com.bytedance.android.livesdk.feed;

import X.C0XNL;
import X.C1621630sBy;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes12.dex */
public class LiveDrawerTabScrollShadow extends View {
    public final Paint a;
    public int b;
    public final int c;
    public boolean d;
    public boolean e;

    public void setShadowEdgeColorRes(int i) {
        this.b = C1621630sBy.LJ(i);
        invalidate();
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.f.LiveDrawerTabScrollShadow", "com_bytedance_android_livesdk_feed_LiveDrawerTabScrollShadow_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        super.onDraw(canvas);
        int i3 = this.c;
        if (this.d) {
            i = this.b;
        } else {
            i = i3;
        }
        if (this.e) {
            i2 = this.b;
        } else {
            i2 = i3;
        }
        int[] iArr = {i, i3, i3, i2};
        RectF rectF = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        this.a.setShader(new LinearGradient(0.0f, 0.0f, rectF.width(), 0.0f, iArr, new float[]{0.0f, 0.09f, 0.91f, 1.0f}, Shader.TileMode.REPEAT));
        canvas.drawRect(rectF, this.a);
    }

    public LiveDrawerTabScrollShadow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.b = C1621630sBy.LJ(R.color.__res_0x7f0603d9);
        this.c = C1621630sBy.LJ(R.color.transparent);
        this.d = false;
        this.e = false;
        Paint paint = new Paint();
        this.a = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
    }
}
