package X;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import com.airbnb.lottie.L;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.animation.content.DrawingContent;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.Mask;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.value.LottieValueCallback;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1Hdp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public abstract class AbstractC2366621Hdp implements DrawingContent, C1HXM, InterfaceC2366191Hd8 {
    public final Paint LIZJ;
    public final Paint LIZLLL;
    public final Paint LJ;
    public final Paint LJFF;
    public final Paint LJI;
    public final String LJIIJJI;
    public final LottieDrawable LJIILIIL;
    public final Layer LJIILJJIL;
    public final C2366181Hd7 LJIILL;
    public C2366971HeO LJIILLIIL;
    public AbstractC2366621Hdp LJIIZILJ;
    public AbstractC2366621Hdp LJIJ;
    public List<AbstractC2366621Hdp> LJIJI;
    public final C2366411HdU LJIJJLI;
    public boolean LJIL;
    public final Path LIZ = new Path();
    public final Matrix LIZIZ = new Matrix();
    public final RectF LJII = new RectF();
    public final RectF LJIIIIZZ = new RectF();
    public final RectF LJIIIZ = new RectF();
    public final RectF LJIIJ = new RectF();
    public final Matrix LJIIL = new Matrix();
    public final List<AbstractC2367111Hec<?, ?>> LJIJJ = new ArrayList();

    public abstract void LJ(Canvas canvas, Matrix matrix, int i);

    public void LJIIIZ(KeyPath keyPath, int i, List<KeyPath> list, KeyPath keyPath2) {
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public final void setContents(List<Content> list, List<Content> list2) {
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public final String getName() {
        return this.LJIILJJIL.LIZJ;
    }

    @Override // X.C1HXM
    public final void onValueChanged() {
        this.LJIILIIL.invalidateSelf();
    }

    public final boolean LJI() {
        C2366181Hd7 c2366181Hd7 = this.LJIILL;
        if (c2366181Hd7 != null && !((ArrayList) c2366181Hd7.LIZ).isEmpty()) {
            return true;
        }
        return false;
    }

    public final void LIZJ() {
        if (this.LJIJI != null) {
            return;
        }
        if (this.LJIJ == null) {
            this.LJIJI = Collections.emptyList();
            return;
        }
        this.LJIJI = new ArrayList();
        for (AbstractC2366621Hdp abstractC2366621Hdp = this.LJIJ; abstractC2366621Hdp != null; abstractC2366621Hdp = abstractC2366621Hdp.LJIJ) {
            this.LJIJI.add(abstractC2366621Hdp);
        }
    }

    public final void LIZ(AbstractC2367111Hec<?, ?> abstractC2367111Hec) {
        if (abstractC2367111Hec == null) {
            return;
        }
        this.LJIJJ.add(abstractC2367111Hec);
    }

    public final void LIZLLL(Canvas canvas) {
        L.beginSection("Layer#clearLayer");
        RectF rectF = this.LJII;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.LJI);
        L.endSection("Layer#clearLayer");
    }

    public final void LJIIIIZZ(float f) {
        this.LJIILIIL.getComposition().getPerformanceTracker().recordRenderTime(this.LJIILJJIL.LIZJ, f);
    }

    public void LJIIJ(float f) {
        C2366971HeO c2366971HeO;
        C2366411HdU c2366411HdU = this.LJIJJLI;
        c2366411HdU.LIZIZ.LJIIIZ(f);
        c2366411HdU.LIZJ.LJIIIZ(f);
        c2366411HdU.LIZLLL.LJIIIZ(f);
        c2366411HdU.LJ.LJIIIZ(f);
        c2366411HdU.LJFF.LJIIIZ(f);
        C2366971HeO c2366971HeO2 = c2366411HdU.LJI;
        if (c2366971HeO2 != null) {
            c2366971HeO2.LJIIIZ(f);
        }
        C2366971HeO c2366971HeO3 = c2366411HdU.LJII;
        if (c2366971HeO3 != null) {
            c2366971HeO3.LJIIIZ(f);
        }
        if (this.LJIILL != null) {
            for (int i = 0; i < ((ArrayList) this.LJIILL.LIZ).size(); i++) {
                ((AbstractC2367111Hec) ((ArrayList) this.LJIILL.LIZ).get(i)).LJIIIZ(f);
            }
        }
        float f2 = this.LJIILJJIL.LJIIL;
        if (f2 != 0.0f) {
            f /= f2;
        }
        if (C2368421Hgj.LIZJ.LIZ && (c2366971HeO = this.LJIILLIIL) != null) {
            c2366971HeO.LJIIIZ(f / f2);
        }
        AbstractC2366621Hdp abstractC2366621Hdp = this.LJIIZILJ;
        if (abstractC2366621Hdp != null) {
            abstractC2366621Hdp.LJIIJ(abstractC2366621Hdp.LJIILJJIL.LJIIL * f);
        }
        for (int i2 = 0; i2 < ((ArrayList) this.LJIJJ).size(); i2++) {
            ((AbstractC2367111Hec) ((ArrayList) this.LJIJJ).get(i2)).LJIIIZ(f);
        }
    }

    @Override // X.InterfaceC2366191Hd8
    public <T> void addValueCallback(T t2, LottieValueCallback<T> lottieValueCallback) {
        this.LJIJJLI.LIZJ(t2, lottieValueCallback);
    }

    @Override // com.airbnb.lottie.animation.content.DrawingContent
    public void getBounds(RectF rectF, Matrix matrix) {
        if (C2368421Hgj.LIZJ.LIZ) {
            this.LJII.set(0.0f, 0.0f, 0.0f, 0.0f);
            LIZJ();
        }
        this.LJIIL.set(matrix);
        this.LJIIL.preConcat(this.LJIJJLI.LIZLLL());
    }

    public void LJFF(RectF rectF, Matrix matrix) {
        this.LJII.set(0.0f, 0.0f, 0.0f, 0.0f);
        LIZJ();
        this.LJIIL.set(matrix);
        List<AbstractC2366621Hdp> list = this.LJIJI;
        if (list != null) {
            int size = list.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                } else {
                    this.LJIIL.preConcat(this.LJIJI.get(size).LJIJJLI.LIZLLL());
                }
            }
        } else {
            AbstractC2366621Hdp abstractC2366621Hdp = this.LJIJ;
            if (abstractC2366621Hdp != null) {
                this.LJIIL.preConcat(abstractC2366621Hdp.LJIJJLI.LIZLLL());
            }
        }
        this.LJIIL.preConcat(this.LJIJJLI.LIZLLL());
    }

    public final void LJII(RectF rectF, Matrix matrix) {
        AbstractC2366621Hdp abstractC2366621Hdp = this.LJIIZILJ;
        if (abstractC2366621Hdp == null || this.LJIILJJIL.LJIJJ == Layer.MatteType.Invert) {
            return;
        }
        if (C2368421Hgj.LIZJ.LIZ) {
            this.LJIIIZ.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.LJIIZILJ.LJFF(this.LJIIIZ, matrix);
            if (!rectF.intersect(this.LJIIIZ)) {
                rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
                return;
            }
            return;
        }
        abstractC2366621Hdp.getBounds(this.LJIIIZ, matrix);
        rectF.set(Math.max(rectF.left, this.LJIIIZ.left), Math.max(rectF.top, this.LJIIIZ.top), Math.min(rectF.right, this.LJIIIZ.right), Math.min(rectF.bottom, this.LJIIIZ.bottom));
    }

    public AbstractC2366621Hdp(LottieDrawable lottieDrawable, Layer layer) {
        this.LJIL = true;
        if (C2368421Hgj.LIZJ.LIZ) {
            this.LIZJ = new C2366661Hdt(1);
            this.LIZLLL = new C2366661Hdt(PorterDuff.Mode.DST_IN, 0);
            this.LJ = new C2366661Hdt(PorterDuff.Mode.DST_OUT, 0);
            this.LJFF = new C2366661Hdt(1);
            this.LJI = new C2366661Hdt(PorterDuff.Mode.CLEAR);
        } else {
            this.LIZJ = new Paint(1);
            Paint paint = new Paint(1);
            this.LIZLLL = paint;
            Paint paint2 = new Paint(1);
            this.LJ = paint2;
            this.LJFF = new Paint(1);
            Paint paint3 = new Paint();
            this.LJI = paint3;
            paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        }
        this.LJIILIIL = lottieDrawable;
        this.LJIILJJIL = layer;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(layer.LIZJ);
        sb.append("#draw");
        this.LJIIJJI = StringBuilderCache.release(sb);
        if (layer.LJIJJ == Layer.MatteType.Invert) {
            this.LJFF.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        } else {
            this.LJFF.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        }
        C2366021Hcr c2366021Hcr = layer.LJIIIIZZ;
        c2366021Hcr.getClass();
        C2366411HdU c2366411HdU = new C2366411HdU(c2366021Hcr);
        this.LJIJJLI = c2366411HdU;
        c2366411HdU.LIZIZ(this);
        List<Mask> list = layer.LJII;
        if (list != null && !list.isEmpty()) {
            C2366181Hd7 c2366181Hd7 = new C2366181Hd7(layer.LJII);
            this.LJIILL = c2366181Hd7;
            Iterator it = ((ArrayList) c2366181Hd7.LIZ).iterator();
            while (it.hasNext()) {
                ((AbstractC2367111Hec) it.next()).LIZ(this);
            }
            Iterator it2 = ((ArrayList) this.LJIILL.LIZIZ).iterator();
            while (it2.hasNext()) {
                AbstractC2367111Hec<?, ?> abstractC2367111Hec = (AbstractC2367111Hec) it2.next();
                LIZ(abstractC2367111Hec);
                abstractC2367111Hec.LIZ(this);
            }
        }
        if (!this.LJIILJJIL.LJIJI.isEmpty()) {
            C2366971HeO c2366971HeO = new C2366971HeO(this.LJIILJJIL.LJIJI);
            this.LJIILLIIL = c2366971HeO;
            c2366971HeO.LIZIZ = true;
            c2366971HeO.LIZ(new C1HXM() { // from class: X.1Hd9
                @Override // X.C1HXM
                public final void onValueChanged() {
                    boolean z = true;
                    if (C2368421Hgj.LIZJ.LIZ) {
                        AbstractC2366621Hdp abstractC2366621Hdp = this.LIZ;
                        if (abstractC2366621Hdp.LJIILLIIL.LJIIJJI() != 1.0f) {
                            z = false;
                        }
                        if (z != abstractC2366621Hdp.LJIL) {
                            abstractC2366621Hdp.LJIL = z;
                            abstractC2366621Hdp.LJIILIIL.invalidateSelf();
                            return;
                        }
                        return;
                    }
                    AbstractC2366621Hdp abstractC2366621Hdp2 = this.LIZ;
                    if (abstractC2366621Hdp2.LJIILLIIL.LJI().floatValue() != 1.0f) {
                        z = false;
                    }
                    if (z == abstractC2366621Hdp2.LJIL) {
                        return;
                    }
                    abstractC2366621Hdp2.LJIL = z;
                    abstractC2366621Hdp2.LJIILIIL.invalidateSelf();
                }
            });
            boolean z = this.LJIILLIIL.LJI().floatValue() == 1.0f;
            if (z != this.LJIL) {
                this.LJIL = z;
                this.LJIILIIL.invalidateSelf();
            }
            LIZ(this.LJIILLIIL);
            return;
        }
        if (true == this.LJIL) {
            return;
        }
        this.LJIL = true;
        this.LJIILIIL.invalidateSelf();
    }

    public final void LIZIZ(Canvas canvas, Matrix matrix, Mask.MaskMode maskMode) {
        Paint paint;
        if (C2367671HfW.LIZIZ[maskMode.ordinal()] != 1) {
            paint = this.LIZLLL;
        } else {
            paint = this.LJ;
        }
        int size = this.LJIILL.LIZJ.size();
        for (int i = 0; i < size; i++) {
            if (this.LJIILL.LIZJ.get(i).LIZ == maskMode) {
                L.beginSection("Layer#drawMask");
                L.beginSection("Layer#saveLayer");
                canvas.saveLayer(this.LJII, paint);
                L.endSection("Layer#saveLayer");
                LIZLLL(canvas);
                for (int i2 = 0; i2 < size; i2++) {
                    if (this.LJIILL.LIZJ.get(i2).LIZ == maskMode) {
                        this.LIZ.set((Path) ((AbstractC2367111Hec) ((ArrayList) this.LJIILL.LIZ).get(i2)).LJI());
                        this.LIZ.transform(matrix);
                        AbstractC2367111Hec abstractC2367111Hec = (AbstractC2367111Hec) ((ArrayList) this.LJIILL.LIZIZ).get(i2);
                        int alpha = this.LIZJ.getAlpha();
                        this.LIZJ.setAlpha((int) (((Integer) abstractC2367111Hec.LJI()).intValue() * 2.55f));
                        canvas.drawPath(this.LIZ, this.LIZJ);
                        this.LIZJ.setAlpha(alpha);
                    }
                }
                L.beginSection("Layer#restoreLayer");
                canvas.restore();
                L.endSection("Layer#restoreLayer");
                L.endSection("Layer#drawMask");
                return;
            }
        }
    }

    @Override // com.airbnb.lottie.animation.content.DrawingContent
    public final void draw(Canvas canvas, Matrix matrix, int i) {
        boolean z;
        boolean z2;
        L.beginSection(this.LJIIJJI);
        if (!this.LJIL) {
            L.endSection(this.LJIIJJI);
            return;
        }
        LIZJ();
        L.beginSection("Layer#parentMatrix");
        this.LIZIZ.reset();
        this.LIZIZ.set(matrix);
        int i2 = 1;
        for (int size = this.LJIJI.size() - 1; size >= 0; size--) {
            this.LIZIZ.preConcat(this.LJIJI.get(size).LJIJJLI.LIZLLL());
        }
        L.endSection("Layer#parentMatrix");
        int iIntValue = (int) ((((i / 255.0f) * LJI().intValue()) / 100.0f) * 255.0f);
        boolean z3 = false;
        if (this.LJIIZILJ != null) {
            z = true;
        } else {
            z = false;
        }
        if (!z && !LJI()) {
            this.LIZIZ.preConcat(this.LJIJJLI.LIZLLL());
            L.beginSection("Layer#drawLayer");
            LJ(canvas, this.LIZIZ, iIntValue);
            L.endSection("Layer#drawLayer");
            LJIIIIZZ(L.endSection(this.LJIIJJI));
            return;
        }
        L.beginSection("Layer#computeBounds");
        this.LJII.set(0.0f, 0.0f, 0.0f, 0.0f);
        getBounds(this.LJII, this.LIZIZ);
        if (C2368421Hgj.LIZJ.LIZ) {
            LJII(this.LJII, matrix);
        } else {
            LJII(this.LJII, this.LIZIZ);
        }
        this.LIZIZ.preConcat(this.LJIJJLI.LIZLLL());
        RectF rectF = this.LJII;
        Matrix matrix2 = this.LIZIZ;
        this.LJIIIIZZ.set(0.0f, 0.0f, 0.0f, 0.0f);
        if (LJI()) {
            int size2 = this.LJIILL.LIZJ.size();
            int i3 = 0;
            while (true) {
                if (i3 < size2) {
                    Mask mask = this.LJIILL.LIZJ.get(i3);
                    this.LIZ.set((Path) ((AbstractC2367111Hec) ((ArrayList) this.LJIILL.LIZ).get(i3)).LJI());
                    this.LIZ.transform(matrix2);
                    int i4 = C2367671HfW.LIZIZ[mask.LIZ.ordinal()];
                    if (i4 == i2 || i4 == 2) {
                        break;
                    }
                    this.LIZ.computeBounds(this.LJIIJ, z3);
                    if (i3 == 0) {
                        this.LJIIIIZZ.set(this.LJIIJ);
                    } else {
                        RectF rectF2 = this.LJIIIIZZ;
                        rectF2.set(Math.min(rectF2.left, this.LJIIJ.left), Math.min(this.LJIIIIZZ.top, this.LJIIJ.top), Math.max(this.LJIIIIZZ.right, this.LJIIJ.right), Math.max(this.LJIIIIZZ.bottom, this.LJIIJ.bottom));
                    }
                    i3++;
                    i2 = 1;
                    z3 = false;
                } else if (C2368421Hgj.LIZJ.LIZ) {
                    if (!rectF.intersect(this.LJIIIIZZ)) {
                        rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                } else {
                    rectF.set(Math.max(rectF.left, this.LJIIIIZZ.left), Math.max(rectF.top, this.LJIIIIZZ.top), Math.min(rectF.right, this.LJIIIIZZ.right), Math.min(rectF.bottom, this.LJIIIIZZ.bottom));
                }
            }
        }
        C2368311HgY c2368311HgY = C2368421Hgj.LIZJ;
        if (c2368311HgY.LIZ) {
            if (!this.LJII.intersect(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight())) {
                this.LJII.set(0.0f, 0.0f, 0.0f, 0.0f);
            }
        } else {
            this.LJII.set(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
        }
        L.endSection("Layer#computeBounds");
        if (c2368311HgY.LIZ) {
            if (this.LJII.width() >= 1.0f && this.LJII.height() >= 1.0f) {
                this.LIZJ.setAlpha(255);
            } else {
                LJIIIIZZ(L.endSection(this.LJIIJJI));
                return;
            }
        }
        L.beginSection("Layer#saveLayer");
        canvas.saveLayer(this.LJII, this.LIZJ);
        L.endSection("Layer#saveLayer");
        LIZLLL(canvas);
        L.beginSection("Layer#drawLayer");
        LJ(canvas, this.LIZIZ, iIntValue);
        L.endSection("Layer#drawLayer");
        if (LJI()) {
            Matrix matrix3 = this.LIZIZ;
            LIZIZ(canvas, matrix3, Mask.MaskMode.MaskModeAdd);
            LIZIZ(canvas, matrix3, Mask.MaskMode.MaskModeIntersect);
            LIZIZ(canvas, matrix3, Mask.MaskMode.MaskModeSubtract);
        }
        if (this.LJIIZILJ != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            L.beginSection("Layer#drawMatte");
            L.beginSection("Layer#saveLayer");
            canvas.saveLayer(this.LJII, this.LJFF);
            L.endSection("Layer#saveLayer");
            LIZLLL(canvas);
            this.LJIIZILJ.draw(canvas, matrix, iIntValue);
            L.beginSection("Layer#restoreLayer");
            canvas.restore();
            L.endSection("Layer#restoreLayer");
            L.endSection("Layer#drawMatte");
        }
        L.beginSection("Layer#restoreLayer");
        canvas.restore();
        L.endSection("Layer#restoreLayer");
        LJIIIIZZ(L.endSection(this.LJIIJJI));
    }

    @Override // X.InterfaceC2366191Hd8
    public final void resolveKeyPath(KeyPath keyPath, int i, List<KeyPath> list, KeyPath keyPath2) {
        if (!keyPath.matches(this.LJIILJJIL.LIZJ, i)) {
            return;
        }
        if (!"__container".equals(this.LJIILJJIL.LIZJ)) {
            keyPath2 = keyPath2.addKey(this.LJIILJJIL.LIZJ);
            if (keyPath.fullyResolvesTo(this.LJIILJJIL.LIZJ, i)) {
                list.add(keyPath2.resolve(this));
            }
        }
        if (keyPath.propagateToChildren(this.LJIILJJIL.LIZJ, i)) {
            LJIIIZ(keyPath, i + keyPath.incrementDepthBy(this.LJIILJJIL.LIZJ, i), list, keyPath2);
        }
    }
}
