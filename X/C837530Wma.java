package X;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wma, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C837530Wma extends View {
    public Bitmap a;
    public RectF b;
    public RectF c;
    public boolean d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final float i;
    public final long j;
    public float k;
    public final Path l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f2387m;
    public final Lazy n;
    public final Lazy o;

    public final RectF getAbsRectF() {
        return this.c;
    }

    public final Bitmap getBitmapOfRect() {
        return this.a;
    }

    public final RectF getDetection() {
        return this.b;
    }

    public final float getMinRectHeight() {
        return this.f;
    }

    public final float getMinRectWidth() {
        return this.e;
    }

    public final boolean getNeedAnimation() {
        return this.d;
    }

    public final float getPadding() {
        return this.g;
    }

    private final Paint getClearPaint() {
        return (Paint) this.n.getValue();
    }

    private final ValueAnimator getRectAnimator() {
        return (ValueAnimator) this.f2387m.getValue();
    }

    private final Paint getStrokePaint() {
        return (Paint) this.o.getValue();
    }

    public final RectF getRecalculateDetection() {
        RectF rectF = this.c;
        if (rectF == null) {
            return this.b;
        }
        if (this.a == null) {
            return this.b;
        }
        return new RectF(rectF.left / r6.getWidth(), rectF.top / r6.getHeight(), rectF.right / r6.getWidth(), rectF.bottom / r6.getHeight());
    }

    public final void setBitmap(Bitmap bitmap) {
        this.a = bitmap;
    }

    public final void setNeedAnimation(boolean z) {
        this.d = z;
    }

    public final void setDetectionDirectly(RectF rectF) {
        this.b = rectF;
        invalidate();
    }

    public final void setDetection(RectF rectF) {
        this.b = rectF;
        if (this.d) {
            getRectAnimator().start();
        } else {
            this.k = 1.0f;
            invalidate();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis1.ui.RectView", "com_ss_android_ugc_aweme_search_visualsearch_ui_RectView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C837530Wma(FragmentActivity context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = true;
        this.e = UIUtils.dip2Px(88.0f);
        this.f = UIUtils.dip2Px(88.0f);
        this.g = UIUtils.dip2Px(1.5f);
        this.h = UIUtils.dip2Px(24.0f);
        this.i = UIUtils.dip2Px(36.0f);
        this.j = 200L;
        this.l = new Path();
        this.f2387m = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 680));
        this.n = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(892));
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(836));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        canvas.drawARGB(128, 0, 0, 0);
        RectF rectF = this.b;
        if (rectF == null || (bitmap = this.a) == null) {
            return;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        RectF rectFLJFF = C1195720h71.LJFF(rectF, width, height);
        RectF rectFLJ = C1195720h71.LJ((int) this.e, (int) this.f, new PointF(rectFLJFF.centerX(), rectFLJFF.centerY()));
        float fMin = Math.min(rectFLJFF.left, rectFLJ.left);
        float fMin2 = Math.min(rectFLJFF.top, rectFLJ.top);
        float fMax = Math.max(rectFLJFF.right, rectFLJ.right);
        float fMax2 = Math.max(rectFLJFF.bottom, rectFLJ.bottom);
        float f = this.g;
        if (fMin < f) {
            fMax += f - fMin;
            fMin = f;
        }
        if (fMin2 < f) {
            fMax2 += f - fMin2;
            fMin2 = f;
        }
        float f2 = width;
        float f3 = f2 - f;
        if (fMax > f3) {
            fMin -= fMax - f3;
            fMax = f3;
        }
        float f4 = height;
        float f5 = f4 - f;
        if (fMax2 > f5) {
            fMin2 -= fMax2 - f5;
            fMax2 = f5;
        }
        RectF rectF2 = new RectF(Math.max(fMin, this.g), Math.max(fMin2, this.g), Math.min(fMax, f2 - this.g), Math.min(fMax2, f4 - this.g));
        this.c = rectF2;
        float f6 = this.k;
        RectF rectFLJ2 = C1195720h71.LJ((int) (this.e + ((rectF2.width() - this.e) * f6)), (int) (this.f + ((rectF2.height() - this.f) * f6)), new PointF(rectF2.centerX(), rectF2.centerY()));
        float f7 = this.h;
        canvas.drawRoundRect(rectFLJ2, f7, f7, getClearPaint());
        Path path = this.l;
        path.reset();
        path.moveTo(rectFLJ2.left, rectFLJ2.top + this.i);
        path.lineTo(rectFLJ2.left, rectFLJ2.top + UIUtils.dip2Px(24.0f));
        float f8 = rectFLJ2.left;
        path.arcTo(f8, rectFLJ2.top, f8 + UIUtils.dip2Px(48.0f), UIUtils.dip2Px(48.0f) + rectFLJ2.top, 180.0f, 90.0f, true);
        path.lineTo(rectFLJ2.left + this.i, rectFLJ2.top);
        path.moveTo(rectFLJ2.right - this.i, rectFLJ2.top);
        path.lineTo(rectFLJ2.right - UIUtils.dip2Px(24.0f), rectFLJ2.top);
        float fDip2Px = rectFLJ2.right - UIUtils.dip2Px(48.0f);
        float f9 = rectFLJ2.top;
        path.arcTo(fDip2Px, f9, rectFLJ2.right, f9 + UIUtils.dip2Px(48.0f), 270.0f, 90.0f, true);
        path.lineTo(rectFLJ2.right, rectFLJ2.top + this.i);
        path.moveTo(rectFLJ2.right, rectFLJ2.bottom - this.i);
        path.lineTo(rectFLJ2.right, rectFLJ2.bottom - UIUtils.dip2Px(24.0f));
        path.arcTo(rectFLJ2.right - UIUtils.dip2Px(48.0f), rectFLJ2.bottom - UIUtils.dip2Px(48.0f), rectFLJ2.right, rectFLJ2.bottom, 0.0f, 90.0f, true);
        path.lineTo(rectFLJ2.right - this.i, rectFLJ2.bottom);
        path.moveTo(rectFLJ2.left + this.i, rectFLJ2.bottom);
        path.lineTo(rectFLJ2.left + UIUtils.dip2Px(24.0f), rectFLJ2.bottom);
        path.arcTo(rectFLJ2.left, rectFLJ2.bottom - UIUtils.dip2Px(48.0f), rectFLJ2.left + UIUtils.dip2Px(48.0f), rectFLJ2.bottom, 90.0f, 90.0f, true);
        path.lineTo(rectFLJ2.left, rectFLJ2.bottom - this.i);
        canvas.drawPath(this.l, getStrokePaint());
    }
}
