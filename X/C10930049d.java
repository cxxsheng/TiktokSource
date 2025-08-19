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

/* renamed from: X.049d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C10930049d extends View {
    public Paint a;
    public float b;
    public Context c;
    public int d;
    public int e;
    public float f;
    public float g;
    public final int h;
    public int i;
    public final float j;
    public final float k;
    public Paint l;

    public final void LIZ() {
        Paint paint;
        this.a = new Paint();
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 100.0f, 100.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF1764"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ED3495"), Shader.TileMode.MIRROR);
        Paint paint2 = this.a;
        if (paint2 != null) {
            paint2.setShader(linearGradient);
        }
        Paint paint3 = this.a;
        if (paint3 != null) {
            paint3.setAntiAlias(true);
        }
        Paint paint4 = this.a;
        if (paint4 != null) {
            paint4.setDither(true);
        }
        Paint paint5 = this.a;
        if (paint5 != null) {
            paint5.setStyle(Paint.Style.STROKE);
        }
        Context context = this.c;
        if (context != null && (paint = this.a) != null) {
            paint.setStrokeWidth(UIUtils.dip2Px(context, 1.5f));
        }
        this.l = new Paint(this.a);
    }

    public final void setStrokeWidth(int i) {
        this.b = i;
    }

    public final void setFraction(float f) {
        float f2 = this.f + (this.i * f);
        float f3 = this.b * (1 - f);
        this.g = f2;
        Paint paint = this.l;
        if (paint != null) {
            paint.setStrokeWidth(f3);
        }
        postInvalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        Paint paint = this.a;
        if (paint != null) {
            canvas.drawCircle(this.d, this.e, this.f, paint);
        }
        Paint paint2 = this.l;
        if (paint2 != null) {
            canvas.drawCircle(this.d, this.e, this.g, paint2);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.com3.rec87.liveanim.LiveAvatarCircleView", "com_ss_android_ugc_aweme_sidebar_component_recentlyuser_liveanim_LiveAvatarCircleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10930049d(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.h = 255;
        this.j = 1.08f;
        this.k = 1.2f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, new int[]{R.attr.__res_0x7f04087b, R.attr.__res_0x7f040885});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.b = typedArrayObtainStyledAttributes.getDimension(1, UIUtils.dip2Px(context, 1.5f));
        typedArrayObtainStyledAttributes.recycle();
        this.c = context;
        LIZ();
    }

    public final void setFractionWithAlpha(float f) {
        float f2 = (this.f + (this.i * f)) * this.j;
        float f3 = 1;
        float f4 = this.b * (f3 - f) * this.k;
        if (f >= 0.5d) {
            f = Math.abs(f - f3);
        }
        this.g = f2;
        if (this.a == null || this.l == null) {
            LIZ();
        }
        Paint paint = this.a;
        if (paint != null) {
            paint.setAlpha((int) (this.h * (f + 0.5d)));
        }
        Paint paint2 = this.l;
        if (paint2 != null) {
            paint2.setAlpha((int) (this.h * f));
        }
        Paint paint3 = this.l;
        if (paint3 != null) {
            paint3.setStrokeWidth(f4);
        }
        postInvalidate();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.d = getMeasuredWidth() / 2;
        this.e = getMeasuredHeight() / 2;
        float measuredHeight = (getMeasuredHeight() / 2) - getPaddingBottom();
        this.f = measuredHeight;
        this.g = measuredHeight;
        this.i = getPaddingBottom();
    }
}
