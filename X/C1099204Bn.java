package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Bn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1099204Bn extends View {
    public final float a;
    public final float b;
    public final Bitmap c;
    public final float d;
    public final float e;
    public float f;
    public float g;
    public float h;
    public final Paint i;
    public final int j;
    public boolean k;

    public final float getProgress() {
        return this.h;
    }

    public final float getSeekBarTotalLength() {
        return this.a;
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
                CatcherTrace.reportThrowable(e, "c.b.cre.litecam.pre2.v.ExposureSeekBarView", "com_bytedance_creativex_litecam_preview_view_ExposureSeekBarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setProgress(float f) {
        float f2 = this.h + ((f / this.j) / this.a);
        if (f2 > 1.0f) {
            this.h = 1.0f;
        } else if (f2 < 0.0f) {
            this.h = 0.0f;
        } else {
            this.h = f2;
        }
        this.k = true;
        invalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1099204Bn(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = UIUtils.dip2Px(context, 120.0f);
        float fDip2Px = UIUtils.dip2Px(context, 1.5f);
        this.b = UIUtils.dip2Px(context, 16.0f);
        this.c = BitmapFactory.decodeResource(getContext().getResources(), R.drawable.__res_0x7f0827aa);
        this.d = UIUtils.dip2Px(context, 11.5f);
        this.e = UIUtils.dip2Px(context, 8.5f);
        this.h = 0.5f;
        Paint paint = new Paint();
        this.i = paint;
        this.j = 10;
        paint.setColor(-1);
        paint.setStrokeWidth(fDip2Px);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setAntiAlias(true);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float f = this.g;
        float f2 = this.h;
        float f3 = this.a;
        float f4 = this.b;
        double d = f + ((0.5d - f2) * (f3 - (2 * f4)));
        float f5 = this.e;
        float f6 = f5 + ((this.d - f5) * f2);
        if (this.k) {
            float f7 = (float) d;
            double d2 = f - (f3 * 0.5d);
            float f8 = f7 - f4;
            if (f8 > d2) {
                float f9 = this.f;
                canvas.drawLine(f9, f8, f9, (float) d2, this.i);
            }
            double d3 = this.g + (this.a * 0.5d);
            float f10 = f7 + this.b;
            if (d3 > f10) {
                float f11 = this.f;
                canvas.drawLine(f11, (float) d3, f11, f10, this.i);
            }
        }
        float f12 = this.f;
        double d4 = f6;
        canvas.drawBitmap(this.c, new Rect(0, 0, this.c.getWidth(), this.c.getHeight()), new Rect((int) (f12 - f6), (int) (d - d4), (int) (f12 + f6), (int) (d + d4)), this.i);
    }
}
