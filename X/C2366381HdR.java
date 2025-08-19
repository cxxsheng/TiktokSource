package X;

import android.graphics.Matrix;
import android.graphics.Path;
import com.bytedance.lottie.model.content.MergePaths;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* renamed from: X.1HdR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2366381HdR implements InterfaceC2366351HdO, InterfaceC2366401HdT {
    public final Path LIZ = new Path();
    public final Path LIZIZ = new Path();
    public final Path LIZJ = new Path();
    public final List<InterfaceC2366351HdO> LIZLLL = new ArrayList();
    public final MergePaths LJ;

    @Override // X.InterfaceC2366351HdO
    public final Path getPath() {
        this.LIZJ.reset();
        int i = C2366371HdQ.LIZ[this.LJ.LIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            LIZ(Path.Op.XOR);
                        }
                    } else {
                        LIZ(Path.Op.INTERSECT);
                    }
                } else {
                    LIZ(Path.Op.REVERSE_DIFFERENCE);
                }
            } else {
                LIZ(Path.Op.UNION);
            }
        } else {
            for (int i2 = 0; i2 < ((ArrayList) this.LIZLLL).size(); i2++) {
                this.LIZJ.addPath(((InterfaceC2366351HdO) ((ArrayList) this.LIZLLL).get(i2)).getPath());
            }
        }
        return this.LIZJ;
    }

    public C2366381HdR(MergePaths mergePaths) {
        mergePaths.getClass();
        this.LJ = mergePaths;
    }

    @Override // X.InterfaceC2366401HdT
    public final void absorbContent(ListIterator<InterfaceC2366391HdS> listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            InterfaceC2366391HdS interfaceC2366391HdSPrevious = listIterator.previous();
            if (interfaceC2366391HdSPrevious instanceof InterfaceC2366351HdO) {
                ((ArrayList) this.LIZLLL).add(interfaceC2366391HdSPrevious);
                listIterator.remove();
            }
        }
    }

    public final void LIZ(Path.Op op) {
        Matrix matrixLIZLLL;
        Matrix matrixLIZLLL2;
        this.LIZIZ.reset();
        this.LIZ.reset();
        for (int size = ((ArrayList) this.LIZLLL).size() - 1; size >= 1; size--) {
            InterfaceC2366351HdO interfaceC2366351HdO = (InterfaceC2366351HdO) ((ArrayList) this.LIZLLL).get(size);
            if (interfaceC2366351HdO instanceof C2366521Hdf) {
                C2366521Hdf c2366521Hdf = (C2366521Hdf) interfaceC2366351HdO;
                List<InterfaceC2366351HdO> listLIZJ = c2366521Hdf.LIZJ();
                for (int size2 = listLIZJ.size() - 1; size2 >= 0; size2--) {
                    Path path = listLIZJ.get(size2).getPath();
                    C2366451HdY c2366451HdY = c2366521Hdf.LJII;
                    if (c2366451HdY != null) {
                        matrixLIZLLL2 = c2366451HdY.LIZLLL();
                    } else {
                        c2366521Hdf.LIZ.reset();
                        matrixLIZLLL2 = c2366521Hdf.LIZ;
                    }
                    path.transform(matrixLIZLLL2);
                    this.LIZIZ.addPath(path);
                }
            } else {
                this.LIZIZ.addPath(interfaceC2366351HdO.getPath());
            }
        }
        InterfaceC2366351HdO interfaceC2366351HdO2 = (InterfaceC2366351HdO) ((ArrayList) this.LIZLLL).get(0);
        if (interfaceC2366351HdO2 instanceof C2366521Hdf) {
            C2366521Hdf c2366521Hdf2 = (C2366521Hdf) interfaceC2366351HdO2;
            List<InterfaceC2366351HdO> listLIZJ2 = c2366521Hdf2.LIZJ();
            for (int i = 0; i < listLIZJ2.size(); i++) {
                Path path2 = listLIZJ2.get(i).getPath();
                C2366451HdY c2366451HdY2 = c2366521Hdf2.LJII;
                if (c2366451HdY2 != null) {
                    matrixLIZLLL = c2366451HdY2.LIZLLL();
                } else {
                    c2366521Hdf2.LIZ.reset();
                    matrixLIZLLL = c2366521Hdf2.LIZ;
                }
                path2.transform(matrixLIZLLL);
                this.LIZ.addPath(path2);
            }
        } else {
            this.LIZ.set(interfaceC2366351HdO2.getPath());
        }
        this.LIZJ.op(this.LIZ, this.LIZIZ, op);
    }

    @Override // X.InterfaceC2366391HdS
    public final void setContents(List<InterfaceC2366391HdS> list, List<InterfaceC2366391HdS> list2) {
        for (int i = 0; i < ((ArrayList) this.LIZLLL).size(); i++) {
            ((InterfaceC2366391HdS) ((ArrayList) this.LIZLLL).get(i)).setContents(list, list2);
        }
    }
}
