package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.TypedValue;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import com.ss.android.ugc.aweme.setting.CoverFusionExperiment;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U0h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C769480U0h extends AppCompatImageView {
    public final RectF a;
    public final float b;
    public final Path c;
    public final Paint d;
    public final float e;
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
        this.d.setColor(i);
    }

    public final void setStrokeWidth(int i) {
        this.d.setStrokeWidth(i);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.b > 0.0f) {
            this.c.reset();
            Path path = this.c;
            RectF rectF = this.a;
            float[] fArr = new float[8];
            int i = 0;
            do {
                fArr[i] = this.e;
                i++;
            } while (i < 8);
            path.addRoundRect(rectF, fArr, Path.Direction.CCW);
            canvas.drawPath(this.c, this.d);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.new4.pic9.v.NewCoverStrokeView", "com_ss_android_ugc_aweme_shortvideo_edit_newcover_pick_view_NewCoverStrokeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C769480U0h(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new RectF();
        this.c = new Path();
        Paint paint = new Paint(1);
        this.d = paint;
        new Paint(2);
        this.f = 7;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        float fApplyDimension = TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        this.b = fApplyDimension;
        paint.setStrokeWidth(fApplyDimension);
        this.e = TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) - (fApplyDimension / 2.0f);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
        int measuredWidth;
        super.onMeasure(i, i2);
        if (CoverFusionExperiment.INSTANCE.coverEditEnable()) {
            int measuredHeight = getMeasuredHeight();
            int i3 = (measuredHeight * 3) / 4;
            this.f = (getMeasuredWidth() / i3) + 1;
            RectF rectF = this.a;
            float f = this.b;
            rectF.set((-f) / 2.0f, (-f) / 2.0f, i3 + (f / 2.0f), measuredHeight + (f / 2.0f));
            setMeasuredDimension(i3, measuredHeight);
            return;
        }
        int measuredWidth2 = (int) (getMeasuredWidth() / (34.0f * C719500S4b.LIZIZ()));
        this.f = measuredWidth2;
        if (measuredWidth2 == 0) {
            return;
        }
        Integer num = this.g;
        if (num != null && measuredWidth2 != num.intValue()) {
            int measuredWidth3 = getMeasuredWidth();
            Integer num2 = this.g;
            Intrinsics.checkNotNull(num2);
            measuredWidth = measuredWidth3 / num2.intValue();
        } else {
            measuredWidth = getMeasuredWidth() / this.f;
        }
        int measuredHeight2 = getMeasuredHeight();
        RectF rectF2 = this.a;
        float f2 = this.b;
        rectF2.set((-f2) / 2.0f, (-f2) / 2.0f, measuredWidth + (f2 / 2.0f), measuredHeight2 + (f2 / 2.0f));
        setMeasuredDimension(measuredWidth, measuredHeight2);
    }
}
