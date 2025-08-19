package X;

import androidx.collection.RenamedLongSparseArray;

/* renamed from: X.0Edp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public class C373460Edp {
    public final C392820FLp<C373450Edo> LIZ = new C392820FLp<>(new C373450Edo[16]);

    public final void LIZJ() {
        int i = 0;
        while (true) {
            C392820FLp<C373450Edo> c392820FLp = this.LIZ;
            if (i < c392820FLp.c) {
                C373450Edo c373450Edo = c392820FLp.a[i];
                if (!c373450Edo.LIZIZ.f1548m) {
                    c392820FLp.LJIIL(i);
                    c373450Edo.LIZLLL();
                } else {
                    i++;
                    c373450Edo.LIZJ();
                }
            } else {
                return;
            }
        }
    }

    public void LIZIZ(C373500Edt c373500Edt) {
        for (int i = this.LIZ.c - 1; -1 < i; i--) {
            C392820FLp<C373450Edo> c392820FLp = this.LIZ;
            if (c392820FLp.a[i].LIZJ.LIZ == 0) {
                c392820FLp.LJIIL(i);
            }
        }
    }

    public boolean LIZ(RenamedLongSparseArray<C373240EdT> renamedLongSparseArray, InterfaceC372210Ebo interfaceC372210Ebo, C373500Edt c373500Edt, boolean z) {
        C392820FLp<C373450Edo> c392820FLp = this.LIZ;
        int i = c392820FLp.c;
        boolean z2 = false;
        if (i > 0) {
            C373450Edo[] c373450EdoArr = c392820FLp.a;
            int i2 = 0;
            z2 = false;
            do {
                if (!c373450EdoArr[i2].LIZ(renamedLongSparseArray, interfaceC372210Ebo, c373500Edt, z) && !z2) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                i2++;
            } while (i2 < i);
        }
        return z2;
    }
}
