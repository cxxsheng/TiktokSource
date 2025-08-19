package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* renamed from: X.0Wh9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class C834160Wh9 extends FrameLayout {
    public final C834170WhA a;

    public void setRadii(int[] iArr) {
        C834170WhA c834170WhA = this.a;
        int i = 0;
        do {
            float[] fArr = c834170WhA.LJFF;
            float f = iArr[i];
            fArr[i] = f;
            if (c834170WhA.LJI < f) {
                c834170WhA.LJI = f;
            }
            i++;
        } while (i < 8);
        View view = c834170WhA.LJII;
        if (view != null) {
            view.invalidate();
        }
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
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.p.too3.ui.RoundFrameLayout", "com_bytedance_ies_ugc_aweme_poi_toolkit_ui_RoundFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setRadius(int i) {
        C834170WhA c834170WhA = this.a;
        float f = i;
        c834170WhA.LJI = f;
        float[] fArr = c834170WhA.LJFF;
        fArr[1] = f;
        fArr[0] = f;
        fArr[3] = f;
        fArr[2] = f;
        fArr[5] = f;
        fArr[4] = f;
        fArr[7] = f;
        fArr[6] = f;
        View view = c834170WhA.LJII;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        C834170WhA c834170WhA = this.a;
        if (c834170WhA.LJI > 0.0f) {
            canvas.saveLayer(c834170WhA.LIZIZ, null, 31);
        }
        super.draw(canvas);
        C834170WhA c834170WhA2 = this.a;
        if (c834170WhA2.LJI > 0.0f) {
            c834170WhA2.LIZ.reset();
            c834170WhA2.LIZJ.reset();
            c834170WhA2.LIZ.setAntiAlias(true);
            c834170WhA2.LIZ.setStyle(Paint.Style.FILL);
            c834170WhA2.LIZ.setXfermode(c834170WhA2.LJ);
            c834170WhA2.LIZJ.addRoundRect(c834170WhA2.LIZIZ, c834170WhA2.LJFF, Path.Direction.CCW);
            c834170WhA2.LIZLLL.reset();
            c834170WhA2.LIZLLL.addRect(c834170WhA2.LIZIZ, Path.Direction.CCW);
            c834170WhA2.LIZLLL.op(c834170WhA2.LIZJ, Path.Op.DIFFERENCE);
            canvas.drawPath(c834170WhA2.LIZLLL, c834170WhA2.LIZ);
            c834170WhA2.LIZ.setXfermode(null);
            canvas.restore();
        }
    }

    public C834160Wh9(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C834170WhA c834170WhA = new C834170WhA();
        this.a = c834170WhA;
        if (getBackground() == null) {
            setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000"));
        }
        c834170WhA.LJII = this;
        c834170WhA.LJFF = new float[8];
        c834170WhA.LIZ = new Paint();
        c834170WhA.LIZIZ = new RectF();
        c834170WhA.LIZJ = new Path();
        c834170WhA.LIZLLL = new Path();
        c834170WhA.LJ = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        C834170WhA c834170WhA = this.a;
        RectF rectF = c834170WhA.LIZIZ;
        if (rectF != null && c834170WhA.LJI > 0.0f) {
            rectF.set(0.0f, 0.0f, i, i2);
        }
    }
}
