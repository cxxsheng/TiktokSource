package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.048N, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C048N extends LinearLayout {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final int d;
    public final RectF e;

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
                CatcherTrace.reportThrowable(e, "c.b.a.li.mul3.ba.v.ShadowLinearLayout", "com_bytedance_android_livesdk_multilink_base_view_ShadowLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C048N(Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        paint.setColor(-1);
        paint.setShadowLayer(13.0f, 0.0f, 6.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#40000000"));
        this.a = paint;
        Paint paint2 = new Paint();
        paint2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#10000000"));
        paint2.setStrokeWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 0.3d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        paint2.setShadowLayer(13.0f, 1.0f, -1.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#40000000"));
        this.b = paint2;
        Paint paint3 = new Paint();
        paint3.setColor(-1);
        this.c = paint3;
        this.d = C1621630sBy.LIZJ(10.0f);
        this.e = new RectF();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.e.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        int width = getWidth() - getPaddingRight();
        int i = this.d;
        float f = width - (i * 3);
        float f2 = i;
        float width2 = (getWidth() - getPaddingRight()) - (this.d * 2);
        int width3 = getWidth() - getPaddingRight();
        int i2 = this.d;
        float f3 = width3 - i2;
        float f4 = i2;
        Path path = new Path();
        path.setFillType(Path.FillType.EVEN_ODD);
        path.moveTo(f, f2);
        path.lineTo(width2, 0.0f);
        path.lineTo(f3, f4);
        path.close();
        canvas.drawRoundRect(this.e, 16.0f, 16.0f, this.a);
        canvas.drawPath(path, this.c);
        canvas.drawLine(f, f2, width2, 0.0f, this.b);
        canvas.drawLine(width2, 0.0f, f3, f4, this.b);
        canvas.clipRect(new Rect(0, this.d, getWidth(), getHeight()));
        super.dispatchDraw(canvas);
    }
}
