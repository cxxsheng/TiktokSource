package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.040X, reason: invalid class name */
/* loaded from: classes12.dex */
public class C040X extends FrameLayout {
    public boolean a;
    public double b;
    public double c;
    public double d;

    public final boolean getAdjustWidth() {
        return this.a;
    }

    public final double getBestRatio() {
        return this.b;
    }

    public final double getMaxRatio() {
        return this.c;
    }

    public final double getMinRatio() {
        return this.d;
    }

    public final void setAdjustWidth(boolean z) {
        this.a = z;
    }

    public final void setBestRatio(double d) {
        this.b = d;
    }

    public final void setMaxRatio(double d) {
        this.c = d;
    }

    public final void setMinRatio(double d) {
        this.d = d;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.RatioLimitedFrameLayout", "com_ss_android_ugc_aweme_feed_ui_RatioLimitedFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C040X(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = true;
        this.b = 1.0d;
        this.c = Double.MAX_VALUE;
    }

    public final Pair<Integer, Integer> LIZ(int i, int i2) {
        if (i != 0 && i2 != 0) {
            double d = i;
            double d2 = i2;
            double d3 = d / d2;
            if (d3 <= this.c && d3 >= this.d) {
                return TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i2));
            }
            if (this.a) {
                return TuplesKt.to(Integer.valueOf((int) (d2 * this.b)), Integer.valueOf(i2));
            }
            return TuplesKt.to(Integer.valueOf(i), Integer.valueOf((int) (d / this.b)));
        }
        return TuplesKt.to(0, 0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        Pair<Integer, Integer> pairLIZ = LIZ(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        super.onMeasure(pairLIZ.getFirst().intValue() | 1073741824, pairLIZ.getSecond().intValue() | 1073741824);
        Pair<Integer, Integer> pairLIZ2 = LIZ(getMeasuredWidth(), getMeasuredHeight());
        setMeasuredDimension(pairLIZ2.getFirst().intValue(), pairLIZ2.getSecond().intValue());
    }
}
