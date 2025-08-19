package com.bytedance.android.ec.common.impl.view;

import X.C0XNL;
import X.C834110Wh4;
import X.InterfaceC834120Wh5;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class RoundCornerLinearlayout extends LinearLayout implements InterfaceC834120Wh5 {
    public final C834110Wh4 a;

    @Override // X.InterfaceC834120Wh5
    public final void LJFF() {
        invalidate();
    }

    @Override // X.InterfaceC834120Wh5
    public final void LIZLLL(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.draw(canvas);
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.v.RoundCornerLinearlayout", "com_bytedance_android_ec_common_impl_view_RoundCornerLinearlayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        C834110Wh4 c834110Wh4 = this.a;
        c834110Wh4.getClass();
        if (c834110Wh4.LIZIZ == 0 && c834110Wh4.LIZLLL == 0 && c834110Wh4.LIZJ == 0 && c834110Wh4.LJ == 0) {
            c834110Wh4.LIZ.LIZLLL(canvas);
            return;
        }
        int iSaveLayer = canvas.saveLayer(c834110Wh4.LJFF, c834110Wh4.LJIIIIZZ);
        c834110Wh4.LJII.reset();
        c834110Wh4.LJII.addRoundRect(c834110Wh4.LJFF, c834110Wh4.LJI, Path.Direction.CW);
        canvas.drawPath(c834110Wh4.LJII, c834110Wh4.LJIIIIZZ);
        c834110Wh4.LJIIIIZZ.setXfermode(c834110Wh4.LJIIIZ);
        canvas.saveLayer(c834110Wh4.LJFF, c834110Wh4.LJIIIIZZ);
        c834110Wh4.LIZ.LIZLLL(canvas);
        c834110Wh4.LJIIIIZZ.setXfermode(null);
        c834110Wh4.LJIIIIZZ.setColorFilter(null);
        canvas.restoreToCount(iSaveLayer);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundCornerLinearlayout(Context context, AttributeSet attributeSet) {
        View view;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        C834110Wh4 c834110Wh4 = new C834110Wh4(this);
        this.a = c834110Wh4;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040553, R.attr.__res_0x7f040559, R.attr.__res_0x7f04055a, R.attr.__res_0x7f040561, R.attr.__res_0x7f040562}, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, dimensionPixelSize);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, dimensionPixelSize);
        int dimensionPixelSize4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, dimensionPixelSize);
        int dimensionPixelSize5 = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, dimensionPixelSize);
        c834110Wh4.LIZIZ = dimensionPixelSize2;
        c834110Wh4.LIZJ = dimensionPixelSize3;
        c834110Wh4.LIZLLL = dimensionPixelSize4;
        c834110Wh4.LJ = dimensionPixelSize5;
        float[] fArr = c834110Wh4.LJI;
        float f = dimensionPixelSize2;
        fArr[0] = f;
        fArr[1] = f;
        float f2 = dimensionPixelSize4;
        fArr[2] = f2;
        fArr[3] = f2;
        float f3 = dimensionPixelSize5;
        fArr[4] = f3;
        fArr[5] = f3;
        float f4 = dimensionPixelSize3;
        fArr[6] = f4;
        fArr[7] = f4;
        if (dimensionPixelSize3 > 0 || dimensionPixelSize2 > 0 || dimensionPixelSize4 > 0 || dimensionPixelSize5 > 0) {
            Object obj = c834110Wh4.LIZ;
            if ((obj instanceof ViewGroup) && (view = (View) obj) != null) {
                view.setWillNotDraw(false);
            }
        }
        c834110Wh4.LIZ.LJFF();
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        C834110Wh4 c834110Wh4 = this.a;
        int width = getWidth();
        int height = getHeight();
        if ((c834110Wh4.LIZIZ != 0 || c834110Wh4.LIZLLL != 0 || c834110Wh4.LJ != 0 || c834110Wh4.LIZJ != 0) && width != 0 && height != 0) {
            c834110Wh4.LJFF.set(0.0f, 0.0f, width, height);
        }
    }
}
