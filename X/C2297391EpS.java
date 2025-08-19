package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.noties.markwon.image.AsyncDrawable;
import io.noties.markwon.image.AsyncDrawableSpan;
import io.noties.markwon.utils.ColorUtils;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1EpS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2297391EpS extends AbstractC2297431EpW {
    public final C2297461EpZ b;
    public final List<C2297501Epd> c;
    public final List<Layout> d;
    public final boolean f;
    public final boolean g;
    public final InterfaceC2297551Epi h;
    public int k;
    public int l;
    public final Rect i = new Rect();
    public final Paint j = new Paint(1);
    public final TextPaint e = new TextPaint();

    public final void LIZLLL() {
        this.e.setFakeBoldText(this.f);
        int size = this.c.size();
        int iLIZIZ = LIZIZ(size) - (this.b.LIZ * 2);
        ((ArrayList) this.d).clear();
        int size2 = this.c.size();
        for (int i = 0; i < size2; i++) {
            LIZJ(i, iLIZIZ, this.c.get(i));
        }
    }

    public final int LIZIZ(int i) {
        return (int) (((this.k * 1.0f) / i) + 0.5f);
    }

    @Override // X.AbstractC2297431EpW
    public final <Span> Span[] LIZ(int i, int i2, Class<Span> cls) {
        int size = ((ArrayList) this.d).size();
        int iLIZIZ = i / LIZIZ(size);
        if (iLIZIZ >= size) {
            return null;
        }
        Layout layout = (Layout) ((ArrayList) this.d).get(iLIZIZ);
        int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(i2), i % LIZIZ(((ArrayList) this.d).size()));
        return (Span[]) ((Spanned) layout.getText()).getSpans(offsetForHorizontal, offsetForHorizontal, cls);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.1EpV] */
    public final void LIZJ(final int i, final int i2, final C2297501Epd c2297501Epd) {
        Spannable spannableString;
        Layout.Alignment alignment;
        final ?? r2 = new Runnable() { // from class: X.1EpV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C2297391EpS c2297391EpS = this.d;
                if (c2297391EpS.a != null) {
                    ((ArrayList) c2297391EpS.d).remove(i);
                    this.d.LIZJ(i, i2, c2297501Epd);
                    InterfaceC2297541Eph interfaceC2297541Eph = this.d.a;
                    if (interfaceC2297541Eph != null) {
                        interfaceC2297541Eph.invalidate();
                    }
                }
            }
        };
        CharSequence charSequence = c2297501Epd.LIZIZ;
        if (charSequence instanceof Spannable) {
            spannableString = (Spannable) charSequence;
        } else {
            spannableString = new SpannableString(charSequence);
        }
        TextPaint textPaint = this.e;
        int i3 = c2297501Epd.LIZ;
        if (i3 != 1) {
            if (i3 != 2) {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else {
                alignment = Layout.Alignment.ALIGN_OPPOSITE;
            }
        } else {
            alignment = Layout.Alignment.ALIGN_CENTER;
        }
        StaticLayout staticLayout = new StaticLayout(spannableString, textPaint, i2, alignment, 1.0f, 0.0f, false);
        C2294741ElB.LIZ(spannableString, staticLayout);
        AsyncDrawableSpan[] asyncDrawableSpanArr = (AsyncDrawableSpan[]) spannableString.getSpans(0, spannableString.length(), AsyncDrawableSpan.class);
        if (asyncDrawableSpanArr != null && asyncDrawableSpanArr.length > 0) {
            for (AsyncDrawableSpan asyncDrawableSpan : asyncDrawableSpanArr) {
                AsyncDrawable drawable = asyncDrawableSpan.getDrawable();
                if (!drawable.isAttached()) {
                    drawable.LIZLLL(new AbstractC2297491Epc() { // from class: X.1Epb
                        @Override // android.graphics.drawable.Drawable.Callback
                        public final void invalidateDrawable(Drawable drawable2) {
                            r2.run();
                        }
                    });
                }
            }
        }
        ((ArrayList) this.d).add(i, staticLayout);
    }

    public C2297391EpS(C2297461EpZ c2297461EpZ, List<C2297501Epd> list, boolean z, boolean z2, InterfaceC2297551Epi interfaceC2297551Epi) {
        this.b = c2297461EpZ;
        this.c = list;
        this.d = new ArrayList(list.size());
        this.f = z;
        this.g = z2;
        this.h = interfaceC2297551Epi;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0015  */
    @Override // android.text.style.ReplacementSpan
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int getSize(android.graphics.Paint r5, java.lang.CharSequence r6, int r7, int r8, android.graphics.Paint.FontMetricsInt r9) {
        /*
            r4 = this;
            X.1Epi r1 = r4.h
            boolean r0 = r6 instanceof android.text.Spanned
            r3 = 0
            if (r0 == 0) goto L69
            android.text.Spanned r6 = (android.text.Spanned) r6
            android.text.Layout r0 = X.C2294741ElB.LIZIZ(r6)
            if (r0 == 0) goto L54
            int r1 = r0.getWidth()
        L13:
            if (r1 <= 0) goto L25
            r4.k = r1
            boolean r0 = r5 instanceof android.text.TextPaint
            if (r0 == 0) goto L4e
            android.text.TextPaint r0 = r4.e
            android.text.TextPaint r5 = (android.text.TextPaint) r5
            r0.set(r5)
        L22:
            r4.LIZLLL()
        L25:
            java.util.List<android.text.Layout> r0 = r4.d
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r0 = r0.size()
            if (r0 <= 0) goto L82
            if (r9 == 0) goto L82
            java.util.List<android.text.Layout> r0 = r4.d
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r2 = r0.iterator()
            r1 = 0
        L3a:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L70
            java.lang.Object r0 = r2.next()
            android.text.Layout r0 = (android.text.Layout) r0
            int r0 = r0.getHeight()
            if (r0 <= r1) goto L3a
            r1 = r0
            goto L3a
        L4e:
            android.text.TextPaint r0 = r4.e
            r0.set(r5)
            goto L22
        L54:
            android.widget.TextView r2 = X.C2295871En0.LIZ(r6)
            if (r2 == 0) goto L69
            int r1 = r2.getWidth()
            int r0 = r2.getPaddingLeft()
            int r1 = r1 - r0
            int r0 = r2.getPaddingRight()
            int r1 = r1 - r0
            goto L13
        L69:
            if (r1 == 0) goto L25
            int r1 = r1.LIZ()
            goto L13
        L70:
            r4.l = r1
            X.1EpZ r0 = r4.b
            int r0 = r0.LIZ
            int r0 = r0 * 2
            int r1 = r1 + r0
            int r0 = -r1
            r9.ascent = r0
            r9.descent = r3
            r9.top = r0
            r9.bottom = r3
        L82:
            int r0 = r4.k
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2297391EpS.getSize(android.graphics.Paint, java.lang.CharSequence, int, int, android.graphics.Paint$FontMetricsInt):int");
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        boolean z;
        boolean z2;
        int i6;
        InterfaceC2297541Eph interfaceC2297541Eph;
        int iSave;
        int i7;
        int lineBottom;
        int iLIZ = AbstractC2295861Emz.LIZ(canvas, charSequence);
        if (this.k != iLIZ) {
            this.k = iLIZ;
            if (paint instanceof TextPaint) {
                this.e.set((TextPaint) paint);
            } else {
                this.e.set(paint);
            }
            LIZLLL();
        }
        this.b.getClass();
        int size = ((ArrayList) this.d).size();
        int iLIZIZ = LIZIZ(size);
        int i8 = iLIZIZ - (this.k / size);
        if (this.f) {
            C2297461EpZ c2297461EpZ = this.b;
            Paint paint2 = this.j;
            paint2.setColor(c2297461EpZ.LJFF);
            paint2.setStyle(Paint.Style.FILL);
        } else if (this.g) {
            C2297461EpZ c2297461EpZ2 = this.b;
            Paint paint3 = this.j;
            int iApplyAlpha = c2297461EpZ2.LIZLLL;
            if (iApplyAlpha == 0) {
                iApplyAlpha = ColorUtils.applyAlpha(paint3.getColor(), 22);
            }
            paint3.setColor(iApplyAlpha);
            paint3.setStyle(Paint.Style.FILL);
        } else {
            C2297461EpZ c2297461EpZ3 = this.b;
            Paint paint4 = this.j;
            paint4.setColor(c2297461EpZ3.LJ);
            paint4.setStyle(Paint.Style.FILL);
        }
        if (this.j.getColor() != 0) {
            iSave = canvas.save();
            try {
                this.i.set(0, 0, this.k, i5 - i3);
                canvas.translate(f, i3);
                canvas.drawRect(this.i, this.j);
            } finally {
            }
        }
        this.j.set(paint);
        C2297461EpZ c2297461EpZ4 = this.b;
        Paint paint5 = this.j;
        int iApplyAlpha2 = c2297461EpZ4.LIZIZ;
        if (iApplyAlpha2 == 0) {
            iApplyAlpha2 = ColorUtils.applyAlpha(paint5.getColor(), 75);
        }
        paint5.setColor(iApplyAlpha2);
        paint5.setStyle(Paint.Style.FILL);
        C2297461EpZ c2297461EpZ5 = this.b;
        Paint paint6 = this.j;
        int strokeWidth = c2297461EpZ5.LIZJ;
        if (strokeWidth == -1) {
            strokeWidth = (int) (paint6.getStrokeWidth() + 0.5f);
        }
        if (strokeWidth > 0) {
            z = true;
        } else {
            z = false;
        }
        int i9 = i5 - i3;
        if (z) {
            C2299011Es4[] c2299011Es4Arr = (C2299011Es4[]) ((Spanned) charSequence).getSpans(i, i2, C2299011Es4.class);
            if (c2299011Es4Arr != null && c2299011Es4Arr.length > 0 && AbstractC2297511Epe.LIZ(charSequence, c2299011Es4Arr[0], i)) {
                this.i.set((int) f, i3, this.k, i3 + strokeWidth);
                canvas.drawRect(this.i, this.j);
                z2 = true;
            } else {
                z2 = false;
            }
            this.i.set((int) f, i5 - strokeWidth, this.k, i5);
            canvas.drawRect(this.i, this.j);
        } else {
            z2 = false;
        }
        int i10 = strokeWidth / 2;
        if (z2) {
            i6 = strokeWidth;
        } else {
            i6 = 0;
        }
        int i11 = i9 - strokeWidth;
        int i12 = 0;
        for (int i13 = 0; i13 < ((ArrayList) this.d).size(); i13++) {
            int height = ((Layout) ((ArrayList) this.d).get(i13)).getHeight();
            if (height > i12) {
                i12 = height;
            }
        }
        int height2 = 0;
        for (int i14 = 0; i14 < size; i14++) {
            Layout layout = (Layout) ((ArrayList) this.d).get(i14);
            iSave = canvas.save();
            try {
                canvas.translate((i14 * iLIZIZ) + f, i3);
                if (z) {
                    if (i14 != 0) {
                        this.i.set(-i10, i6, i10, i11);
                    } else {
                        this.i.set(0, i6, strokeWidth, i11);
                    }
                    canvas.drawRect(this.i, this.j);
                    if (i14 == size - 1) {
                        this.i.set((iLIZIZ - strokeWidth) - i8, i6, iLIZIZ - i8, i11);
                        canvas.drawRect(this.i, this.j);
                    }
                }
                if (!z2) {
                    i7 = ((i9 - i12) - strokeWidth) / 2;
                } else {
                    i7 = (i9 - i12) / 2;
                }
                if (layout.getLineCount() > 0) {
                    lineBottom = ((layout.getLineBottom(0) - layout.getLineTop(0)) - ((int) this.e.getTextSize())) / 2;
                } else {
                    lineBottom = 0;
                }
                canvas.translate(i7 + i10 + lineBottom, i7);
                layout.draw(canvas);
                if (layout.getHeight() > height2) {
                    height2 = layout.getHeight();
                }
                canvas.restoreToCount(iSave);
            } finally {
            }
        }
        if (this.l != height2 && (interfaceC2297541Eph = this.a) != null) {
            interfaceC2297541Eph.invalidate();
        }
    }
}
