package com.alibaba.gaiax.render.view.basic;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.AbsoluteLayout;
import com.alibaba.gaiax.render.view.basic.boxshadow.GXBlurMaskBitmapShadowDrawable;
import com.alibaba.gaiax.render.view.basic.boxshadow.GXBlurMaskShadowDrawable;
import com.alibaba.gaiax.render.view.basic.boxshadow.GXShadowDrawable;
import com.alibaba.gaiax.template.GXBoxShadow;
import com.alibaba.gaiax.template.GXRoundedCorner;
import com.alibaba.gaiax.template.GXSize;
import com.alibaba.gaiax.template.GXStyle;
import com.bytedance.android.replay.ReplayContext;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class GXShadowLayout extends AbsoluteLayout {
    public float bottomLeftBoxRadius;
    public float bottomRightBoxRadius;
    public float boxRadius;
    public final Paint clipPaint;
    public final Path clipPath;
    public float shadowBlur;
    public int shadowColor;
    public final GXShadowDrawable shadowDrawable;
    public float shadowHorizontalOffset;
    public boolean shadowInset;
    public final Path shadowPath;
    public float shadowPathOffsetX;
    public float shadowPathOffsetY;
    public float shadowSpread;
    public float shadowVerticalOffset;
    public float topLeftBoxRadius;
    public float topRightBoxRadius;

    public boolean com_alibaba_gaiax_render_view_basic_GXShadowLayout__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_alibaba_gaiax_render_view_basic_GXShadowLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final float getBottomLeftRadius() {
        return this.bottomLeftBoxRadius;
    }

    public final float getBottomRightRadius() {
        return this.bottomRightBoxRadius;
    }

    public final float getRadius() {
        return this.boxRadius;
    }

    public final int getShadowColor() {
        return this.shadowColor;
    }

    public final float getShadowHorizontalOffset() {
        return this.shadowHorizontalOffset;
    }

    public final float getShadowSpread() {
        return this.shadowSpread;
    }

    public final float getShadowVerticalOffset() {
        return this.shadowVerticalOffset;
    }

    public final float getTopLeftRadius() {
        return this.topLeftBoxRadius;
    }

    public final float getTopRightRadius() {
        return this.topRightBoxRadius;
    }

    public final boolean isShadowInset() {
        return this.shadowInset;
    }

    private final void resetShadowOffset() {
        this.shadowPath.offset(-this.shadowPathOffsetX, -this.shadowPathOffsetY);
        float f = this.shadowSpread;
        float f2 = (-f) + this.shadowHorizontalOffset;
        this.shadowPathOffsetX = f2;
        float f3 = (-f) + this.shadowVerticalOffset;
        this.shadowPathOffsetY = f3;
        this.shadowPath.offset(f2, f3);
        this.shadowDrawable.invalidateCache();
    }

    public GXShadowLayout(Context context) {
        this(context, null, 0);
    }

    private final void drawShadow(Canvas canvas) {
        this.shadowDrawable.draw(canvas);
    }

    public final void setBoxRadius(float f) {
        float fAbs = Math.abs(f);
        this.boxRadius = fAbs;
        setBoxRadius(fAbs, fAbs, fAbs, fAbs);
    }

    public final void setShadowBlur(float f) {
        this.shadowBlur = f;
        this.shadowDrawable.setShadowBlur(f);
        invalidate();
    }

    public final void setShadowColor(int i) {
        this.shadowColor = i;
        this.shadowDrawable.setShadowColor(i);
        invalidate();
    }

    public final void setShadowInset(boolean z) {
        this.shadowInset = z;
        this.shadowDrawable.setShadowInset(z);
        invalidate();
    }

    public final void setShadowSpread(float f) {
        this.shadowSpread = f;
        resetShadowOffset();
        invalidate();
    }

    public final void setShadowXOffset(float f) {
        this.shadowHorizontalOffset = f;
        resetShadowOffset();
        invalidate();
    }

    public final void setShadowYOffset(float f) {
        this.shadowVerticalOffset = f;
        resetShadowOffset();
        invalidate();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        drawShadow(canvas);
        int iSaveLayer = canvas.saveLayer(null, null);
        try {
            super.draw(canvas);
            clipRadius(canvas);
        } finally {
            canvas.restoreToCount(iSaveLayer);
        }
    }

    private final void clipRadius(Canvas canvas) {
        float f = 0;
        if (this.boxRadius > f || this.topLeftBoxRadius > f || this.topRightBoxRadius > f || this.bottomLeftBoxRadius > f || this.bottomRightBoxRadius > f) {
            canvas.drawPath(this.clipPath, this.clipPaint);
        }
    }

    public final void setStyle(GXStyle gXStyle) {
        GXRoundedCorner borderRadius;
        float valueFloat;
        float valueFloat2;
        float valueFloat3;
        if (gXStyle != null) {
            GXBoxShadow boxShadow = gXStyle.getBoxShadow();
            if (boxShadow != null) {
                setShadowYOffset(boxShadow.getYOffset().getValueFloat());
                setShadowXOffset(boxShadow.getXOffset().getValueFloat());
                setShadowColor(boxShadow.getColor().value(getContext()));
                setShadowBlur(boxShadow.getBlurOffset().getValueFloat());
                setShadowSpread(boxShadow.getSpreadOffset().getValueFloat());
            }
            if (gXStyle != null && (borderRadius = gXStyle.getBorderRadius()) != null) {
                GXSize topLeft = borderRadius.getTopLeft();
                float valueFloat4 = 0.0f;
                if (topLeft != null) {
                    valueFloat = topLeft.getValueFloat();
                } else {
                    valueFloat = 0.0f;
                }
                GXSize topRight = borderRadius.getTopRight();
                if (topRight != null) {
                    valueFloat2 = topRight.getValueFloat();
                } else {
                    valueFloat2 = 0.0f;
                }
                GXSize bottomLeft = borderRadius.getBottomLeft();
                if (bottomLeft != null) {
                    valueFloat3 = bottomLeft.getValueFloat();
                } else {
                    valueFloat3 = 0.0f;
                }
                GXSize bottomRight = borderRadius.getBottomRight();
                if (bottomRight != null) {
                    valueFloat4 = bottomRight.getValueFloat();
                }
                setBoxRadius(valueFloat, valueFloat2, valueFloat3, valueFloat4);
            }
        }
    }

    public GXShadowLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static boolean com_alibaba_gaiax_render_view_basic_GXShadowLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(GXShadowLayout gXShadowLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(gXShadowLayout.com_alibaba_gaiax_render_view_basic_GXShadowLayout__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, gXShadowLayout);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void init(AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0402c5, R.attr.__res_0x7f0402c6, R.attr.__res_0x7f0402c7, R.attr.__res_0x7f0402c8, R.attr.__res_0x7f0402c9, R.attr.__res_0x7f0402ca, R.attr.__res_0x7f0402cb, R.attr.__res_0x7f0402cc, R.attr.__res_0x7f0402cd, R.attr.__res_0x7f0402ce, R.attr.__res_0x7f0402cf}, i, 0);
        setShadowYOffset(typedArrayObtainStyledAttributes.getDimension(9, 0.0f));
        setShadowXOffset(typedArrayObtainStyledAttributes.getDimension(8, 0.0f));
        setShadowColor(typedArrayObtainStyledAttributes.getColor(6, -7829368));
        setShadowBlur(typedArrayObtainStyledAttributes.getDimension(5, 0.0f));
        setShadowInset(typedArrayObtainStyledAttributes.getBoolean(7, false));
        setShadowSpread(typedArrayObtainStyledAttributes.getDimension(10, 0.0f));
        this.boxRadius = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        if (!typedArrayObtainStyledAttributes.hasValue(3) && !typedArrayObtainStyledAttributes.hasValue(4) && !typedArrayObtainStyledAttributes.hasValue(1) && !typedArrayObtainStyledAttributes.hasValue(2)) {
            setBoxRadius(this.boxRadius);
        } else {
            setBoxRadius(typedArrayObtainStyledAttributes.getDimension(3, this.boxRadius), typedArrayObtainStyledAttributes.getDimension(4, this.boxRadius), typedArrayObtainStyledAttributes.getDimension(1, this.boxRadius), typedArrayObtainStyledAttributes.getDimension(2, this.boxRadius));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GXShadowLayout(Context context, AttributeSet attributeSet, int i) {
        GXShadowDrawable gXBlurMaskBitmapShadowDrawable;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.shadowColor = -7829368;
        this.clipPath = new Path();
        Paint paint = new Paint();
        paint.setDither(true);
        paint.setAntiAlias(true);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.clipPaint = paint;
        Path path = new Path();
        this.shadowPath = path;
        if (Build.VERSION.SDK_INT >= 28) {
            gXBlurMaskBitmapShadowDrawable = new GXBlurMaskShadowDrawable(path);
        } else {
            gXBlurMaskBitmapShadowDrawable = new GXBlurMaskBitmapShadowDrawable(path);
        }
        this.shadowDrawable = gXBlurMaskBitmapShadowDrawable;
        setWillNotDraw(false);
        init(attributeSet, i);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.shadowDrawable.setBounds(0, 0, i, i2);
        setBoxRadius(this.topLeftBoxRadius, this.topRightBoxRadius, this.bottomLeftBoxRadius, this.bottomRightBoxRadius);
    }

    public final void setBoxRadius(float f, float f2, float f3, float f4) {
        this.topLeftBoxRadius = Math.abs(f);
        this.topRightBoxRadius = Math.abs(f2);
        this.bottomLeftBoxRadius = Math.abs(f3);
        this.bottomRightBoxRadius = Math.abs(f4);
        this.clipPath.reset();
        this.clipPath.setFillType(Path.FillType.INVERSE_WINDING);
        addRoundRect2(this.clipPath, this.topLeftBoxRadius, this.topRightBoxRadius, this.bottomLeftBoxRadius, this.bottomRightBoxRadius, getWidth(), getHeight());
        this.shadowPath.reset();
        this.shadowPathOffsetX = 0.0f;
        this.shadowPathOffsetY = 0.0f;
        this.shadowPath.setFillType(Path.FillType.WINDING);
        float f5 = 2;
        addRoundRect2(this.shadowPath, this.topLeftBoxRadius, this.topRightBoxRadius, this.bottomLeftBoxRadius, this.bottomRightBoxRadius, getWidth() + (this.shadowSpread * f5), getHeight() + (this.shadowSpread * f5));
        resetShadowOffset();
        invalidate();
    }

    private final void addRoundRect2(Path path, float f, float f2, float f3, float f4, float f5, float f6) {
        path.addRoundRect(0.0f, 0.0f, f5, f6, new float[]{f, f, f2, f2, f4, f4, f3, f3}, Path.Direction.CW);
    }
}
