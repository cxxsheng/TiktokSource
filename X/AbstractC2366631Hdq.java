package X;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import com.bytedance.lottie.LottieDrawable;
import com.bytedance.lottie.model.content.Mask;
import com.bytedance.lottie.model.layer.Layer;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1Hdq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public abstract class AbstractC2366631Hdq implements InterfaceC2366551Hdi, InterfaceC2366281HdH, InterfaceC2366301HdJ {
    public final Path LIZ = new Path();
    public final Matrix LIZIZ = new Matrix();
    public final Paint LIZJ = new Paint(1);
    public final Paint LIZLLL;
    public final Paint LJ;
    public final Paint LJFF;
    public final Paint LJI;
    public final RectF LJII;
    public final RectF LJIIIIZZ;
    public final RectF LJIIIZ;
    public final RectF LJIIJ;
    public final Matrix LJIIJJI;
    public final LottieDrawable LJIIL;
    public final Layer LJIILIIL;
    public final C2366651Hds LJIILJJIL;
    public AbstractC2366631Hdq LJIILL;
    public AbstractC2366631Hdq LJIILLIIL;
    public List<AbstractC2366631Hdq> LJIIZILJ;
    public final List<AbstractC2367101Heb<?, ?>> LJIJ;
    public final C2366451HdY LJIJI;
    public boolean LJIJJ;

    public abstract void LJFF(Canvas canvas, Matrix matrix, int i);

    public void LJIIIIZZ(C2366641Hdr c2366641Hdr, int i, List<C2366641Hdr> list, C2366641Hdr c2366641Hdr2) {
    }

    @Override // X.InterfaceC2366391HdS
    public final void setContents(List<InterfaceC2366391HdS> list, List<InterfaceC2366391HdS> list2) {
    }

    @Override // X.InterfaceC2366391HdS
    public final String getName() {
        return this.LJIILIIL.LIZJ;
    }

    @Override // X.InterfaceC2366281HdH
    public final void onValueChanged() {
        this.LJIIL.invalidateSelf();
    }

    public final boolean LJI() {
        C2366651Hds c2366651Hds = this.LJIILJJIL;
        if (c2366651Hds != null && !((ArrayList) c2366651Hds.LIZ).isEmpty()) {
            return true;
        }
        return false;
    }

    public final void LJII() {
        C2366671Hdu c2366671Hdu = this.LJIIL.b.LIZ;
        String str = this.LJIILIIL.LIZJ;
        if (c2366671Hdu.LIZ) {
            C2366691Hdw c2366691Hdw = (C2366691Hdw) ((HashMap) c2366671Hdu.LIZJ).get(str);
            if (c2366691Hdw == null) {
                c2366691Hdw = new C2366691Hdw();
                ((HashMap) c2366671Hdu.LIZJ).put(str, c2366691Hdw);
            }
            int i = c2366691Hdw.LIZ + 1;
            c2366691Hdw.LIZ = i;
            if (i == Integer.MAX_VALUE) {
                c2366691Hdw.LIZ = 1073741823;
            }
            if (str.equals("__container")) {
                Iterator it = c2366671Hdu.LIZIZ.iterator();
                while (it.hasNext()) {
                    ((InterfaceC2366681Hdv) it.next()).LIZ();
                }
            }
        }
    }

    public final void LIZJ(AbstractC2367101Heb<?, ?> abstractC2367101Heb) {
        this.LJIJ.add(abstractC2367101Heb);
    }

    public final void LJ(Canvas canvas) {
        RectF rectF = this.LJII;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.LJI);
        C1900160zRD.LIZ();
    }

    public void LJIIIZ(float f) {
        C2366451HdY c2366451HdY = this.LJIJI;
        c2366451HdY.LIZIZ.LJII(f);
        c2366451HdY.LIZJ.LJII(f);
        c2366451HdY.LIZLLL.LJII(f);
        c2366451HdY.LJ.LJII(f);
        c2366451HdY.LJFF.LJII(f);
        C2366831HeA c2366831HeA = c2366451HdY.LJI;
        if (c2366831HeA != null) {
            c2366831HeA.LJII(f);
        }
        C2366831HeA c2366831HeA2 = c2366451HdY.LJII;
        if (c2366831HeA2 != null) {
            c2366831HeA2.LJII(f);
        }
        if (this.LJIILJJIL != null) {
            for (int i = 0; i < ((ArrayList) this.LJIILJJIL.LIZ).size(); i++) {
                ((AbstractC2367101Heb) ((ArrayList) this.LJIILJJIL.LIZ).get(i)).LJII(f);
            }
        }
        float f2 = this.LJIILIIL.LJIIL;
        if (f2 != 0.0f) {
            f /= f2;
        }
        AbstractC2366631Hdq abstractC2366631Hdq = this.LJIILL;
        if (abstractC2366631Hdq != null) {
            abstractC2366631Hdq.LJIIIZ(abstractC2366631Hdq.LJIILIIL.LJIIL * f);
        }
        for (int i2 = 0; i2 < ((ArrayList) this.LJIJ).size(); i2++) {
            ((AbstractC2367101Heb) ((ArrayList) this.LJIJ).get(i2)).LJII(f);
        }
    }

    @Override // X.InterfaceC2366301HdJ
    public <T> void LIZ(T t2, C2367701HfZ<T> c2367701HfZ) {
        this.LJIJI.LIZJ(t2, c2367701HfZ);
    }

    @Override // X.InterfaceC2366551Hdi
    public void getBounds(RectF rectF, Matrix matrix) {
        this.LJIIJJI.set(matrix);
        this.LJIIJJI.preConcat(this.LJIJI.LIZLLL());
    }

    public AbstractC2366631Hdq(LottieDrawable lottieDrawable, Layer layer) {
        Paint paint = new Paint(1);
        this.LIZLLL = paint;
        Paint paint2 = new Paint(1);
        this.LJ = paint2;
        Paint paint3 = new Paint(1);
        this.LJFF = paint3;
        Paint paint4 = new Paint();
        this.LJI = paint4;
        this.LJII = new RectF();
        this.LJIIIIZZ = new RectF();
        this.LJIIIZ = new RectF();
        this.LJIIJ = new RectF();
        this.LJIIJJI = new Matrix();
        this.LJIJ = new ArrayList();
        this.LJIJJ = true;
        this.LJIIL = lottieDrawable;
        this.LJIILIIL = layer;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(layer.LIZJ);
        sb.append("#draw");
        StringBuilderCache.release(sb);
        paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        if (layer.LJIJJ == Layer.MatteType.Invert) {
            paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        } else {
            paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        }
        C2366461HdZ c2366461HdZ = layer.LJIIIIZZ;
        c2366461HdZ.getClass();
        C2366451HdY c2366451HdY = new C2366451HdY(c2366461HdZ);
        this.LJIJI = c2366451HdY;
        c2366451HdY.LIZIZ(this);
        List<Mask> list = layer.LJII;
        if (list != null && !list.isEmpty()) {
            C2366651Hds c2366651Hds = new C2366651Hds(layer.LJII);
            this.LJIILJJIL = c2366651Hds;
            Iterator it = ((ArrayList) c2366651Hds.LIZ).iterator();
            while (it.hasNext()) {
                ((AbstractC2367101Heb) it.next()).LIZ(this);
            }
            Iterator it2 = ((ArrayList) this.LJIILJJIL.LIZIZ).iterator();
            while (it2.hasNext()) {
                AbstractC2367101Heb<?, ?> abstractC2367101Heb = (AbstractC2367101Heb) it2.next();
                LIZJ(abstractC2367101Heb);
                abstractC2367101Heb.LIZ(this);
            }
        }
        if (!this.LJIILIIL.LJIJI.isEmpty()) {
            final C2366831HeA c2366831HeA = new C2366831HeA(this.LJIILIIL.LJIJI);
            c2366831HeA.LIZIZ = true;
            c2366831HeA.LIZ(new InterfaceC2366281HdH() { // from class: X.1HdL
                @Override // X.InterfaceC2366281HdH
                public final void onValueChanged() {
                    boolean z;
                    AbstractC2366631Hdq abstractC2366631Hdq = this.LIZIZ;
                    if (c2366831HeA.LJ().floatValue() == 1.0f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z != abstractC2366631Hdq.LJIJJ) {
                        abstractC2366631Hdq.LJIJJ = z;
                        abstractC2366631Hdq.LJIIL.invalidateSelf();
                    }
                }
            });
            boolean z = c2366831HeA.LJ().floatValue() == 1.0f;
            if (z != this.LJIJJ) {
                this.LJIJJ = z;
                this.LJIIL.invalidateSelf();
            }
            LIZJ(c2366831HeA);
            return;
        }
        if (true == this.LJIJJ) {
            return;
        }
        this.LJIJJ = true;
        this.LJIIL.invalidateSelf();
    }

    public final void LIZLLL(Canvas canvas, Matrix matrix, Mask.MaskMode maskMode) {
        Paint paint;
        if (C2367661HfV.LIZIZ[maskMode.ordinal()] != 1) {
            paint = this.LIZLLL;
        } else {
            paint = this.LJ;
        }
        int size = this.LJIILJJIL.LIZJ.size();
        for (int i = 0; i < size; i++) {
            if (this.LJIILJJIL.LIZJ.get(i).LIZ == maskMode) {
                canvas.saveLayer(this.LJII, paint);
                C1900160zRD.LIZ();
                LJ(canvas);
                for (int i2 = 0; i2 < size; i2++) {
                    if (this.LJIILJJIL.LIZJ.get(i2).LIZ == maskMode) {
                        this.LIZ.set((Path) ((AbstractC2367101Heb) ((ArrayList) this.LJIILJJIL.LIZ).get(i2)).LJ());
                        this.LIZ.transform(matrix);
                        AbstractC2367101Heb abstractC2367101Heb = (AbstractC2367101Heb) ((ArrayList) this.LJIILJJIL.LIZIZ).get(i2);
                        int alpha = this.LIZJ.getAlpha();
                        this.LIZJ.setAlpha((int) (((Integer) abstractC2367101Heb.LJ()).intValue() * 2.55f));
                        canvas.drawPath(this.LIZ, this.LIZJ);
                        this.LIZJ.setAlpha(alpha);
                    }
                }
                canvas.restore();
                C1900160zRD.LIZ();
                C1900160zRD.LIZ();
                return;
            }
        }
    }

    @Override // X.InterfaceC2366551Hdi
    public final void draw(Canvas canvas, Matrix matrix, int i) {
        if (!this.LJIJJ) {
            C1900160zRD.LIZ();
            return;
        }
        if (this.LJIIZILJ == null) {
            if (this.LJIILLIIL == null) {
                this.LJIIZILJ = Collections.emptyList();
            } else {
                this.LJIIZILJ = new ArrayList();
                for (AbstractC2366631Hdq abstractC2366631Hdq = this.LJIILLIIL; abstractC2366631Hdq != null; abstractC2366631Hdq = abstractC2366631Hdq.LJIILLIIL) {
                    this.LJIIZILJ.add(abstractC2366631Hdq);
                }
            }
        }
        this.LIZIZ.reset();
        this.LIZIZ.set(matrix);
        int i2 = 1;
        for (int size = this.LJIIZILJ.size() - 1; size >= 0; size--) {
            this.LIZIZ.preConcat(this.LJIIZILJ.get(size).LJIJI.LIZLLL());
        }
        C1900160zRD.LIZ();
        int iIntValue = (int) ((((i / 255.0f) * LJ().intValue()) / 100.0f) * 255.0f);
        if (this.LJIILL == null && !LJI()) {
            this.LIZIZ.preConcat(this.LJIJI.LIZLLL());
            LJFF(canvas, this.LIZIZ, iIntValue);
            C1900160zRD.LIZ();
            C1900160zRD.LIZ();
            LJII();
            return;
        }
        this.LJII.set(0.0f, 0.0f, 0.0f, 0.0f);
        getBounds(this.LJII, this.LIZIZ);
        RectF rectF = this.LJII;
        Matrix matrix2 = this.LIZIZ;
        AbstractC2366631Hdq abstractC2366631Hdq2 = this.LJIILL;
        if (abstractC2366631Hdq2 != null && this.LJIILIIL.LJIJJ != Layer.MatteType.Invert) {
            abstractC2366631Hdq2.getBounds(this.LJIIIZ, matrix2);
            rectF.set(Math.max(rectF.left, this.LJIIIZ.left), Math.max(rectF.top, this.LJIIIZ.top), Math.min(rectF.right, this.LJIIIZ.right), Math.min(rectF.bottom, this.LJIIIZ.bottom));
        }
        this.LIZIZ.preConcat(this.LJIJI.LIZLLL());
        RectF rectF2 = this.LJII;
        Matrix matrix3 = this.LIZIZ;
        this.LJIIIIZZ.set(0.0f, 0.0f, 0.0f, 0.0f);
        if (LJI()) {
            int size2 = this.LJIILJJIL.LIZJ.size();
            int i3 = 0;
            while (true) {
                if (i3 < size2) {
                    Mask mask = this.LJIILJJIL.LIZJ.get(i3);
                    this.LIZ.set((Path) ((AbstractC2367101Heb) ((ArrayList) this.LJIILJJIL.LIZ).get(i3)).LJ());
                    this.LIZ.transform(matrix3);
                    int i4 = C2367661HfV.LIZIZ[mask.LIZ.ordinal()];
                    if (i4 == i2 || i4 == 2) {
                        break;
                    }
                    this.LIZ.computeBounds(this.LJIIJ, false);
                    if (i3 == 0) {
                        this.LJIIIIZZ.set(this.LJIIJ);
                    } else {
                        RectF rectF3 = this.LJIIIIZZ;
                        rectF3.set(Math.min(rectF3.left, this.LJIIJ.left), Math.min(this.LJIIIIZZ.top, this.LJIIJ.top), Math.max(this.LJIIIIZZ.right, this.LJIIJ.right), Math.max(this.LJIIIIZZ.bottom, this.LJIIJ.bottom));
                    }
                    i3++;
                    i2 = 1;
                } else {
                    rectF2.set(Math.max(rectF2.left, this.LJIIIIZZ.left), Math.max(rectF2.top, this.LJIIIIZZ.top), Math.min(rectF2.right, this.LJIIIIZZ.right), Math.min(rectF2.bottom, this.LJIIIIZZ.bottom));
                    break;
                }
            }
        }
        this.LJII.set(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
        C1900160zRD.LIZ();
        canvas.saveLayer(this.LJII, this.LIZJ);
        C1900160zRD.LIZ();
        LJ(canvas);
        LJFF(canvas, this.LIZIZ, iIntValue);
        C1900160zRD.LIZ();
        if (LJI()) {
            Matrix matrix4 = this.LIZIZ;
            LIZLLL(canvas, matrix4, Mask.MaskMode.MaskModeAdd);
            LIZLLL(canvas, matrix4, Mask.MaskMode.MaskModeIntersect);
            LIZLLL(canvas, matrix4, Mask.MaskMode.MaskModeSubtract);
        }
        if (this.LJIILL != null) {
            canvas.saveLayer(this.LJII, this.LJFF);
            C1900160zRD.LIZ();
            LJ(canvas);
            this.LJIILL.draw(canvas, matrix, iIntValue);
            canvas.restore();
            C1900160zRD.LIZ();
            C1900160zRD.LIZ();
        }
        canvas.restore();
        C1900160zRD.LIZ();
        C1900160zRD.LIZ();
        LJII();
    }

    @Override // X.InterfaceC2366301HdJ
    public final void LIZIZ(C2366641Hdr c2366641Hdr, int i, List<C2366641Hdr> list, C2366641Hdr c2366641Hdr2) {
        if (!c2366641Hdr.LIZJ(this.LJIILIIL.LIZJ, i)) {
            return;
        }
        if (!"__container".equals(this.LJIILIIL.LIZJ)) {
            String str = this.LJIILIIL.LIZJ;
            c2366641Hdr2.getClass();
            C2366641Hdr c2366641Hdr3 = new C2366641Hdr(c2366641Hdr2);
            c2366641Hdr3.LIZ.add(str);
            if (c2366641Hdr.LIZ(this.LJIILIIL.LIZJ, i)) {
                C2366641Hdr c2366641Hdr4 = new C2366641Hdr(c2366641Hdr3);
                c2366641Hdr4.LIZIZ = this;
                ((ArrayList) list).add(c2366641Hdr4);
            }
            c2366641Hdr2 = c2366641Hdr3;
        }
        if (c2366641Hdr.LIZLLL(this.LJIILIIL.LIZJ, i)) {
            LJIIIIZZ(c2366641Hdr, i + c2366641Hdr.LIZIZ(this.LJIILIIL.LIZJ, i), list, c2366641Hdr2);
        }
    }
}
