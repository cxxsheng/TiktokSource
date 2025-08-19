package X;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Bod, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2220441Bod extends View {
    public boolean a;
    public float[] b;
    public final float[] c;
    public final C2220451Boe d;
    public final C2220461Bof e;

    public final float[] getElementBounds() {
        return this.c;
    }

    public final float[] getPreviewCenterPoint() {
        return this.b;
    }

    public final boolean getShouldRuleShow() {
        return this.a;
    }

    public final void setShouldRuleShow(boolean z) {
        this.a = z;
    }

    public final void setPreviewCenterPoint(float[] fArr) {
        Intrinsics.checkNotNullParameter(fArr, "<set-?>");
        this.b = fArr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2220441Bod(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new float[2];
        this.c = new float[8];
        this.d = new C2220451Boe(this);
        this.e = new C2220461Bof(this);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ima1.w.ElementEditView", "com_ss_android_ugc_aweme_tools_imagetemplate_widget_ElementEditView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        C2220461Bof c2220461Bof = this.e;
        c2220461Bof.getClass();
        if (c2220461Bof.LIZIZ.getShouldRuleShow()) {
            canvas.save();
            float width = c2220461Bof.LIZIZ.getWidth();
            float height = c2220461Bof.LIZIZ.getHeight();
            float f = 2;
            float f2 = (c2220461Bof.LIZIZ.getElementBounds()[2] + c2220461Bof.LIZIZ.getElementBounds()[6]) / f;
            float f3 = (c2220461Bof.LIZIZ.getElementBounds()[1] + c2220461Bof.LIZIZ.getElementBounds()[5]) / f;
            float f4 = c2220461Bof.LIZIZ.getPreviewCenterPoint()[0];
            float f5 = c2220461Bof.LIZIZ.getPreviewCenterPoint()[1];
            if (Math.abs(f4 - f2) < 4.0f) {
                canvas.drawLine(f4, 0.0f, f4, height, c2220461Bof.LIZ);
            }
            if (Math.abs(f5 - f3) < 4.0f) {
                canvas.drawLine(0.0f, f5, width, f5, c2220461Bof.LIZ);
            }
            canvas.restore();
        }
        C2220451Boe c2220451Boe = this.d;
        c2220451Boe.getClass();
        if (c2220451Boe.LJII.getElementBounds().length == 8) {
            for (float f6 : c2220451Boe.LJII.getElementBounds()) {
                if (Float.compare(f6, 0.0f) != 0) {
                    canvas.save();
                    canvas.translate((c2220451Boe.LJII.getElementBounds()[2] + c2220451Boe.LJII.getElementBounds()[6]) / 2.0f, (c2220451Boe.LJII.getElementBounds()[1] + c2220451Boe.LJII.getElementBounds()[5]) / 2.0f);
                    canvas.rotate((float) Math.toDegrees((float) Math.atan((c2220451Boe.LJII.getElementBounds()[7] - c2220451Boe.LJII.getElementBounds()[5]) / (c2220451Boe.LJII.getElementBounds()[6] - c2220451Boe.LJII.getElementBounds()[4]))));
                    double d = 2;
                    float f7 = 2;
                    float fSqrt = ((float) Math.sqrt(((float) Math.pow(c2220451Boe.LJII.getElementBounds()[6] - c2220451Boe.LJII.getElementBounds()[4], d)) + ((float) Math.pow(c2220451Boe.LJII.getElementBounds()[7] - c2220451Boe.LJII.getElementBounds()[5], d)))) + (c2220451Boe.LIZ * f7);
                    float fSqrt2 = ((float) Math.sqrt(((float) Math.pow(c2220451Boe.LJII.getElementBounds()[6] - c2220451Boe.LJII.getElementBounds()[0], d)) + ((float) Math.pow(c2220451Boe.LJII.getElementBounds()[7] - c2220451Boe.LJII.getElementBounds()[1], d)))) + (c2220451Boe.LIZIZ * f7);
                    c2220451Boe.LJFF.set((-fSqrt) / 2.0f, fSqrt2 / 2.0f, fSqrt / 2.0f, (-fSqrt2) / 2.0f);
                    canvas.drawRect(c2220451Boe.LJFF, c2220451Boe.LIZLLL);
                    float f8 = c2220451Boe.LIZJ * f7;
                    float f9 = fSqrt + f8;
                    float f10 = fSqrt2 + f8;
                    c2220451Boe.LJI.set((-f9) / 2.0f, f10 / 2.0f, f9 / 2.0f, (-f10) / 2.0f);
                    canvas.drawRect(c2220451Boe.LJI, c2220451Boe.LJ);
                    canvas.restore();
                    return;
                }
            }
        }
    }
}
