package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.047a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C10875047a extends TextView {
    public boolean a;
    public final Paint b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10875047a(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(-1);
        this.b = paint;
    }

    @Override // android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea13.gal.w.BottomIndicatorTextView", "com_bytedance_android_shopping_anchorv4_voavhs_headv2_gallery_widget_BottomIndicatorTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int iLIZ;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.a) {
            if (getWidth() > C357840Dtj.LIZ(63)) {
                iLIZ = C357840Dtj.LIZ(63);
            } else {
                iLIZ = C357840Dtj.LIZ(20);
            }
            float f = iLIZ;
            float fLIZ = C357840Dtj.LIZ(2);
            float f2 = 2;
            canvas.drawRoundRect((getWidth() - f) / f2, getHeight() - fLIZ, (getWidth() + f) / f2, getHeight(), fLIZ, fLIZ, this.b);
        }
    }
}
