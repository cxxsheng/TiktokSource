package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DYU, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DYU extends FrameLayout {
    public final AppCompatImageView a;
    public int b;
    public Integer c;

    public final Integer getFixSize() {
        return this.c;
    }

    public final int getItemCount() {
        return this.b;
    }

    public final void setFixSize(Integer num) {
        this.c = num;
    }

    public final void setItemCount(int i) {
        this.b = i;
    }

    public final void setImageDrawable(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        this.a.setImageDrawable(drawable);
    }

    public final void setScaleType(ImageView.ScaleType scaleType) {
        Intrinsics.checkNotNullParameter(scaleType, "scaleType");
        this.a.setScaleType(scaleType);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DYU(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        AppCompatImageView appCompatImageView = new AppCompatImageView(context);
        this.a = appCompatImageView;
        this.b = 7;
        addView(appCompatImageView);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.new4.pic9.v.NewVideoCoverFrameView", "com_ss_android_ugc_aweme_shortvideo_edit_newcover_pick_view_NewVideoCoverFrameView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int measuredWidth;
        super.onMeasure(i, i2);
        int measuredWidth2 = (int) (getMeasuredWidth() / (34.0f * C719500S4b.LIZIZ()));
        this.b = measuredWidth2;
        if (measuredWidth2 != 0) {
            Integer num = this.c;
            if (num != null && measuredWidth2 != num.intValue()) {
                int measuredWidth3 = getMeasuredWidth();
                Integer num2 = this.c;
                Intrinsics.checkNotNull(num2);
                measuredWidth = measuredWidth3 / num2.intValue();
            } else {
                measuredWidth = getMeasuredWidth() / this.b;
            }
            int measuredHeight = getMeasuredHeight();
            setMeasuredDimension(measuredWidth, measuredHeight);
            this.a.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
        }
    }
}
