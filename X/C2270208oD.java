package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.tools.UIToolsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08oD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2270208oD extends View {
    public static final int e = UIToolsKt.LIZ(13);
    public static final int f = UIToolsKt.LIZ(2);
    public final RectF a;
    public final Paint b;
    public final Paint c;
    public final Lazy d;

    private final RectF getRectF() {
        return (RectF) this.d.getValue();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        RectF rectF = getRectF();
        int i = e;
        canvas.drawRoundRect(rectF, i, i, this.c);
        canvas.drawRoundRect(getRectF(), i, i, this.b);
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
                CatcherTrace.reportThrowable(e2, "c.b.a.e.hy.ui.CusShadowView", "com_bytedance_android_ec_hybrid_ui_CusShadowView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2270208oD(Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        setLayerType(1, null);
        this.a = new RectF();
        Paint paint = new Paint(1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.b = paint;
        Paint paint2 = new Paint(1);
        paint2.setShadowLayer(50.0f, 10.0f, 10.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#CC888888"));
        this.c = paint2;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 22));
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(View.resolveSize(getWidth(), i), View.resolveSize(getHeight(), i2));
    }
}
