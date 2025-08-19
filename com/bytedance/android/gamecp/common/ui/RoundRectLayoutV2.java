package com.bytedance.android.gamecp.common.ui;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes12.dex */
public class RoundRectLayoutV2 extends FrameLayout {
    public RectF a;
    public final float[] b;
    public int c;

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
                CatcherTrace.reportThrowable(e, "c.b.a.g.com.ui.RoundRectLayoutV2", "com_bytedance_android_gamecp_common_ui_RoundRectLayoutV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int iSaveLayer = canvas.saveLayer(this.a, null, 31);
        super.dispatchDraw(canvas);
        Path path = new Path();
        path.reset();
        path.addRoundRect(this.a, this.b, Path.Direction.CW);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        if (Build.VERSION.SDK_INT < 27) {
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            paint.setStyle(Paint.Style.FILL);
            canvas.drawPath(path, paint);
        } else {
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
            Path path2 = new Path();
            RectF rectF = this.a;
            path2.addRect(rectF.left, rectF.top, rectF.width(), this.a.height(), Path.Direction.CW);
            path2.op(path, Path.Op.DIFFERENCE);
            canvas.drawPath(path2, paint);
        }
        canvas.restoreToCount(iSaveLayer);
    }

    public RoundRectLayoutV2(Context context, AttributeSet attributeSet) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        super(context, attributeSet, 0);
        float[] fArr = new float[8];
        this.b = fArr;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04081c, R.attr.__res_0x7f040830, R.attr.__res_0x7f040af8, R.attr.__res_0x7f040b11, R.attr.__res_0x7f040b2d, R.attr.__res_0x7f040b2e});
        this.c = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1);
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, -1);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
        int dimensionPixelSize4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, -1);
        if (dimensionPixelSize == -1) {
            f = this.c;
        } else {
            f = dimensionPixelSize;
        }
        fArr[0] = f;
        if (dimensionPixelSize == -1) {
            f2 = this.c;
        } else {
            f2 = dimensionPixelSize;
        }
        fArr[1] = f2;
        if (dimensionPixelSize2 == -1) {
            f3 = this.c;
        } else {
            f3 = dimensionPixelSize2;
        }
        fArr[2] = f3;
        if (dimensionPixelSize2 == -1) {
            f4 = this.c;
        } else {
            f4 = dimensionPixelSize2;
        }
        fArr[3] = f4;
        if (dimensionPixelSize3 == -1) {
            f5 = this.c;
        } else {
            f5 = dimensionPixelSize3;
        }
        fArr[4] = f5;
        if (dimensionPixelSize3 == -1) {
            f6 = this.c;
        } else {
            f6 = dimensionPixelSize3;
        }
        fArr[5] = f6;
        if (dimensionPixelSize4 == -1) {
            f7 = this.c;
        } else {
            f7 = dimensionPixelSize4;
        }
        fArr[6] = f7;
        if (dimensionPixelSize4 == -1) {
            f8 = this.c;
        } else {
            f8 = dimensionPixelSize4;
        }
        fArr[7] = f8;
        typedArrayObtainStyledAttributes.recycle();
        this.a = new RectF();
    }

    public final void LIZ(float f, float f2, float f3, float f4) {
        float[] fArr = this.b;
        if (fArr != null) {
            fArr[0] = f;
            fArr[1] = f;
            fArr[2] = f2;
            fArr[3] = f2;
            fArr[4] = f3;
            fArr[5] = f3;
            fArr[6] = f4;
            fArr[7] = f4;
            invalidate();
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.a.left = getPaddingLeft();
        this.a.top = getPaddingTop();
        this.a.right = i - getPaddingRight();
        this.a.bottom = i2 - getPaddingBottom();
    }
}
