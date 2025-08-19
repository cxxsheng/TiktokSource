package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.049Z, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C049Z extends FrameLayout {
    public final Paint a;
    public final Rect b;
    public boolean c;
    public final LinearGradient[] d;

    public final void LIZ() {
        if (getWidth() != 0 && getHeight() != 0) {
            ArraysKt___ArraysJvmKt.fill$default(this.d, (Object) null, 0, 0, 6, (Object) null);
            if (this.b.left > 0) {
                this.d[0] = new LinearGradient(0.0f, 0.0f, this.b.left, 0.0f, new int[]{0, -1}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
            }
            if (this.b.right > 0) {
                this.d[1] = new LinearGradient(getWidth() - this.b.right, 0.0f, getWidth(), 0.0f, new int[]{-1, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
            }
            if (this.b.top > 0) {
                this.d[2] = new LinearGradient(0.0f, 0.0f, 0.0f, this.b.top, new int[]{0, -1}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
            }
            if (this.b.bottom > 0) {
                this.d[3] = new LinearGradient(0.0f, getHeight() - this.b.bottom, 0.0f, getHeight(), new int[]{-1, 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
            }
            invalidate();
        }
    }

    public final void setEnableGradient(boolean z) {
        this.c = z;
        invalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C049Z(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        this.a = paint;
        this.b = new Rect();
        this.c = true;
        LinearGradient[] linearGradientArr = new LinearGradient[4];
        int i = 0;
        do {
            linearGradientArr[i] = null;
            i++;
        } while (i < 4);
        this.d = linearGradientArr;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.wid.EdgeGradientFrameLayout", "com_bytedance_android_shopping_anchorv4_widgets_EdgeGradientFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (!this.c) {
            super.dispatchDraw(canvas);
            return;
        }
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        super.dispatchDraw(canvas);
        for (LinearGradient linearGradient : this.d) {
            if (linearGradient != null) {
                this.a.setShader(linearGradient);
                canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.a);
            }
        }
        canvas.restoreToCount(iSaveLayer);
    }

    public final void LIZIZ(int i, int i2) {
        Rect rect = this.b;
        rect.left = i;
        rect.top = 0;
        rect.right = i2;
        rect.bottom = 0;
        LIZ();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        LIZ();
    }
}
