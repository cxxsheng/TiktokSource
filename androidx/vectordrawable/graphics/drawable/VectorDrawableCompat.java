package androidx.vectordrawable.graphics.drawable;

import X.C1CI3;
import X.C1CI5;
import X.C1CI7;
import X.C1CI8;
import X.C1CIA;
import X.C1CID;
import X.C1CIP;
import X.C2232091CHs;
import X.C2232141CHx;
import X.C2232161CHz;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Xml;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.IOException;
import java.util.ArrayDeque;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes43.dex */
public class VectorDrawableCompat extends C1CIP {
    public static final PorterDuff.Mode j = PorterDuff.Mode.SRC_IN;
    public C1CIA b;
    public PorterDuffColorFilter c;
    public ColorFilter d;
    public boolean e;
    public boolean f;
    public final float[] g;
    public final Matrix h;
    public final Rect i;

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.a;
        if (drawable != null) {
            DrawableCompat.canApplyTheme(drawable);
            return false;
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.a;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.a;
        if (drawable != null) {
            return DrawableCompat.isAutoMirrored(drawable);
        }
        return this.b.LJ;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.a;
        if (drawable != null) {
            return DrawableCompat.getAlpha(drawable);
        }
        return this.b.LIZIZ.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.a;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        return super.getChangingConfigurations() | this.b.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.a;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return (int) this.b.LIZIZ.LJIIIIZZ;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.a;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return (int) this.b.LIZIZ.LJII;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.e && super.mutate() == this) {
            this.b = new C1CIA(this.b);
            this.e = true;
        }
        return this;
    }

    public VectorDrawableCompat() {
        this.f = true;
        this.g = new float[9];
        this.h = new Matrix();
        this.i = new Rect();
        this.b = new C1CIA();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.a != null && Build.VERSION.SDK_INT >= 24) {
            return new C1CID(this.a.getConstantState());
        }
        this.b.LIZ = getChangingConfigurations();
        return this.b;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.a;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (!super.isStateful()) {
            C1CIA c1cia = this.b;
            if (c1cia != null) {
                C1CI8 c1ci8 = c1cia.LIZIZ;
                if (c1ci8.LJIILIIL == null) {
                    c1ci8.LJIILIIL = Boolean.valueOf(c1ci8.LJI.LIZ());
                }
                if (!c1ci8.LJIILIIL.booleanValue()) {
                    ColorStateList colorStateList = this.b.LIZJ;
                    if (colorStateList != null && colorStateList.isStateful()) {
                        return true;
                    }
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z) {
        Drawable drawable = this.a;
        if (drawable != null) {
            DrawableCompat.setAutoMirrored(drawable, z);
        } else {
            this.b.LJ = z;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.d = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i) {
        Drawable drawable = this.a;
        if (drawable != null) {
            DrawableCompat.setTint(drawable, i);
        } else {
            setTintList(ColorStateList.valueOf(i));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else if (this.b.LIZIZ.getRootAlpha() != i) {
            this.b.LIZIZ.setRootAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.a;
        if (drawable != null) {
            DrawableCompat.setTintList(drawable, colorStateList);
            return;
        }
        C1CIA c1cia = this.b;
        if (c1cia.LIZJ != colorStateList) {
            c1cia.LIZJ = colorStateList;
            this.c = LIZ(colorStateList, c1cia.LIZLLL);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.a;
        if (drawable != null) {
            DrawableCompat.setTintMode(drawable, mode);
            return;
        }
        C1CIA c1cia = this.b;
        if (c1cia.LIZLLL != mode) {
            c1cia.LIZLLL = mode;
            this.c = LIZ(c1cia.LIZJ, mode);
            invalidateSelf();
        }
    }

    public VectorDrawableCompat(C1CIA c1cia) {
        this.f = true;
        this.g = new float[9];
        this.h = new Matrix();
        this.i = new Rect();
        this.b = c1cia;
        this.c = LIZ(c1cia.LIZJ, c1cia.LIZLLL);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z;
        PorterDuff.Mode mode;
        Drawable drawable = this.a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        C1CIA c1cia = this.b;
        ColorStateList colorStateList = c1cia.LIZJ;
        if (colorStateList != null && (mode = c1cia.LIZLLL) != null) {
            this.c = LIZ(colorStateList, mode);
            invalidateSelf();
            z = true;
        } else {
            z = false;
        }
        C1CI8 c1ci8 = c1cia.LIZIZ;
        if (c1ci8.LJIILIIL == null) {
            c1ci8.LJIILIIL = Boolean.valueOf(c1ci8.LJI.LIZ());
        }
        if (c1ci8.LJIILIIL.booleanValue()) {
            boolean zLIZIZ = c1cia.LIZIZ.LJI.LIZIZ(iArr);
            c1cia.LJIIJ |= zLIZIZ;
            if (zLIZIZ) {
                invalidateSelf();
                return true;
            }
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        copyBounds(this.i);
        if (this.i.width() > 0 && this.i.height() > 0) {
            ColorFilter colorFilter = this.d;
            if (colorFilter == null) {
                colorFilter = this.c;
            }
            canvas.getMatrix(this.h);
            this.h.getValues(this.g);
            boolean z = false;
            float fAbs = Math.abs(this.g[0]);
            float fAbs2 = Math.abs(this.g[4]);
            float fAbs3 = Math.abs(this.g[1]);
            float fAbs4 = Math.abs(this.g[3]);
            if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
                fAbs = 1.0f;
                fAbs2 = 1.0f;
            }
            int iMin = Math.min(2048, (int) (this.i.width() * fAbs));
            int iMin2 = Math.min(2048, (int) (this.i.height() * fAbs2));
            if (iMin > 0 && iMin2 > 0) {
                int iSave = canvas.save();
                Rect rect = this.i;
                canvas.translate(rect.left, rect.top);
                if (isAutoMirrored() && DrawableCompat.getLayoutDirection(this) == 1) {
                    canvas.translate(this.i.width(), 0.0f);
                    canvas.scale(-1.0f, 1.0f);
                }
                this.i.offsetTo(0, 0);
                C1CIA c1cia = this.b;
                Bitmap bitmap = c1cia.LJFF;
                if (bitmap == null || iMin != bitmap.getWidth() || iMin2 != c1cia.LJFF.getHeight()) {
                    c1cia.LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iMin, iMin2, Bitmap.Config.ARGB_8888);
                    c1cia.LJIIJ = true;
                }
                if (!this.f) {
                    C1CIA c1cia2 = this.b;
                    c1cia2.LJFF.eraseColor(0);
                    Canvas canvas2 = new Canvas(c1cia2.LJFF);
                    C1CI8 c1ci8 = c1cia2.LIZIZ;
                    c1ci8.LIZ(c1ci8.LJI, C1CI8.LJIILL, canvas2, iMin, iMin2);
                } else {
                    C1CIA c1cia3 = this.b;
                    if (c1cia3.LJIIJ || c1cia3.LJI != c1cia3.LIZJ || c1cia3.LJII != c1cia3.LIZLLL || c1cia3.LJIIIZ != c1cia3.LJ || c1cia3.LJIIIIZZ != c1cia3.LIZIZ.getRootAlpha()) {
                        C1CIA c1cia4 = this.b;
                        c1cia4.LJFF.eraseColor(0);
                        Canvas canvas3 = new Canvas(c1cia4.LJFF);
                        C1CI8 c1ci82 = c1cia4.LIZIZ;
                        c1ci82.LIZ(c1ci82.LJI, C1CI8.LJIILL, canvas3, iMin, iMin2);
                        C1CIA c1cia5 = this.b;
                        c1cia5.LJI = c1cia5.LIZJ;
                        c1cia5.LJII = c1cia5.LIZLLL;
                        c1cia5.LJIIIIZZ = c1cia5.LIZIZ.getRootAlpha();
                        c1cia5.LJIIIZ = c1cia5.LJ;
                        c1cia5.LJIIJ = false;
                    }
                }
                C1CIA c1cia6 = this.b;
                Rect rect2 = this.i;
                if (c1cia6.LIZIZ.getRootAlpha() < 255) {
                    z = true;
                }
                if (!z && colorFilter == null) {
                    paint = null;
                } else {
                    if (c1cia6.LJIIJJI == null) {
                        Paint paint2 = new Paint();
                        c1cia6.LJIIJJI = paint2;
                        paint2.setFilterBitmap(true);
                    }
                    c1cia6.LJIIJJI.setAlpha(c1cia6.LIZIZ.getRootAlpha());
                    c1cia6.LJIIJJI.setColorFilter(colorFilter);
                    paint = c1cia6.LJIIJJI;
                }
                canvas.drawBitmap(c1cia6.LJFF, (Rect) null, rect2, paint);
                canvas.restoreToCount(iSave);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void scheduleSelf(Runnable runnable, long j2) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j2);
        } else {
            super.scheduleSelf(runnable, j2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.a;
        if (drawable != null) {
            return drawable.setVisible(z, z2);
        }
        return super.setVisible(z, z2);
    }

    public final PorterDuffColorFilter LIZ(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList != null && mode != null) {
            return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    public static VectorDrawableCompat create(Resources resources, int i, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            VectorDrawableCompat vectorDrawableCompat = new VectorDrawableCompat();
            vectorDrawableCompat.a = ResourcesCompat.getDrawable(resources, i, theme);
            new C1CID(vectorDrawableCompat.a.getConstantState());
            return vectorDrawableCompat;
        }
        try {
            XmlResourceParser xml = resources.getXml(i);
            AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    VectorDrawableCompat vectorDrawableCompat2 = new VectorDrawableCompat();
                    vectorDrawableCompat2.inflate(resources, xml, attributeSetAsAttributeSet, theme);
                    return vectorDrawableCompat2;
                }
            } while (next != 1);
            throw new XmlPullParserException("No start tag found");
        } catch (IOException | XmlPullParserException unused) {
            return null;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        Drawable drawable = this.a;
        if (drawable != null) {
            DrawableCompat.inflate(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        C1CIA c1cia = this.b;
        c1cia.LIZIZ = new C1CI8();
        TypedArray typedArrayLJII = C2232091CHs.LJII(resources, theme, attributeSet, C2232141CHx.LIZ);
        C1CIA c1cia2 = this.b;
        C1CI8 c1ci8 = c1cia2.LIZIZ;
        int iLIZLLL = C2232091CHs.LIZLLL(typedArrayLJII, xmlPullParser, "tintMode", 6, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        int i = 3;
        if (iLIZLLL != 3) {
            if (iLIZLLL != 5) {
                if (iLIZLLL != 9) {
                    switch (iLIZLLL) {
                        case 14:
                            mode = PorterDuff.Mode.MULTIPLY;
                            break;
                        case 15:
                            mode = PorterDuff.Mode.SCREEN;
                            break;
                        case 16:
                            mode = PorterDuff.Mode.ADD;
                            break;
                    }
                } else {
                    mode = PorterDuff.Mode.SRC_ATOP;
                }
            }
        } else {
            mode = PorterDuff.Mode.SRC_OVER;
        }
        c1cia2.LIZLLL = mode;
        int i2 = 1;
        ColorStateList colorStateList = typedArrayLJII.getColorStateList(1);
        if (colorStateList != null) {
            c1cia2.LIZJ = colorStateList;
        }
        c1cia2.LJ = C2232091CHs.LIZ(typedArrayLJII, xmlPullParser, "autoMirrored", 5, c1cia2.LJ);
        c1ci8.LJIIIZ = C2232091CHs.LIZJ(typedArrayLJII, xmlPullParser, "viewportWidth", 7, c1ci8.LJIIIZ);
        float fLIZJ = C2232091CHs.LIZJ(typedArrayLJII, xmlPullParser, "viewportHeight", 8, c1ci8.LJIIJ);
        c1ci8.LJIIJ = fLIZJ;
        if (c1ci8.LJIIIZ > 0.0f) {
            if (fLIZJ > 0.0f) {
                c1ci8.LJII = typedArrayLJII.getDimension(3, c1ci8.LJII);
                int i3 = 2;
                float dimension = typedArrayLJII.getDimension(2, c1ci8.LJIIIIZZ);
                c1ci8.LJIIIIZZ = dimension;
                if (c1ci8.LJII > 0.0f) {
                    if (dimension > 0.0f) {
                        c1ci8.setAlpha(C2232091CHs.LIZJ(typedArrayLJII, xmlPullParser, "alpha", 4, c1ci8.getAlpha()));
                        int i4 = 0;
                        String string = typedArrayLJII.getString(0);
                        if (string != null) {
                            c1ci8.LJIIL = string;
                            c1ci8.LJIILJJIL.put(string, c1ci8);
                        }
                        typedArrayLJII.recycle();
                        c1cia.LIZ = getChangingConfigurations();
                        c1cia.LJIIJ = true;
                        C1CIA c1cia3 = this.b;
                        C1CI8 c1ci82 = c1cia3.LIZIZ;
                        ArrayDeque arrayDeque = new ArrayDeque();
                        arrayDeque.push(c1ci82.LJI);
                        int eventType = xmlPullParser.getEventType();
                        int depth = xmlPullParser.getDepth() + 1;
                        boolean z = true;
                        while (eventType != i2 && (xmlPullParser.getDepth() >= depth || eventType != i)) {
                            if (eventType == i3) {
                                String name = xmlPullParser.getName();
                                C1CI5 c1ci5 = (C1CI5) arrayDeque.peek();
                                if (AppbrandHostConstants.Schema_RESERVED_FIELD.PATH.equals(name)) {
                                    C1CI7 c1ci7 = new C1CI7();
                                    TypedArray typedArrayLJII2 = C2232091CHs.LJII(resources, theme, attributeSet, C2232141CHx.LIZJ);
                                    if (C2232091CHs.LJI(xmlPullParser, "pathData")) {
                                        String string2 = typedArrayLJII2.getString(i4);
                                        if (string2 != null) {
                                            c1ci7.LIZIZ = string2;
                                        }
                                        String string3 = typedArrayLJII2.getString(2);
                                        if (string3 != null) {
                                            c1ci7.LIZ = C2232161CHz.LIZJ(string3);
                                        }
                                        c1ci7.LJFF = C2232091CHs.LIZIZ(typedArrayLJII2, xmlPullParser, theme, "fillColor", 1);
                                        c1ci7.LJIIIIZZ = C2232091CHs.LIZJ(typedArrayLJII2, xmlPullParser, "fillAlpha", 12, c1ci7.LJIIIIZZ);
                                        int iLIZLLL2 = C2232091CHs.LIZLLL(typedArrayLJII2, xmlPullParser, "strokeLineCap", 8, -1);
                                        Paint.Cap cap = c1ci7.LJIIL;
                                        if (iLIZLLL2 != 0) {
                                            if (iLIZLLL2 != 1) {
                                                if (iLIZLLL2 == 2) {
                                                    cap = Paint.Cap.SQUARE;
                                                }
                                            } else {
                                                cap = Paint.Cap.ROUND;
                                            }
                                        } else {
                                            cap = Paint.Cap.BUTT;
                                        }
                                        c1ci7.LJIIL = cap;
                                        int iLIZLLL3 = C2232091CHs.LIZLLL(typedArrayLJII2, xmlPullParser, "strokeLineJoin", 9, -1);
                                        Paint.Join join = c1ci7.LJIILIIL;
                                        if (iLIZLLL3 != 0) {
                                            if (iLIZLLL3 != 1) {
                                                if (iLIZLLL3 == 2) {
                                                    join = Paint.Join.BEVEL;
                                                }
                                            } else {
                                                join = Paint.Join.ROUND;
                                            }
                                        } else {
                                            join = Paint.Join.MITER;
                                        }
                                        c1ci7.LJIILIIL = join;
                                        c1ci7.LJIILJJIL = C2232091CHs.LIZJ(typedArrayLJII2, xmlPullParser, "strokeMiterLimit", 10, c1ci7.LJIILJJIL);
                                        c1ci7.LIZLLL = C2232091CHs.LIZIZ(typedArrayLJII2, xmlPullParser, theme, "strokeColor", 3);
                                        c1ci7.LJI = C2232091CHs.LIZJ(typedArrayLJII2, xmlPullParser, "strokeAlpha", 11, c1ci7.LJI);
                                        c1ci7.LJ = C2232091CHs.LIZJ(typedArrayLJII2, xmlPullParser, "strokeWidth", 4, c1ci7.LJ);
                                        c1ci7.LJIIJ = C2232091CHs.LIZJ(typedArrayLJII2, xmlPullParser, "trimPathEnd", 6, c1ci7.LJIIJ);
                                        c1ci7.LJIIJJI = C2232091CHs.LIZJ(typedArrayLJII2, xmlPullParser, "trimPathOffset", 7, c1ci7.LJIIJJI);
                                        c1ci7.LJIIIZ = C2232091CHs.LIZJ(typedArrayLJII2, xmlPullParser, "trimPathStart", 5, c1ci7.LJIIIZ);
                                        c1ci7.LJII = C2232091CHs.LIZLLL(typedArrayLJII2, xmlPullParser, "fillType", 13, c1ci7.LJII);
                                    }
                                    typedArrayLJII2.recycle();
                                    c1ci5.LIZIZ.add(c1ci7);
                                    if (c1ci7.getPathName() != null) {
                                        c1ci82.LJIILJJIL.put(c1ci7.getPathName(), c1ci7);
                                    }
                                    c1cia3.LIZ |= c1ci7.LIZJ;
                                    z = false;
                                } else if ("clip-path".equals(name)) {
                                    C1CI3 c1ci3 = new C1CI3();
                                    if (C2232091CHs.LJI(xmlPullParser, "pathData")) {
                                        TypedArray typedArrayLJII3 = C2232091CHs.LJII(resources, theme, attributeSet, C2232141CHx.LIZLLL);
                                        String string4 = typedArrayLJII3.getString(0);
                                        if (string4 != null) {
                                            c1ci3.LIZIZ = string4;
                                        }
                                        String string5 = typedArrayLJII3.getString(1);
                                        if (string5 != null) {
                                            c1ci3.LIZ = C2232161CHz.LIZJ(string5);
                                        }
                                        typedArrayLJII3.recycle();
                                    }
                                    c1ci5.LIZIZ.add(c1ci3);
                                    if (c1ci3.getPathName() != null) {
                                        c1ci82.LJIILJJIL.put(c1ci3.getPathName(), c1ci3);
                                    }
                                    c1cia3.LIZ = c1ci3.LIZJ | c1cia3.LIZ;
                                } else if ("group".equals(name)) {
                                    C1CI5 c1ci52 = new C1CI5();
                                    TypedArray typedArrayLJII4 = C2232091CHs.LJII(resources, theme, attributeSet, C2232141CHx.LIZIZ);
                                    c1ci52.LIZJ = C2232091CHs.LIZJ(typedArrayLJII4, xmlPullParser, "rotation", 5, c1ci52.LIZJ);
                                    c1ci52.LIZLLL = typedArrayLJII4.getFloat(1, c1ci52.LIZLLL);
                                    c1ci52.LJ = typedArrayLJII4.getFloat(2, c1ci52.LJ);
                                    c1ci52.LJFF = C2232091CHs.LIZJ(typedArrayLJII4, xmlPullParser, "scaleX", 3, c1ci52.LJFF);
                                    c1ci52.LJI = C2232091CHs.LIZJ(typedArrayLJII4, xmlPullParser, "scaleY", 4, c1ci52.LJI);
                                    c1ci52.LJII = C2232091CHs.LIZJ(typedArrayLJII4, xmlPullParser, "translateX", 6, c1ci52.LJII);
                                    c1ci52.LJIIIIZZ = C2232091CHs.LIZJ(typedArrayLJII4, xmlPullParser, "translateY", 7, c1ci52.LJIIIIZZ);
                                    String string6 = typedArrayLJII4.getString(0);
                                    if (string6 != null) {
                                        c1ci52.LJIIJJI = string6;
                                    }
                                    c1ci52.LIZJ();
                                    typedArrayLJII4.recycle();
                                    c1ci5.LIZIZ.add(c1ci52);
                                    arrayDeque.push(c1ci52);
                                    if (c1ci52.getGroupName() != null) {
                                        c1ci82.LJIILJJIL.put(c1ci52.getGroupName(), c1ci52);
                                    }
                                    c1cia3.LIZ = c1ci52.LJIIJ | c1cia3.LIZ;
                                }
                            } else if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                                arrayDeque.pop();
                            }
                            eventType = xmlPullParser.next();
                            i4 = 0;
                            i2 = 1;
                            i = 3;
                            i3 = 2;
                        }
                        if (!z) {
                            this.c = LIZ(c1cia.LIZJ, c1cia.LIZLLL);
                            return;
                        }
                        throw new XmlPullParserException("no path defined");
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(typedArrayLJII.getPositionDescription());
                    sb.append("<vector> tag requires height > 0");
                    throw new XmlPullParserException(StringBuilderCache.release(sb));
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(typedArrayLJII.getPositionDescription());
                sb2.append("<vector> tag requires width > 0");
                throw new XmlPullParserException(StringBuilderCache.release(sb2));
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(typedArrayLJII.getPositionDescription());
            sb3.append("<vector> tag requires viewportHeight > 0");
            throw new XmlPullParserException(StringBuilderCache.release(sb3));
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(typedArrayLJII.getPositionDescription());
        sb4.append("<vector> tag requires viewportWidth > 0");
        throw new XmlPullParserException(StringBuilderCache.release(sb4));
    }
}
