package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0OBU, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OBU extends View {
    public static final float e = TypedValue.applyDimension(1, 3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
    public static final int f = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final float g = TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
    public static final float h = TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
    public static final Paint i;
    public static final Paint j;
    public static final Paint k;
    public final RectF a;
    public float b;
    public boolean c;
    public float d;

    public final boolean getInBorder() {
        return this.c;
    }

    public final float getProgressValue() {
        return this.d;
    }

    public final float getValue() {
        return this.b;
    }

    static {
        Paint paint = new Paint(1);
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80161823"));
        paint.setStyle(Paint.Style.FILL);
        i = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33161823"));
        paint2.setStyle(Paint.Style.FILL);
        j = paint2;
        Paint paint3 = new Paint(1);
        paint3.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"));
        paint3.setStyle(Paint.Style.FILL);
        k = paint3;
    }

    public final void setInBorder(boolean z) {
        this.c = z;
    }

    public final void setProgressValue(float f2) {
        this.d = f2;
    }

    public final void setValue(float f2) {
        this.b = f2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0OBU(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new RectF();
        this.c = true;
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
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.mu.uip.pa.cut2.v.MusicWave", "com_ss_android_ugc_aweme_music_uipack_panel_cut_view_MusicWave_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float f2 = g;
        float f3 = h;
        float f4 = 2;
        float f5 = (((f2 - f3) * this.b) + f3) / f4;
        float bottom = (getBottom() - getTop()) / 2.0f;
        float f6 = e;
        this.a.set(0.0f, bottom - f5, f6, bottom + f5);
        RectF rectF = this.a;
        float f7 = f6 / f4;
        float f8 = f6 / f4;
        if (this.c) {
            paint = i;
        } else {
            paint = j;
        }
        canvas.drawRoundRect(rectF, f7, f8, paint);
        float f9 = this.d;
        if (f9 > 0.0f) {
            canvas.clipRect(0.0f, 0.0f, f9 * f6, getHeight());
            canvas.drawRoundRect(this.a, f6 / f4, f6 / f4, k);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        setMeasuredDimension(MathKt__MathJVMKt.roundToInt(e), f);
    }
}
