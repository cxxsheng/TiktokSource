package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.047c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C10877047c extends View {
    public final Integer a;
    public int b;
    public float c;
    public int d;
    public final Paint e;

    public final Integer getColumnSize() {
        return this.a;
    }

    public final int getEdgeSize() {
        return this.b;
    }

    public final float getItemWHRatio() {
        return this.c;
    }

    public final int getSkeletonColor() {
        return this.d;
    }

    public final void setEdgeSize(int i) {
        this.b = i;
    }

    public final void setItemWHRatio(float f) {
        this.c = f;
    }

    public final void setSkeletonColor(int i) {
        this.d = i;
        this.e.setColor(i);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cha2.ui.loa5.DetailSkeletonView", "com_ss_android_ugc_aweme_challenge_ui_loading_DetailSkeletonView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (getWidth() != 0 && getHeight() != 0) {
            Integer num = this.a;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 3;
            }
            int i = iIntValue - 1;
            float width = (getWidth() - (this.b * i)) / iIntValue;
            float f = 0.0f;
            while (f < getHeight()) {
                float f2 = 0.0f;
                for (int i2 = 0; i2 < iIntValue; i2++) {
                    if (i2 == i) {
                        canvas.drawRect(f2, f, getWidth(), f + (width / this.c), this.e);
                    } else {
                        canvas.drawRect(f2, f, f2 + width, f + (width / this.c), this.e);
                        f2 += this.b + width;
                    }
                }
                f += (width / this.c) + this.b;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10877047c(Context context, Integer num) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = num;
        this.b = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.c = 0.75f;
        this.d = 135665699;
        Paint paint = new Paint();
        paint.setColor(this.d);
        paint.setAntiAlias(true);
        this.e = paint;
    }
}
