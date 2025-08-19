package X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0wJV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1780060wJV {
    public final C1780050wJU LIZ;
    public final List<C1780070wJW> LIZIZ;

    public C1780060wJV(C1780050wJU c1780050wJU) {
        this.LIZ = c1780050wJU;
        ArrayList arrayList = new ArrayList();
        this.LIZIZ = arrayList;
        arrayList.add(new C1780070wJW(c1780050wJU, new int[]{1}));
    }

    public final void LIZ(int[] iArr, int i) {
        if (i != 0) {
            int length = iArr.length - i;
            if (length > 0) {
                if (i >= ((ArrayList) this.LIZIZ).size()) {
                    ArrayList arrayList = (ArrayList) this.LIZIZ;
                    C1780070wJW c1780070wJWLJFF = (C1780070wJW) arrayList.get(arrayList.size() - 1);
                    for (int size = ((ArrayList) this.LIZIZ).size(); size <= i; size++) {
                        C1780050wJU c1780050wJU = this.LIZ;
                        c1780070wJWLJFF = c1780070wJWLJFF.LJFF(new C1780070wJW(c1780050wJU, new int[]{1, c1780050wJU.LIZ[(size - 1) + c1780050wJU.LJI]}));
                        ((ArrayList) this.LIZIZ).add(c1780070wJWLJFF);
                    }
                }
                C1780070wJW c1780070wJW = (C1780070wJW) ((ArrayList) this.LIZIZ).get(i);
                int[] iArr2 = new int[length];
                System.arraycopy(iArr, 0, iArr2, 0, length);
                C1780070wJW c1780070wJWLJI = new C1780070wJW(this.LIZ, iArr2).LJI(i, 1);
                if (c1780070wJWLJI.LIZ.equals(c1780070wJW.LIZ)) {
                    if (!c1780070wJW.LIZLLL()) {
                        C1780070wJW c1780070wJWLIZ = c1780070wJWLJI.LIZ.LIZJ;
                        int iLIZIZ = c1780070wJWLJI.LIZ.LIZIZ(c1780070wJW.LIZJ(c1780070wJW.LIZIZ.length - 1));
                        C1780070wJW c1780070wJWLIZ2 = c1780070wJWLJI;
                        while (c1780070wJWLIZ2.LIZIZ.length - 1 >= c1780070wJW.LIZIZ.length - 1 && !c1780070wJWLIZ2.LIZLLL()) {
                            int[] iArr3 = c1780070wJWLIZ2.LIZIZ;
                            int length2 = (iArr3.length - 1) - (c1780070wJW.LIZIZ.length - 1);
                            int iLIZJ = c1780070wJWLJI.LIZ.LIZJ(c1780070wJWLIZ2.LIZJ(iArr3.length - 1), iLIZIZ);
                            C1780070wJW c1780070wJWLJI2 = c1780070wJW.LJI(length2, iLIZJ);
                            c1780070wJWLIZ = c1780070wJWLIZ.LIZ(c1780070wJWLJI.LIZ.LIZ(length2, iLIZJ));
                            c1780070wJWLIZ2 = c1780070wJWLIZ2.LIZ(c1780070wJWLJI2);
                        }
                        int[] iArr4 = c1780070wJWLIZ2.LIZIZ;
                        int length3 = i - iArr4.length;
                        for (int i2 = 0; i2 < length3; i2++) {
                            iArr[length + i2] = 0;
                        }
                        System.arraycopy(iArr4, 0, iArr, length + length3, iArr4.length);
                        return;
                    }
                    throw new IllegalArgumentException("Divide by 0");
                }
                throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
            }
            throw new IllegalArgumentException("No data bytes provided");
        }
        throw new IllegalArgumentException("No error correction bytes");
    }
}
