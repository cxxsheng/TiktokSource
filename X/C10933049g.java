package X;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.049g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C10933049g extends View {
    public final Paint a;
    public float b;
    public int c;
    public int d;
    public float e;
    public float f;
    public int g;
    public final Paint h;

    public final void setInterval(int i) {
        this.g = i;
    }

    public final void setStrokeWidth(int i) {
        this.b = i;
    }

    public final void setFraction(float f) {
        float f2 = this.e + (this.g * f);
        float f3 = this.b * (1 - f);
        this.f = f2;
        Paint paint = this.h;
        if (paint != null) {
            paint.setStrokeWidth(f3);
        }
        postInvalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float f = this.c;
        float f2 = this.d;
        float f3 = this.e;
        Paint paint = this.a;
        Intrinsics.checkNotNull(paint);
        canvas.drawCircle(f, f2, f3, paint);
        float f4 = this.c;
        float f5 = this.d;
        float f6 = this.f;
        Paint paint2 = this.h;
        Intrinsics.checkNotNull(paint2);
        canvas.drawCircle(f4, f5, f6, paint2);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.ui.LiveAvatarCircleView", "com_ss_android_ugc_aweme_ml_video_channel_ui_LiveAvatarCircleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10933049g(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, new int[]{R.attr.__res_0x7f04087b, R.attr.__res_0x7f040885});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.b = typedArrayObtainStyledAttributes.getDimension(1, UIUtils.dip2Px(context, 1.5f));
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.a = paint;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 100.0f, 100.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF1764"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ED3495"), Shader.TileMode.MIRROR);
        Intrinsics.checkNotNull(paint);
        paint.setShader(linearGradient);
        Intrinsics.checkNotNull(paint);
        paint.setAntiAlias(true);
        Intrinsics.checkNotNull(paint);
        paint.setDither(true);
        Intrinsics.checkNotNull(paint);
        paint.setStyle(Paint.Style.STROKE);
        Intrinsics.checkNotNull(paint);
        paint.setStrokeWidth(UIUtils.dip2Px(context, 1.5f));
        this.h = new Paint(paint);
    }

    public final void LIZ(int i, int i2) {
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 100.0f, 100.0f, i, i2, Shader.TileMode.MIRROR);
        Paint paint = this.a;
        Intrinsics.checkNotNull(paint);
        paint.setShader(linearGradient);
        Paint paint2 = this.h;
        Intrinsics.checkNotNull(paint2);
        paint2.setShader(linearGradient);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.c = getMeasuredWidth() / 2;
        this.d = getMeasuredHeight() / 2;
        float measuredHeight = (getMeasuredHeight() / 2) - getPaddingBottom();
        this.e = measuredHeight;
        this.f = measuredHeight;
        this.g = 9;
    }
}
