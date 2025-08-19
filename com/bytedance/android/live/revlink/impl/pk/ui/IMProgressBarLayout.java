package com.bytedance.android.live.revlink.impl.pk.ui;

import X.C0XNL;
import X.C1621630sBy;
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
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class IMProgressBarLayout extends View {
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public int d;
    public int e;
    public final int f;
    public final Paint g;
    public float h;
    public boolean i;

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
                CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.pk.ui.IMProgressBarLayout", "com_bytedance_android_live_revlink_impl_pk_ui_IMProgressBarLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float width = (this.h * (getWidth() - 30)) + 15;
        RectF rectF = this.a;
        rectF.top = 0.0f;
        rectF.bottom = getHeight();
        RectF rectF2 = this.a;
        rectF2.left = 0.0f;
        rectF2.right = width;
        RectF rectF3 = this.b;
        rectF3.top = 0.0f;
        rectF3.bottom = getHeight();
        RectF rectF4 = this.b;
        rectF4.left = width;
        rectF4.right = getWidth();
        if (this.i) {
            this.g.setColor(this.f);
            canvas.drawRect(this.c, this.g);
        }
        this.g.setColor(this.d);
        canvas.drawRect(this.a, this.g);
        this.g.setColor(this.e);
        canvas.drawRect(this.b, this.g);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMProgressBarLayout(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        this.d = C1621630sBy.LJ(R.color.__res_0x7f062161);
        this.e = C1621630sBy.LJ(R.color.__res_0x7f062162);
        this.f = C1621630sBy.LJ(R.color.__res_0x7f062163);
        Paint paint = new Paint();
        this.g = paint;
        this.h = 0.5f;
        paint.setStyle(Paint.Style.FILL);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMProgressBarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        this.d = C1621630sBy.LJ(R.color.__res_0x7f062161);
        this.e = C1621630sBy.LJ(R.color.__res_0x7f062162);
        this.f = C1621630sBy.LJ(R.color.__res_0x7f062163);
        Paint paint = new Paint();
        this.g = paint;
        this.h = 0.5f;
        paint.setStyle(Paint.Style.FILL);
    }

    public final void LIZ(long j, long j2, boolean z) {
        this.i = z;
        if (z) {
            this.d = C1621630sBy.LJ(R.color.__res_0x7f062164);
            this.e = C1621630sBy.LJ(R.color.__res_0x7f062165);
        } else {
            this.d = C1621630sBy.LJ(R.color.__res_0x7f062161);
            this.e = C1621630sBy.LJ(R.color.__res_0x7f062162);
        }
        long j3 = j2 + j;
        if (j3 != 0) {
            this.h = (j * 1.0f) / (j3 * 1.0f);
        } else {
            this.h = 0.5f;
        }
        invalidate();
    }
}
