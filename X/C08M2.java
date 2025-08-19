package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08M2, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08M2 extends View {
    public String a;
    public float b;
    public float c;
    public float d;
    public int e;
    public float f;
    public final Paint g;
    public boolean h;
    public boolean i;
    public final RectF j;

    public final String getPathProgressTag() {
        return this.a;
    }

    public final float getRadius() {
        return this.b;
    }

    public final float getStrokeWidth() {
        return this.f;
    }

    public final float getOpacity() {
        return this.e / 255;
    }

    public final int[] getCenterPoint() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this, new int[]{0, 0});
        return new int[]{(int) (r1[0] + this.c), (int) (r1[1] + this.d)};
    }

    public final void setPathProgressTag(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.a = str;
    }

    public final void setRingColor(String color) {
        Intrinsics.checkNotNullParameter(color, "color");
        this.g.setColor(C21342318Xi.LJIIL(-1, color));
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
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.but.ripple.RingView", "com_ss_android_ad_splash_button_ripple_RingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        this.g.setAlpha(this.e);
        if (this.h) {
            this.g.setStrokeWidth(this.f);
            canvas.save();
            float f = this.f;
            float f2 = 2;
            canvas.translate(f / f2, f / f2);
            if (this.i) {
                canvas.drawArc(this.j, 0.0f, 360.0f, false, this.g);
            } else {
                RectF rectF = this.j;
                float f3 = this.b;
                canvas.drawRoundRect(rectF, f3, f3, this.g);
            }
            canvas.restore();
            return;
        }
        canvas.drawCircle(this.c, this.d, this.b, this.g);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.h) {
            RectF rectF = this.j;
            rectF.left = 0.0f;
            rectF.top = 0.0f;
            rectF.right = getLayoutParams().width - this.f;
            this.j.bottom = getLayoutParams().height - this.f;
        } else if (this.c == 0.0f && this.d == 0.0f) {
            this.c = getMeasuredWidth() / 2;
            this.d = getMeasuredWidth() / 2;
        }
        super.onMeasure(i, i2);
    }

    public final void LIZ(float f, float f2, float f3) {
        this.c = f;
        this.d = f2;
        this.e = (int) (f3 * 255);
        invalidate();
    }

    public C08M2(Context context, float f, String pathProgressTag) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pathProgressTag, "pathProgressTag");
        new LinkedHashMap();
        super(context);
        this.a = pathProgressTag;
        this.b = f;
        this.e = 255;
        this.f = C0X7D.LIZIZ(2.0f, this);
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(this.f);
        paint.setAlpha(this.e);
        paint.setColor(-1);
        paint.setAntiAlias(true);
        this.g = paint;
        this.i = true;
        this.j = new RectF();
    }

    public static void LIZIZ(C08M2 c08m2, float f, float f2, float f3, boolean z, int i) {
        if ((i & 1) != 0) {
            f = -1.0f;
        }
        if ((i & 2) != 0) {
            f2 = -1.0f;
        }
        if ((i & 4) != 0) {
            f3 = -1.0f;
        }
        if ((i & 8) != 0) {
            z = true;
        }
        c08m2.getClass();
        if (f != -1.0f) {
            c08m2.b = f;
        }
        if (f2 != -1.0f) {
            c08m2.e = (int) (f2 * 255);
        }
        if (f3 != -1.0f) {
            c08m2.f = f3;
        }
        c08m2.h = true;
        c08m2.i = z;
        c08m2.invalidate();
    }
}
