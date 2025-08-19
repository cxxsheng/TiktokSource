package X;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ReplacementSpan;
import android.view.MotionEvent;
import android.view.View;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.04Ft, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1110204Ft extends ReplacementSpan implements InterfaceC1041170d5k {
    public final Drawable a;
    public final int b;
    public final int c = UnitUtils.px2dp(1.0d);
    public int d = 1;
    public int e = 1;
    public final Drawable f;
    public boolean g;
    public float h;

    public C1110204Ft(Drawable drawable, int i) {
        Drawable drawableMutate;
        this.a = drawable;
        this.b = i;
        if (drawable != null) {
            drawableMutate = drawable.mutate();
        } else {
            drawableMutate = null;
        }
        this.f = drawableMutate;
    }

    @Override // X.InterfaceC1041170d5k
    public void onTouchEvent(View widget, MotionEvent event, TextExtraStruct textExtraStruct) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return;
            }
            this.g = false;
            return;
        }
        this.g = true;
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Rect rect;
        float fMeasureText;
        Intrinsics.checkNotNullParameter(paint, "paint");
        Drawable drawable = this.f;
        if (drawable == null || (rect = drawable.getBounds()) == null) {
            rect = new Rect(0, 0, UnitUtils.px2dp(2.0d), 0);
        }
        if (TextUtils.isEmpty(charSequence)) {
            fMeasureText = 0.0f;
        } else {
            fMeasureText = paint.measureText(charSequence, i, i2);
        }
        this.h = fMeasureText;
        return MathKt__MathJVMKt.roundToInt(fMeasureText) + (rect.right - rect.left);
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Number numberValueOf;
        int i6;
        int i7;
        int iIntValue;
        Rect bounds;
        Rect bounds2;
        int i8;
        BitmapDrawable bitmapDrawable;
        Rect bounds3;
        int i9;
        Rect bounds4;
        Canvas canvas2 = canvas;
        Intrinsics.checkNotNullParameter(canvas2, "canvas");
        Intrinsics.checkNotNullParameter(paint, "paint");
        int i10 = 0;
        if (charSequence != null && charSequence.length() != 0) {
            canvas2.save();
            int iArgb = this.b;
            if (this.g) {
                iArgb = Color.argb(MathKt__MathJVMKt.roundToInt(Color.alpha(iArgb) * 0.75f), Color.red(iArgb), Color.green(iArgb), Color.blue(iArgb));
            }
            TextPaint textPaint = new TextPaint(paint);
            textPaint.setColor(iArgb);
            if (this.e == 2) {
                Drawable drawable = this.f;
                if (drawable != null && (bounds4 = drawable.getBounds()) != null) {
                    i9 = bounds4.right;
                } else {
                    i9 = 0;
                }
                canvas2.drawText(charSequence, i, i2, f + i9, i4, textPaint);
            } else {
                canvas2 = canvas2;
                canvas2.drawText(charSequence, i, i2, f, i4, textPaint);
            }
            if (this.f != null) {
                Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
                int i11 = this.d;
                Integer numValueOf = null;
                if (i11 == 2) {
                    int i12 = (((fontMetricsInt.descent + i4) + i4) + fontMetricsInt.ascent) / 2;
                    Drawable drawable2 = this.f;
                    if (drawable2 != null && (bounds3 = drawable2.getBounds()) != null) {
                        i10 = bounds3.bottom / 2;
                    }
                    numberValueOf = Integer.valueOf(i12 - i10);
                } else if (i11 == 3) {
                    if (i4 > 145) {
                        i7 = (fontMetricsInt.descent + i4) / 2;
                        Drawable drawable3 = this.f;
                        if (drawable3 != null && (bounds2 = drawable3.getBounds()) != null) {
                            numValueOf = Integer.valueOf(bounds2.bottom);
                        }
                        Intrinsics.checkNotNull(numValueOf);
                        iIntValue = (numValueOf.intValue() * 3) / 2;
                    } else if (i4 > 100) {
                        i7 = (fontMetricsInt.descent + i4) / 2;
                        Drawable drawable4 = this.f;
                        if (drawable4 != null && (bounds = drawable4.getBounds()) != null) {
                            numValueOf = Integer.valueOf(bounds.bottom);
                        }
                        Intrinsics.checkNotNull(numValueOf);
                        iIntValue = numValueOf.intValue();
                    } else {
                        i6 = (fontMetricsInt.descent + i4) / 2;
                        numberValueOf = Integer.valueOf(i6);
                    }
                    i6 = i7 + iIntValue;
                    numberValueOf = Integer.valueOf(i6);
                } else {
                    numberValueOf = Float.valueOf(fontMetricsInt.ascent + 0.0f + i4 + this.c);
                }
                if (this.e == 2) {
                    canvas2.translate(f, numberValueOf.floatValue());
                } else {
                    canvas2.translate(this.h + f + 1.0f, numberValueOf.floatValue());
                }
                Drawable drawable5 = this.a;
                if ((drawable5 instanceof BitmapDrawable) && (bitmapDrawable = (BitmapDrawable) drawable5) != null) {
                    bitmapDrawable.setAntiAlias(true);
                }
                Drawable drawable6 = this.f;
                Intrinsics.checkNotNull(drawable6);
                if (this.g) {
                    i8 = 191;
                } else {
                    i8 = 255;
                }
                drawable6.setAlpha(i8);
                Drawable drawable7 = this.f;
                Intrinsics.checkNotNull(drawable7);
                drawable7.draw(canvas2);
            }
            canvas2.restore();
        }
    }
}
