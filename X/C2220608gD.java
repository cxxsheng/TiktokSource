package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08gD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2220608gD extends View {
    public C2220708gE a;
    public C2220708gE b;
    public final float c;
    public final Paint d;

    public final C2220708gE getAnchor1() {
        return this.a;
    }

    public final C2220708gE getAnchor2() {
        return this.b;
    }

    public final float getLineWidth() {
        return this.c;
    }

    public final void setAnchor1(C2220708gE c2220708gE) {
        this.a = c2220708gE;
    }

    public final void setAnchor2(C2220708gE c2220708gE) {
        this.b = c2220708gE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2220608gD(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = C850710XIs.LIZIZ(20);
        Paint paint = new Paint();
        paint.setStrokeWidth(C850710XIs.LIZIZ(2));
        this.d = paint;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ut.SearchAutoPlayLineView", "com_ss_android_ugc_aweme_search_utils_SearchAutoPlayLineView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        C2220708gE c2220708gE = this.a;
        if (c2220708gE != null) {
            this.d.setColor(c2220708gE.LIZJ);
            int i = c2220708gE.LIZ;
            float f = this.c;
            int i2 = c2220708gE.LIZIZ;
            canvas.drawLine(i - f, i2, i + f, i2, this.d);
            int i3 = c2220708gE.LIZ;
            int i4 = c2220708gE.LIZIZ;
            float f2 = this.c;
            canvas.drawLine(i3, i4 - f2, i3, i4 + f2, this.d);
        }
        C2220708gE c2220708gE2 = this.b;
        if (c2220708gE2 != null) {
            this.d.setColor(c2220708gE2.LIZJ);
            int i5 = c2220708gE2.LIZ;
            float f3 = this.c;
            int i6 = c2220708gE2.LIZIZ;
            canvas.drawLine(i5 - f3, i6, i5 + f3, i6, this.d);
            int i7 = c2220708gE2.LIZ;
            int i8 = c2220708gE2.LIZIZ;
            float f4 = this.c;
            canvas.drawLine(i7, i8 - f4, i7, i8 + f4, this.d);
        }
    }
}
