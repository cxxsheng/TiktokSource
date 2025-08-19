package X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.utils.UnitExtKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gO2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1167830gO2 {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Type inference failed for: r6v0, types: [X.04Aq] */
    public static C1096904Aq LIZ(int i, boolean z) {
        String str;
        String str2 = "#26FFFFFF";
        if (z) {
            str = "#26FFFFFF";
        } else {
            str = "#FFFFFF";
        }
        String str3 = "#05000000";
        if (i != 0) {
            if (i == 1) {
                str3 = "#00000000";
                str = "#FFFFFF";
            } else if (i == 2) {
                str = "#50FFFFFF";
                str3 = "#00000000";
            }
        } else {
            if (!z) {
                str2 = "#FFFFFF";
            }
            str = str2;
        }
        return new Drawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str), new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF")}, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str3), UnitExtKt.LIZIZ(10), UnitExtKt.LIZIZ(10), UnitExtKt.LIZIZ(0), UnitExtKt.LIZIZ(4)) { // from class: X.04Aq
            public final int LIZ;
            public final int[] LIZIZ;
            public final int LIZLLL;
            public final int LJFF;
            public final int LJI;
            public final int LJII;
            public final int LJIIIIZZ;
            public RectF LJIIIZ;
            public Paint LJIIJ;
            public final float[] LIZJ = null;
            public final LinearGradient LJ = null;

            @Override // android.graphics.drawable.Drawable
            public final int getOpacity() {
                return -3;
            }

            @Override // android.graphics.drawable.Drawable
            public final void setAlpha(int i2) {
                Paint paint = this.LJIIJ;
                if (paint != null) {
                    paint.setAlpha(i2);
                }
            }

            @Override // android.graphics.drawable.Drawable
            public final void setColorFilter(ColorFilter colorFilter) {
                Paint paint = this.LJIIJ;
                if (paint != null) {
                    paint.setColorFilter(colorFilter);
                }
            }

            @Override // android.graphics.drawable.Drawable
            public final void draw(Canvas canvas) {
                Intrinsics.checkNotNullParameter(canvas, "canvas");
                if (this.LJIIIZ == null) {
                    Rect bounds = getBounds();
                    Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
                    int i2 = bounds.left;
                    int i3 = this.LJI;
                    float f = (i2 + i3) - this.LJII;
                    int i4 = bounds.top + i3;
                    int i5 = this.LJIIIIZZ;
                    this.LJIIIZ = new RectF(f, i4 - i5, (bounds.right - i3) - r1, (bounds.bottom - i3) - i5);
                }
                if (this.LJIIJ == null) {
                    Paint paint = new Paint();
                    this.LJIIJ = paint;
                    boolean z2 = true;
                    paint.setAntiAlias(true);
                    Paint paint2 = this.LJIIJ;
                    if (paint2 != null) {
                        paint2.setShadowLayer(this.LJI, this.LJII, this.LJIIIIZZ, this.LIZLLL);
                    }
                    int[] iArr = this.LIZIZ;
                    if (iArr != null && iArr.length > 1) {
                        float[] fArr = this.LIZJ;
                        if (fArr == null || fArr.length == 0 || fArr.length != iArr.length) {
                            z2 = false;
                        }
                        Paint paint3 = this.LJIIJ;
                        if (paint3 != null) {
                            LinearGradient linearGradient = this.LJ;
                            if (linearGradient == null) {
                                RectF rectF = this.LJIIIZ;
                                float[] fArr2 = null;
                                if (rectF != null) {
                                    float f2 = rectF.left;
                                    float f3 = rectF.right;
                                    int[] iArr2 = this.LIZIZ;
                                    if (z2) {
                                        fArr2 = this.LIZJ;
                                    }
                                    linearGradient = new LinearGradient(f2, 0.0f, f3, 0.0f, iArr2, fArr2, Shader.TileMode.CLAMP);
                                } else {
                                    linearGradient = null;
                                }
                            }
                            paint3.setShader(linearGradient);
                        }
                    } else {
                        Paint paint4 = this.LJIIJ;
                        if (paint4 != null) {
                            paint4.setColor(this.LIZ);
                        }
                    }
                }
                RectF rectF2 = this.LJIIIZ;
                if (rectF2 != null && this.LJIIJ != null) {
                    Intrinsics.checkNotNull(rectF2);
                    int i6 = this.LJFF;
                    float f4 = i6;
                    float f5 = i6;
                    Paint paint5 = this.LJIIJ;
                    Intrinsics.checkNotNull(paint5);
                    canvas.drawRoundRect(rectF2, f4, f5, paint5);
                }
            }

            {
                this.LIZ = i;
                this.LIZIZ = iArr;
                this.LIZLLL = i;
                this.LJFF = i;
                this.LJI = i;
                this.LJII = i;
                this.LJIIIIZZ = i;
            }
        };
    }
}
