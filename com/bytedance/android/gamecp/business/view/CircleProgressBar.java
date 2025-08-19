package com.bytedance.android.gamecp.business.view;

import X.C0XNL;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ProgressBar;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CircleProgressBar extends ProgressBar {
    public final int a;
    public final int b;
    public final float c;
    public final float d;
    public final float e;
    public Paint f;
    public Status g;

    public final Status getStatus() {
        return this.g;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Status {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Status[] $VALUES;
        public static final Status DownLoading;
        public static final Status Pause;

        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }

        public static Status[] values() {
            return (Status[]) $VALUES.clone();
        }

        static {
            Status status = new Status("Pause", 0);
            Pause = status;
            Status status2 = new Status("DownLoading", 1);
            DownLoading = status2;
            Status[] statusArr = {status, status2};
            $VALUES = statusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(statusArr);
        }

        public static Status valueOf(String str) {
            return (Status) Enum.valueOf(Status.class, str);
        }

        public Status(String str, int i) {
        }
    }

    public final void setStatus(Status status) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (this.g == status) {
            return;
        }
        this.g = status;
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
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.v.CircleProgressBar", "com_bytedance_android_gamecp_business_view_CircleProgressBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final synchronized void onDraw(Canvas canvas) {
        int i;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(getPaddingStart(), getPaddingTop());
        float f = 2;
        int i2 = (int) (this.e * f);
        Resources resources = getContext().getResources();
        if (this.g == Status.Pause) {
            i = R.drawable.__res_0x7f082270;
        } else {
            i = R.drawable.__res_0x7f08226f;
        }
        Drawable drawable = resources.getDrawable(i);
        drawable.setBounds(0, 0, i2, i2);
        drawable.draw(canvas);
        Paint paint = this.f;
        Intrinsics.checkNotNull(paint);
        paint.setStyle(Paint.Style.STROKE);
        Paint paint2 = this.f;
        Intrinsics.checkNotNull(paint2);
        paint2.setColor(this.a);
        Paint paint3 = this.f;
        Intrinsics.checkNotNull(paint3);
        paint3.setStrokeWidth(this.c);
        float f2 = this.e;
        Paint paint4 = this.f;
        Intrinsics.checkNotNull(paint4);
        canvas.drawCircle(f2, f2, f2, paint4);
        Paint paint5 = this.f;
        Intrinsics.checkNotNull(paint5);
        paint5.setColor(this.b);
        Paint paint6 = this.f;
        Intrinsics.checkNotNull(paint6);
        paint6.setStrokeWidth(this.d);
        float f3 = this.e;
        RectF rectF = new RectF(0.0f, 0.0f, f3 * f, f3 * f);
        Paint paint7 = this.f;
        Intrinsics.checkNotNull(paint7);
        canvas.drawArc(rectF, -90.0f, ((getProgress() * 1.0f) / getMax()) * 360, false, paint7);
        canvas.restore();
    }

    public static float LIZ(Context context, float f) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (f * context.getResources().getDisplayMetrics().density) + 0.5f;
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final synchronized void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        float fMax = Math.max(this.d, this.c);
        if (mode2 != 1073741824) {
            i2 = View.MeasureSpec.makeMeasureSpec((int) (getPaddingTop() + getPaddingBottom() + (this.e * 2) + fMax), 1073741824);
        }
        if (mode != 1073741824) {
            i = View.MeasureSpec.makeMeasureSpec((int) (getPaddingLeft() + getPaddingRight() + (this.e * 2) + fMax), 1073741824);
        }
        super.onMeasure(i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CircleProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = Status.DownLoading;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0404c1, R.attr.__res_0x7f0404c7, R.attr.__res_0x7f04093b, R.attr.__res_0x7f040abb, R.attr.__res_0x7f040abc});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.a = typedArrayObtainStyledAttributes.getColor(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#D8D8D8"));
        this.b = typedArrayObtainStyledAttributes.getColor(3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1296DB"));
        this.c = typedArrayObtainStyledAttributes.getDimension(1, LIZ(context, 2.5f));
        this.d = typedArrayObtainStyledAttributes.getDimension(4, LIZ(context, 2.5f));
        this.e = typedArrayObtainStyledAttributes.getDimension(2, LIZ(context, 8.0f));
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.f = paint;
        Intrinsics.checkNotNull(paint);
        paint.setAntiAlias(true);
        Paint paint2 = this.f;
        Intrinsics.checkNotNull(paint2);
        paint2.setDither(true);
        Paint paint3 = this.f;
        Intrinsics.checkNotNull(paint3);
        paint3.setStyle(Paint.Style.STROKE);
        Paint paint4 = this.f;
        Intrinsics.checkNotNull(paint4);
        paint4.setStrokeCap(Paint.Cap.ROUND);
    }
}
