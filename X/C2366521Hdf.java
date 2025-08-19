package X;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.bytedance.lottie.LottieDrawable;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1Hdf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2366521Hdf implements InterfaceC2366551Hdi, InterfaceC2366351HdO, InterfaceC2366281HdH, InterfaceC2366301HdJ {
    public final Matrix LIZ;
    public final Path LIZIZ;
    public final RectF LIZJ;
    public final String LIZLLL;
    public final List<InterfaceC2366391HdS> LJ;
    public final LottieDrawable LJFF;
    public List<InterfaceC2366351HdO> LJI;
    public final C2366451HdY LJII;

    @Override // X.InterfaceC2366391HdS
    public final String getName() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC2366281HdH
    public final void onValueChanged() {
        this.LJFF.invalidateSelf();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<InterfaceC2366351HdO> LIZJ() {
        if (this.LJI == null) {
            this.LJI = new ArrayList();
            for (int i = 0; i < this.LJ.size(); i++) {
                InterfaceC2366391HdS interfaceC2366391HdS = this.LJ.get(i);
                if (interfaceC2366391HdS instanceof InterfaceC2366351HdO) {
                    this.LJI.add(interfaceC2366391HdS);
                }
            }
        }
        return this.LJI;
    }

    @Override // X.InterfaceC2366351HdO
    public final Path getPath() {
        this.LIZ.reset();
        C2366451HdY c2366451HdY = this.LJII;
        if (c2366451HdY != null) {
            this.LIZ.set(c2366451HdY.LIZLLL());
        }
        this.LIZIZ.reset();
        for (int size = this.LJ.size() - 1; size >= 0; size--) {
            InterfaceC2366391HdS interfaceC2366391HdS = this.LJ.get(size);
            if (interfaceC2366391HdS instanceof InterfaceC2366351HdO) {
                this.LIZIZ.addPath(((InterfaceC2366351HdO) interfaceC2366391HdS).getPath(), this.LIZ);
            }
        }
        return this.LIZIZ;
    }

    @Override // X.InterfaceC2366301HdJ
    public final <T> void LIZ(T t2, C2367701HfZ<T> c2367701HfZ) {
        C2366451HdY c2366451HdY = this.LJII;
        if (c2366451HdY != null) {
            c2366451HdY.LIZJ(t2, c2367701HfZ);
        }
    }

    @Override // X.InterfaceC2366391HdS
    public final void setContents(List<InterfaceC2366391HdS> list, List<InterfaceC2366391HdS> list2) {
        ArrayList arrayList = new ArrayList(list.size() + this.LJ.size());
        arrayList.addAll(list);
        for (int size = this.LJ.size() - 1; size >= 0; size--) {
            InterfaceC2366391HdS interfaceC2366391HdS = this.LJ.get(size);
            interfaceC2366391HdS.setContents(arrayList, this.LJ.subList(0, size));
            arrayList.add(interfaceC2366391HdS);
        }
    }

    @Override // X.InterfaceC2366551Hdi
    public final void getBounds(RectF rectF, Matrix matrix) {
        this.LIZ.set(matrix);
        C2366451HdY c2366451HdY = this.LJII;
        if (c2366451HdY != null) {
            this.LIZ.preConcat(c2366451HdY.LIZLLL());
        }
        this.LIZJ.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.LJ.size() - 1; size >= 0; size--) {
            InterfaceC2366391HdS interfaceC2366391HdS = this.LJ.get(size);
            if (interfaceC2366391HdS instanceof InterfaceC2366551Hdi) {
                ((InterfaceC2366551Hdi) interfaceC2366391HdS).getBounds(this.LIZJ, this.LIZ);
                if (rectF.isEmpty()) {
                    rectF.set(this.LIZJ);
                } else {
                    rectF.set(Math.min(rectF.left, this.LIZJ.left), Math.min(rectF.top, this.LIZJ.top), Math.max(rectF.right, this.LIZJ.right), Math.max(rectF.bottom, this.LIZJ.bottom));
                }
            }
        }
    }

    public C2366521Hdf(LottieDrawable lottieDrawable, AbstractC2366631Hdq abstractC2366631Hdq, C2366571Hdk c2366571Hdk) {
        C2366461HdZ c2366461HdZ;
        String str = c2366571Hdk.LIZ;
        List<InterfaceC2366131Hd2> list = c2366571Hdk.LIZIZ;
        ArrayList arrayList = new ArrayList(list.size());
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            InterfaceC2366391HdS interfaceC2366391HdSLIZ = list.get(i2).LIZ(lottieDrawable, abstractC2366631Hdq);
            if (interfaceC2366391HdSLIZ != null) {
                arrayList.add(interfaceC2366391HdSLIZ);
            }
        }
        List<InterfaceC2366131Hd2> list2 = c2366571Hdk.LIZIZ;
        while (true) {
            if (i < list2.size()) {
                InterfaceC2366131Hd2 interfaceC2366131Hd2 = list2.get(i);
                if (interfaceC2366131Hd2 instanceof C2366461HdZ) {
                    c2366461HdZ = (C2366461HdZ) interfaceC2366131Hd2;
                    break;
                }
                i++;
            } else {
                c2366461HdZ = null;
                break;
            }
        }
        this(lottieDrawable, abstractC2366631Hdq, str, arrayList, c2366461HdZ);
    }

    @Override // X.InterfaceC2366551Hdi
    public final void draw(Canvas canvas, Matrix matrix, int i) {
        this.LIZ.set(matrix);
        C2366451HdY c2366451HdY = this.LJII;
        if (c2366451HdY != null) {
            this.LIZ.preConcat(c2366451HdY.LIZLLL());
            i = (int) ((((LJ().intValue() / 100.0f) * i) / 255.0f) * 255.0f);
        }
        int size = this.LJ.size();
        while (true) {
            size--;
            if (size >= 0) {
                InterfaceC2366391HdS interfaceC2366391HdS = this.LJ.get(size);
                if (interfaceC2366391HdS instanceof InterfaceC2366551Hdi) {
                    ((InterfaceC2366551Hdi) interfaceC2366391HdS).draw(canvas, this.LIZ, i);
                }
            } else {
                return;
            }
        }
    }

    @Override // X.InterfaceC2366301HdJ
    public final void LIZIZ(C2366641Hdr c2366641Hdr, int i, List<C2366641Hdr> list, C2366641Hdr c2366641Hdr2) {
        if (!c2366641Hdr.LIZJ(this.LIZLLL, i)) {
            return;
        }
        if (!"__container".equals(this.LIZLLL)) {
            String str = this.LIZLLL;
            c2366641Hdr2.getClass();
            C2366641Hdr c2366641Hdr3 = new C2366641Hdr(c2366641Hdr2);
            c2366641Hdr3.LIZ.add(str);
            if (c2366641Hdr.LIZ(this.LIZLLL, i)) {
                C2366641Hdr c2366641Hdr4 = new C2366641Hdr(c2366641Hdr3);
                c2366641Hdr4.LIZIZ = this;
                ((ArrayList) list).add(c2366641Hdr4);
            }
            c2366641Hdr2 = c2366641Hdr3;
        }
        if (c2366641Hdr.LIZLLL(this.LIZLLL, i)) {
            int iLIZIZ = i + c2366641Hdr.LIZIZ(this.LIZLLL, i);
            for (int i2 = 0; i2 < this.LJ.size(); i2++) {
                InterfaceC2366391HdS interfaceC2366391HdS = this.LJ.get(i2);
                if (interfaceC2366391HdS instanceof InterfaceC2366301HdJ) {
                    ((InterfaceC2366301HdJ) interfaceC2366391HdS).LIZIZ(c2366641Hdr, iLIZIZ, list, c2366641Hdr2);
                }
            }
        }
    }

    public C2366521Hdf(LottieDrawable lottieDrawable, AbstractC2366631Hdq abstractC2366631Hdq, String str, List<InterfaceC2366391HdS> list, C2366461HdZ c2366461HdZ) {
        this.LIZ = new Matrix();
        this.LIZIZ = new Path();
        this.LIZJ = new RectF();
        this.LIZLLL = str;
        this.LJFF = lottieDrawable;
        this.LJ = list;
        if (c2366461HdZ != null) {
            C2366451HdY c2366451HdY = new C2366451HdY(c2366461HdZ);
            this.LJII = c2366451HdY;
            c2366451HdY.LIZ(abstractC2366631Hdq);
            c2366451HdY.LIZIZ(this);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) list;
        int size = arrayList2.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            InterfaceC2366391HdS interfaceC2366391HdS = (InterfaceC2366391HdS) arrayList2.get(size);
            if (interfaceC2366391HdS instanceof InterfaceC2366401HdT) {
                arrayList.add(interfaceC2366391HdS);
            }
        }
        int size2 = arrayList.size();
        while (true) {
            size2--;
            if (size2 >= 0) {
                ((InterfaceC2366401HdT) arrayList.get(size2)).absorbContent(arrayList2.listIterator(arrayList2.size()));
            } else {
                return;
            }
        }
    }
}
