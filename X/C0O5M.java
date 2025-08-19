package X;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O5M, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O5M extends View {
    public final RectF a;
    public final Paint b;
    public Float c;
    public int d;
    public int e;
    public C0O5L f;
    public View g;
    public final Lazy h;
    public ValueAnimator i;
    public int j;
    public final int[] k;

    private final int getStatusBarHeight() {
        return ((Number) this.h.getValue()).intValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0O5M(Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new RectF();
        Paint paint = new Paint(1);
        this.b = paint;
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF");
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(102));
        this.k = new int[2];
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.hy.ui.ECHoleOverMaskView", "com_bytedance_android_ec_hybrid_ui_ECHoleOverMaskView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(View view) {
        int statusBarHeight;
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, this.k);
        if (this.k[1] == 0) {
            statusBarHeight = getStatusBarHeight();
        } else {
            statusBarHeight = 0;
        }
        float f = iArr[0] - this.k[0];
        float f2 = ((iArr[1] - r2[1]) - statusBarHeight) - 5;
        float width = view.getWidth() + f;
        float fMax = Math.max(view.getHeight(), this.j) + f2 + 10;
        RectF rectF = this.a;
        if (rectF.left == f && rectF.top == f2 && rectF.right == width && rectF.bottom == fMax) {
            return;
        }
        rectF.set(f, f2, width, fMax);
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        View view;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        int i = (this.e & ViewCompat.MEASURED_SIZE_MASK) | (this.d << 24);
        int[] iArr = this.k;
        int i2 = iArr[1];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, iArr);
        if (i2 != this.k[1] && (view = this.g) != null) {
            LIZ(view);
        }
        canvas.drawColor(i);
        Float f = this.c;
        if (f != null) {
            float fFloatValue = f.floatValue();
            canvas.drawRoundRect(this.a, fFloatValue, fFloatValue, this.b);
        } else {
            canvas.drawRect(this.a, this.b);
        }
    }
}
