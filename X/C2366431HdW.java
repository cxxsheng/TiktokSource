package X;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.bytedance.lottie.LottieDrawable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

/* renamed from: X.1HdW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2366431HdW implements InterfaceC2366551Hdi, InterfaceC2366351HdO, InterfaceC2366401HdT, InterfaceC2366281HdH, InterfaceC2366311HdK {
    public final Matrix LIZ = new Matrix();
    public final Path LIZIZ = new Path();
    public final LottieDrawable LIZJ;
    public final AbstractC2366631Hdq LIZLLL;
    public final String LJ;
    public final C2366831HeA LJFF;
    public final C2366831HeA LJI;
    public final C2366451HdY LJII;
    public C2366521Hdf LJIIIIZZ;

    @Override // X.InterfaceC2366391HdS
    public final String getName() {
        return this.LJ;
    }

    @Override // X.InterfaceC2366281HdH
    public final void onValueChanged() {
        this.LIZJ.invalidateSelf();
    }

    @Override // X.InterfaceC2366351HdO
    public final Path getPath() {
        Path path = this.LJIIIIZZ.getPath();
        this.LIZIZ.reset();
        float fFloatValue = this.LJFF.LJ().floatValue();
        float fFloatValue2 = this.LJI.LJ().floatValue();
        int i = (int) fFloatValue;
        while (true) {
            i--;
            if (i >= 0) {
                this.LIZ.set(this.LJII.LJ(i + fFloatValue2));
                this.LIZIZ.addPath(path, this.LIZ);
            } else {
                return this.LIZIZ;
            }
        }
    }

    @Override // X.InterfaceC2366401HdT
    public final void absorbContent(ListIterator<InterfaceC2366391HdS> listIterator) {
        if (this.LJIIIIZZ != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add(listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.LJIIIIZZ = new C2366521Hdf(this.LIZJ, this.LIZLLL, "Repeater", arrayList, null);
    }

    @Override // X.InterfaceC2366551Hdi
    public final void getBounds(RectF rectF, Matrix matrix) {
        this.LJIIIIZZ.getBounds(rectF, matrix);
    }

    @Override // X.InterfaceC2366391HdS
    public final void setContents(List<InterfaceC2366391HdS> list, List<InterfaceC2366391HdS> list2) {
        this.LJIIIIZZ.setContents(list, list2);
    }

    @Override // X.InterfaceC2366301HdJ
    public final <T> void LIZ(T t2, C2367701HfZ<T> c2367701HfZ) {
        if (this.LJII.LIZJ(t2, c2367701HfZ)) {
            return;
        }
        if (t2 == InterfaceC2366421HdV.LJIIL) {
            this.LJFF.LJIIIIZZ(c2367701HfZ);
        } else {
            if (t2 != InterfaceC2366421HdV.LJIILIIL) {
                return;
            }
            this.LJI.LJIIIIZZ(c2367701HfZ);
        }
    }

    public C2366431HdW(LottieDrawable lottieDrawable, AbstractC2366631Hdq abstractC2366631Hdq, C2366441HdX c2366441HdX) {
        this.LIZJ = lottieDrawable;
        this.LIZLLL = abstractC2366631Hdq;
        this.LJ = c2366441HdX.LIZ;
        AbstractC2367101Heb<Float, Float> abstractC2367101HebLIZ = c2366441HdX.LIZIZ.LIZ();
        this.LJFF = (C2366831HeA) abstractC2367101HebLIZ;
        abstractC2366631Hdq.LIZJ(abstractC2367101HebLIZ);
        abstractC2367101HebLIZ.LIZ(this);
        AbstractC2367101Heb<Float, Float> abstractC2367101HebLIZ2 = c2366441HdX.LIZJ.LIZ();
        this.LJI = (C2366831HeA) abstractC2367101HebLIZ2;
        abstractC2366631Hdq.LIZJ(abstractC2367101HebLIZ2);
        abstractC2367101HebLIZ2.LIZ(this);
        C2366461HdZ c2366461HdZ = c2366441HdX.LIZLLL;
        c2366461HdZ.getClass();
        C2366451HdY c2366451HdY = new C2366451HdY(c2366461HdZ);
        this.LJII = c2366451HdY;
        c2366451HdY.LIZ(abstractC2366631Hdq);
        c2366451HdY.LIZIZ(this);
    }

    @Override // X.InterfaceC2366551Hdi
    public final void draw(Canvas canvas, Matrix matrix, int i) {
        float fFloatValue = this.LJFF.LJ().floatValue();
        float fFloatValue2 = this.LJI.LJ().floatValue();
        float fFloatValue3 = this.LJII.LJI.LJ().floatValue() / 100.0f;
        float fFloatValue4 = this.LJII.LJII.LJ().floatValue() / 100.0f;
        int i2 = (int) fFloatValue;
        while (true) {
            i2--;
            if (i2 >= 0) {
                this.LIZ.set(matrix);
                float f = i2;
                this.LIZ.preConcat(this.LJII.LJ(f + fFloatValue2));
                this.LJIIIIZZ.draw(canvas, this.LIZ, (int) (i * (((f / fFloatValue) * (fFloatValue4 - fFloatValue3)) + fFloatValue3)));
            } else {
                return;
            }
        }
    }

    @Override // X.InterfaceC2366301HdJ
    public final void LIZIZ(C2366641Hdr c2366641Hdr, int i, List<C2366641Hdr> list, C2366641Hdr c2366641Hdr2) {
        C2366531Hdg.LIZLLL(c2366641Hdr, i, list, c2366641Hdr2, this);
    }
}
