package com.bytedance.android.live.uikit.textview;

import android.R;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;

/* loaded from: classes14.dex */
public class TextDrawable extends Drawable {
    public static final int[] LJII = {R.attr.textAppearance};
    public static final int[] LJIIIIZZ = {R.attr.textSize, R.attr.typeface, R.attr.textStyle, R.attr.textColor};
    public final Resources LIZ;
    public final TextPaint LIZIZ;
    public StaticLayout LIZJ;
    public ColorStateList LJ;
    public final Rect LJFF;
    public final Layout.Alignment LIZLLL = Layout.Alignment.ALIGN_NORMAL;
    public CharSequence LJI = "";

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return this.LIZIZ.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return this.LJ.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        if (this.LJFF.isEmpty()) {
            return -1;
        }
        Rect rect = this.LJFF;
        return rect.bottom - rect.top;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        if (this.LJFF.isEmpty()) {
            return -1;
        }
        Rect rect = this.LJFF;
        return rect.right - rect.left;
    }

    public final void LIZ() {
        StaticLayout staticLayout = new StaticLayout(this.LJI, this.LIZIZ, (int) Math.ceil(Layout.getDesiredWidth(this.LJI, this.LIZIZ)), this.LIZLLL, 1.0f, 0.0f, true);
        this.LIZJ = staticLayout;
        this.LJFF.set(0, 0, staticLayout.getWidth(), this.LIZJ.getHeight());
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.LJFF.set(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        if (this.LIZIZ.getAlpha() != i) {
            this.LIZIZ.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.LIZIZ.getColorFilter() != colorFilter) {
            this.LIZIZ.setColorFilter(colorFilter);
        }
    }

    public final void LIZIZ(Typeface typeface) {
        if (this.LIZIZ.getTypeface() != typeface) {
            this.LIZIZ.setTypeface(typeface);
            LIZ();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int iSave = canvas.save();
        canvas.translate(bounds.left, bounds.top);
        this.LIZJ.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        int colorForState = this.LJ.getColorForState(iArr, -1);
        if (this.LIZIZ.getColor() != colorForState) {
            this.LIZIZ.setColor(colorForState);
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public TextDrawable(android.content.Context r15) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.uikit.textview.TextDrawable.<init>(android.content.Context):void");
    }
}
