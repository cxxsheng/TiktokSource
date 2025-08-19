package X;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.hybrid_impl.lynx.ui.gamecpWaveProgress.GradientDirection;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wj8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C835390Wj8 extends View {
    public final Paint a;
    public final Path b;
    public final int c;
    public final int d;
    public final Path e;
    public float f;
    public float g;
    public ValueAnimator h;
    public int[] i;
    public GradientDirection j;

    public final void setColors(int[] colors) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        this.i = colors;
        invalidate();
    }

    public final void setGradientDirection(GradientDirection direction) {
        Intrinsics.checkNotNullParameter(direction, "direction");
        this.j = direction;
        invalidate();
    }

    public final void setProgress(float f) {
        this.f = f / 100;
        invalidate();
    }

    public static float[] LIZ(int[] iArr) {
        float[] fArr = new float[iArr.length];
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            fArr[i2] = i2 / (iArr.length - 1);
            i++;
            i2++;
        }
        return fArr;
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
                CatcherTrace.reportThrowable(e, "c.b.a.g.hyb.ly.ui.gam104.GamecpWaveProgressView", "com_bytedance_android_gamecp_hybrid_impl_lynx_ui_gamecpWaveProgress_GamecpWaveProgressView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C835390Wj8(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        this.a = paint;
        this.b = new Path();
        this.c = UtilityKotlinExtentionsKt.LIZJ(3);
        this.d = UtilityKotlinExtentionsKt.LIZJ(30);
        this.e = new Path();
        this.i = new int[]{C826900WPd.LIZJ(R.color.__res_0x7f060d1a), C826900WPd.LIZJ(R.color.__res_0x7f060d1b), C826900WPd.LIZJ(R.color.__res_0x7f060d1c)};
        this.j = GradientDirection.DIAGONAL_BOTTOM_LEFT_TO_TOP_RIGHT;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        LinearGradient linearGradient;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float fMin = Math.min(width, height);
        this.e.reset();
        this.e.addCircle(width, height, fMin, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.e);
        canvas.drawColor(0);
        this.b.reset();
        int i = C835400Wj9.LIZ[this.j.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        float f = 2;
                        float height2 = getHeight();
                        int[] iArr = this.i;
                        linearGradient = new LinearGradient(getWidth() / f, (1.0f - this.f) * getHeight(), getWidth() / f, height2, iArr, LIZ(iArr), Shader.TileMode.CLAMP);
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    float height3 = getHeight() * (1.0f - (this.f * 0.5f));
                    float width2 = getWidth();
                    float height4 = (1.0f - (this.f * 0.5f)) * getHeight();
                    int[] iArr2 = this.i;
                    linearGradient = new LinearGradient(0.0f, height3, width2, height4, iArr2, LIZ(iArr2), Shader.TileMode.CLAMP);
                }
            } else {
                float height5 = (1.0f - this.f) * getHeight();
                float width3 = getWidth();
                float height6 = getHeight();
                int[] iArr3 = this.i;
                linearGradient = new LinearGradient(0.0f, height5, width3, height6, iArr3, LIZ(iArr3), Shader.TileMode.CLAMP);
            }
        } else {
            float height7 = getHeight();
            float width4 = getWidth();
            float height8 = (1.0f - this.f) * getHeight();
            int[] iArr4 = this.i;
            linearGradient = new LinearGradient(0.0f, height7, width4, height8, iArr4, LIZ(iArr4), Shader.TileMode.CLAMP);
        }
        this.a.setShader(linearGradient);
        this.b.moveTo((-this.d) + this.g, (1.0f - this.f) * getHeight());
        int i2 = -this.d;
        while (true) {
            int width5 = getWidth();
            int i3 = this.d;
            if (i2 <= width5 + i3) {
                float f2 = i3;
                this.b.rQuadTo(f2 / 4.0f, -this.c, f2 / 2.0f, 0.0f);
                Path path = this.b;
                float f3 = this.d;
                path.rQuadTo(f3 / 4.0f, this.c, f3 / 2.0f, 0.0f);
                i2 += this.d;
            } else {
                this.b.lineTo(getWidth(), getHeight());
                this.b.lineTo(0.0f, getHeight());
                this.b.close();
                canvas.drawPath(this.b, this.a);
                canvas.restore();
                return;
            }
        }
    }
}
