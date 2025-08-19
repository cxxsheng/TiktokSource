package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Eb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1105804Eb extends AppCompatImageView {
    public final Paint a;
    public final float b;
    public final RectF c;
    public boolean d;
    public final Paint e;
    public int f;
    public Integer g;
    public Bitmap h;

    public final Integer getFixSize() {
        return this.g;
    }

    public final int getItemCount() {
        return this.f;
    }

    public final Bitmap getRecommendTag() {
        return this.h;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        Bitmap bitmap;
        super.onDetachedFromWindow();
        Bitmap bitmap2 = this.h;
        if (bitmap2 != null && !bitmap2.isRecycled() && (bitmap = this.h) != null) {
            bitmap.recycle();
        }
        this.h = null;
        ImageStopLossLanect.clearImage(this);
    }

    public final void setFixSize(Integer num) {
        this.g = num;
    }

    public final void setItemCount(int i) {
        this.f = i;
    }

    public final void setRecommendTag(Bitmap bitmap) {
        this.h = bitmap;
    }

    public final void setStrokeColor(int i) {
        this.a.setColor(i);
    }

    public final void setStrokeWidth(int i) {
        this.a.setStrokeWidth(i);
    }

    public final void LIZJ(boolean z) {
        if (this.h == null) {
            return;
        }
        boolean z2 = this.d;
        this.d = z;
        if (z2 != z) {
            invalidate();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1105804Eb(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint(1);
        this.a = paint;
        this.c = new RectF();
        this.e = new Paint(2);
        this.f = 7;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        int iDip2Px = (int) UIUtils.dip2Px(context, 2.0f);
        float f = iDip2Px;
        this.b = f;
        paint.setStrokeWidth(f);
        setPadding(iDip2Px, iDip2Px, iDip2Px, iDip2Px);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.t.v.w.VideoCoverFrameView", "com_ss_android_ugc_tools_view_widget_VideoCoverFrameView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        RectF rectF = this.c;
        float f = this.b;
        canvas.drawRoundRect(rectF, f, f, this.a);
        if (this.d && this.h != null) {
            float fHeight = this.c.height() * 0.06818182f;
            RectF rectF2 = this.c;
            float f2 = fHeight + rectF2.top;
            float fWidth = rectF2.width();
            Intrinsics.checkNotNull(this.h);
            float width = ((fWidth - r0.getWidth()) / 2) + this.c.left;
            Intrinsics.checkNotNull(this.h);
            float height = r0.getHeight() + f2;
            Intrinsics.checkNotNull(this.h);
            RectF rectF3 = new RectF(width, f2, r0.getWidth() + width, height);
            Bitmap bitmap = this.h;
            Intrinsics.checkNotNull(bitmap);
            canvas.drawBitmap(bitmap, (Rect) null, rectF3, this.e);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
        int measuredWidth;
        super.onMeasure(i, i2);
        float measuredWidth2 = getMeasuredWidth();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iDip2Px = (int) (measuredWidth2 / UIUtils.dip2Px(context, 34.0f));
        this.f = iDip2Px;
        if (iDip2Px != 0) {
            Integer num = this.g;
            if (num != null && iDip2Px != num.intValue()) {
                int measuredWidth3 = getMeasuredWidth();
                Integer num2 = this.g;
                Intrinsics.checkNotNull(num2);
                measuredWidth = measuredWidth3 / num2.intValue();
            } else {
                measuredWidth = getMeasuredWidth() / this.f;
            }
            int measuredHeight = getMeasuredHeight();
            float f = this.b / 2;
            this.c.set(f, f, measuredWidth - f, measuredHeight - f);
            setMeasuredDimension(measuredWidth, measuredHeight);
        }
    }
}
