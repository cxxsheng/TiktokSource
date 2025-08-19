package com.alibaba.gaiax.render.view.basic.spannable;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.style.ReplacementSpan;
import androidx.core.graphics.drawable.RoundedBitmapDrawable;
import androidx.core.graphics.drawable.RoundedBitmapDrawableFactory;
import com.alibaba.gaiax.template.GXSize;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class BitmapImageSpan extends ReplacementSpan {
    public static final Companion Companion = new Companion();
    public final AnchorPoint anchorPoint;
    public final Drawable drawable;
    public final int leftOffsetPX;
    public final float mCorners;
    public final int offset;
    public final int rightOffsetPX;

    public enum AnchorPoint {
        CENTER,
        LINE_BOTTOM,
        TOP
    }

    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AnchorPoint.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[AnchorPoint.LINE_BOTTOM.ordinal()] = 1;
            iArr[AnchorPoint.CENTER.ordinal()] = 2;
            iArr[AnchorPoint.TOP.ordinal()] = 3;
        }
    }

    public static final class Companion {
        public final AnchorPoint getAnchorPoint(String str) {
            if (str != null) {
                int iHashCode = str.hashCode();
                if (iHashCode != -1383228885) {
                    if (iHashCode != -1364013995) {
                        if (iHashCode == 115029 && str.equals("top")) {
                            return AnchorPoint.TOP;
                        }
                    } else if (str.equals("center")) {
                        return AnchorPoint.CENTER;
                    }
                } else if (str.equals("bottom")) {
                    return AnchorPoint.LINE_BOTTOM;
                }
            }
            return AnchorPoint.CENTER;
        }
    }

    private final void scaleDrawableWithAspectRatio(Bitmap bitmap, int i, int i2) {
        float f;
        int i3;
        int i4;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f2 = 1.0f;
        if (i > 0) {
            f = width / i;
        } else {
            f = 1.0f;
        }
        if (i2 > 0) {
            f2 = height / i2;
        }
        float fMax = Math.max(f, f2);
        Drawable drawable = this.drawable;
        if (width > 0 && fMax != 0.0f) {
            i3 = (int) (width / fMax);
        } else {
            i3 = 0;
        }
        if (height > 0 && fMax != 0.0f) {
            i4 = (int) (height / fMax);
        } else {
            i4 = 0;
        }
        drawable.setBounds(0, 0, i3, i4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BitmapImageSpan(Context context, Bitmap bitmap, int i, int i2) {
        Float fValueOf = Float.valueOf(0.0f);
        this(context, bitmap, i, i2, fValueOf, fValueOf, fValueOf, fValueOf, true, AnchorPoint.LINE_BOTTOM);
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence text, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        Intrinsics.checkNotNullParameter(text, "text");
        return this.drawable.getBounds().right + this.rightOffsetPX + this.leftOffsetPX;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BitmapImageSpan(Context context, Bitmap bitmap, int i, int i2, Float f) {
        Float fValueOf = Float.valueOf(0.0f);
        this(context, bitmap, i, i2, f, fValueOf, fValueOf, fValueOf, true, AnchorPoint.LINE_BOTTOM);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BitmapImageSpan(Context context, Bitmap bitmap, int i, int i2, Float f, Float f2) {
        Float fValueOf = Float.valueOf(0.0f);
        this(context, bitmap, i, i2, f, f2, fValueOf, fValueOf, true, AnchorPoint.LINE_BOTTOM);
    }

    public BitmapImageSpan(Context context, Bitmap bitmap, int i, int i2, Float f, Float f2, Float f3) {
        this(context, bitmap, i, i2, f, f2, f3, Float.valueOf(0.0f), true, AnchorPoint.LINE_BOTTOM);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BitmapImageSpan(Context context, Bitmap bitmap, int i, int i2, Float f, Float f2, Float f3, Float f4) {
        this(context, bitmap, i, i2, f, f2, f3, f4, true, AnchorPoint.LINE_BOTTOM);
        Float.valueOf(0.0f);
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence text, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(paint, "paint");
        canvas.save();
        int i6 = WhenMappings.$EnumSwitchMapping$0[this.anchorPoint.ordinal()];
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 == 3) {
                    i5 = this.drawable.getBounds().bottom;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                i5 = ((i5 - i3) + this.drawable.getBounds().bottom) / 2;
            }
        }
        canvas.translate(f + this.leftOffsetPX, ((i5 - this.drawable.getBounds().bottom) + this.offset) * 1.0f);
        this.drawable.draw(canvas);
        canvas.restore();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BitmapImageSpan(Context context, Bitmap bitmap, int i, int i2, Float f, Float f2, Float f3, Float f4, boolean z) {
        this(context, bitmap, i, i2, f, f2, f3, f4, z, AnchorPoint.LINE_BOTTOM);
        Float.valueOf(0.0f);
    }

    public BitmapImageSpan(Context context, Bitmap bitmap, int i, int i2, Float f, Float f2, Float f3, Float f4, boolean z, AnchorPoint anchorPoint) {
        int iDpToIntPx;
        int iDpToIntPx2;
        int iDpToIntPx3;
        float fDpToPx;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(anchorPoint, "anchorPoint");
        this.anchorPoint = anchorPoint;
        if (f != null) {
            iDpToIntPx = GXSize.Companion.dpToIntPx(f.floatValue());
        } else {
            iDpToIntPx = 0;
        }
        this.offset = iDpToIntPx;
        if (f3 != null) {
            iDpToIntPx2 = GXSize.Companion.dpToIntPx(f3.floatValue());
        } else {
            iDpToIntPx2 = 0;
        }
        this.rightOffsetPX = iDpToIntPx2;
        if (f2 != null) {
            iDpToIntPx3 = GXSize.Companion.dpToIntPx(f2.floatValue());
        } else {
            iDpToIntPx3 = 0;
        }
        this.leftOffsetPX = iDpToIntPx3;
        if (f4 != null) {
            fDpToPx = GXSize.Companion.dpToPx(f4.floatValue());
        } else {
            fDpToPx = 0.0f;
        }
        this.mCorners = fDpToPx;
        RoundedBitmapDrawable roundedBitmapDrawableCreate = RoundedBitmapDrawableFactory.create(context.getResources(), bitmap);
        roundedBitmapDrawableCreate.setCornerRadius(fDpToPx);
        this.drawable = roundedBitmapDrawableCreate;
        i = i <= 0 ? bitmap.getWidth() : i;
        i2 = i2 <= 0 ? bitmap.getHeight() : i2;
        if (z) {
            scaleDrawableWithAspectRatio(bitmap, i, i2);
        } else {
            roundedBitmapDrawableCreate.setBounds(0, 0, i, i2);
        }
    }
}
