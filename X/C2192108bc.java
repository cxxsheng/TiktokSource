package X;

import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.vcd.migration.MigrationFlowActivity;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08bc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2192108bc extends View {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public String d;

    public final String getText() {
        return this.d;
    }

    private final Paint getLinePaint() {
        return (Paint) this.b.getValue();
    }

    private final Paint getTextPaint() {
        return (Paint) this.c.getValue();
    }

    private final RectF getTextRect() {
        return (RectF) this.a.getValue();
    }

    public final void setCircleWidth(double d) {
        getLinePaint().setStrokeWidth(UnitUtils.dp2px(d));
        invalidate();
    }

    public final void setText(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.d = value;
        invalidate();
    }

    public final void setCircleColor(int i) {
        getLinePaint().setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), i));
        invalidate();
    }

    public final void setTextColor(int i) {
        getTextPaint().setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), i));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ui.CircleTextView", "com_ss_android_ugc_aweme_base_ui_CircleTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float width = getWidth() / 2.0f;
        float strokeWidth = getLinePaint().getStrokeWidth();
        canvas.save();
        canvas.drawCircle(width, getHeight() / 2.0f, width - (strokeWidth / 2.0f), getLinePaint());
        canvas.restore();
        if (this.d.length() > 0) {
            RectF textRect = getTextRect();
            Paint textPaint = getTextPaint();
            String str = this.d;
            textRect.right = textPaint.measureText(str, 0, str.length());
            getTextRect().bottom = getTextPaint().descent() - getTextPaint().ascent();
            getTextRect().top = (getHeight() - getTextRect().bottom) / 2.0f;
            canvas.save();
            canvas.drawText(this.d, width, getTextRect().top - getTextPaint().ascent(), getTextPaint());
            canvas.restore();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2192108bc(MigrationFlowActivity context, String startingText) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(startingText, "startingText");
        int iDp2px = UnitUtils.dp2px(14.5d);
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(187));
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(185));
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(186));
        this.d = startingText;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, new int[]{R.attr.__res_0x7f040354, R.attr.__res_0x7f040355, R.attr.__res_0x7f040356, R.attr.__res_0x7f040357, R.attr.__res_0x7f040358, R.attr.__res_0x7f040359});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        getLinePaint().setColor(typedArrayObtainStyledAttributes.getColor(0, ViewCompat.MEASURED_STATE_MASK));
        getTextPaint().setColor(typedArrayObtainStyledAttributes.getColor(3, ViewCompat.MEASURED_STATE_MASK));
        getLinePaint().setStrokeWidth(typedArrayObtainStyledAttributes.getDimensionPixelSize(1, UnitUtils.dp2px(1.0d)));
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, iDp2px);
        typedArrayObtainStyledAttributes.getString(4);
        String string = typedArrayObtainStyledAttributes.getString(2);
        setText(string == null ? this.d : string);
        typedArrayObtainStyledAttributes.recycle();
        Paint linePaint = getLinePaint();
        linePaint.setAntiAlias(true);
        linePaint.setStyle(Paint.Style.STROKE);
        linePaint.setStrokeCap(Paint.Cap.ROUND);
        Paint textPaint = getTextPaint();
        textPaint.setTextSize(dimensionPixelSize);
        textPaint.setAntiAlias(true);
        textPaint.setStrokeCap(Paint.Cap.ROUND);
        textPaint.setTextAlign(Paint.Align.CENTER);
        synchronized (C840910Ws2.LIZJ()) {
        }
        textPaint.setTypeface(null);
    }
}
