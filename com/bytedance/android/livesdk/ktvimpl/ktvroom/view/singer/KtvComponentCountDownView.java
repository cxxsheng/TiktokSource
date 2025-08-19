package com.bytedance.android.livesdk.ktvimpl.ktvroom.view.singer;

import X.C0XNL;
import X.C1621630sBy;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class KtvComponentCountDownView extends View {
    public long a;
    public final RectF b;
    public final Paint c;
    public final Paint d;
    public RectF[] e;
    public final float f;
    public int g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KtvComponentCountDownView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setStartTime(long j) {
        this.a = j;
        this.b.setEmpty();
    }

    public final void LIZ(long j) {
        long j2 = this.a;
        if (j > j2) {
            this.b.setEmpty();
            UtilityKotlinExtentionsKt.LJIJI(this);
        } else {
            if (j < j2 - 3000) {
                return;
            }
            long j3 = j2 - PageSessionHandleDelay.DEFAULT;
            RectF rectF = this.b;
            int i = this.g;
            rectF.set(0.0f, 0.0f, i * (((j - j3) * 1.0f) / (j2 - j3)), i);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv1.v.singer.KtvComponentCountDownView", "com_bytedance_android_livesdk_ktvimpl_ktvroom_view_singer_KtvComponentCountDownView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        int i = 0;
        int i2 = 0;
        do {
            RectF rectF = this.e[i2];
            float f = this.f;
            canvas.drawRoundRect(rectF, f, f, this.d);
            i2++;
        } while (i2 < 3);
        canvas.save();
        canvas.clipRect(this.b);
        this.d.setStrokeWidth(UtilityKotlinExtentionsKt.LJIIIZ(1.0f));
        do {
            RectF rectF2 = this.e[i];
            float f2 = this.f;
            canvas.drawRoundRect(rectF2, f2, f2, this.d);
            RectF rectF3 = this.e[i];
            float f3 = this.f;
            canvas.drawRoundRect(rectF3, f3, f3, this.c);
            i++;
        } while (i < 3);
        this.d.setStrokeWidth(0.0f);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.g, 1073741824), View.MeasureSpec.makeMeasureSpec(this.g, 1073741824));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public KtvComponentCountDownView(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.b = new RectF();
        Paint paint = new Paint();
        this.c = paint;
        Paint paint2 = new Paint();
        this.d = paint2;
        this.e = new RectF[]{new RectF(UtilityKotlinExtentionsKt.LJIIIZ(13.0f), UtilityKotlinExtentionsKt.LJIIIZ(13.0f), UtilityKotlinExtentionsKt.LJIIIZ(16.0f), UtilityKotlinExtentionsKt.LJIIIZ(19.0f)), new RectF(UtilityKotlinExtentionsKt.LJIIIZ(7.0f), UtilityKotlinExtentionsKt.LJIIIZ(7.0f), UtilityKotlinExtentionsKt.LJIIIZ(10.0f), UtilityKotlinExtentionsKt.LJIIIZ(19.0f)), new RectF(UtilityKotlinExtentionsKt.LJIIIZ(1.0f), UtilityKotlinExtentionsKt.LJIIIZ(1.0f), UtilityKotlinExtentionsKt.LJIIIZ(4.0f), UtilityKotlinExtentionsKt.LJIIIZ(19.0f))};
        this.f = C1621630sBy.LIZIZ(1.0f);
        this.g = C1621630sBy.LIZJ(21.0f);
        paint.setColor(C1621630sBy.LJ(R.color.__res_0x7f061d90));
        paint.setFakeBoldText(true);
        paint2.setColor(C1621630sBy.LJ(R.color.__res_0x7f062035));
        paint2.setStyle(Paint.Style.FILL_AND_STROKE);
        paint2.setFakeBoldText(true);
        paint2.setShadowLayer(2.0f, 0.0f, 1.0f, C1621630sBy.LJ(R.color.__res_0x7f062034));
    }
}
