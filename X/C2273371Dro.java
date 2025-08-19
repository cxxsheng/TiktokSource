package X;

import com.bytedance.bpea.basics.Cert;
import java.util.Iterator;

/* renamed from: X.1Dro, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2273371Dro {
    public final Cert LIZ;
    public final String[] LIZIZ;
    public String[] LIZJ = new String[0];
    public final InterfaceC1774330wAG LIZLLL;
    public final InterfaceC2273451Drw LJ;
    public final C0WW4 LJFF;
    public final Runnable LJI;
    public final Runnable LJII;

    public final void LIZ() {
        this.LJI.run();
        C1982207ir c1982207ir = C1982307is.LIZ;
        String[] strArr = this.LIZJ;
        c1982207ir.getClass();
        for (String str : strArr) {
            Iterator<InterfaceC2273431Dru> it = c1982207ir.LIZ(str).iterator();
            while (it.hasNext()) {
                it.next().LIZ();
            }
        }
    }

    public final void LIZIZ() {
        InterfaceC2273451Drw interfaceC2273451Drw = this.LJ;
        if (interfaceC2273451Drw != null) {
            interfaceC2273451Drw.LIZ();
        }
        C1982207ir c1982207ir = C1982307is.LIZ;
        String[] strArr = this.LIZJ;
        c1982207ir.getClass();
        for (String str : strArr) {
            Iterator<InterfaceC2273431Dru> it = c1982207ir.LIZ(str).iterator();
            while (it.hasNext()) {
                it.next().LIZLLL();
            }
        }
    }

    public final void LIZJ() {
        this.LIZLLL.LIZ(this.LIZIZ);
        C1982207ir c1982207ir = C1982307is.LIZ;
        String[] strArr = this.LIZJ;
        c1982207ir.getClass();
        for (String str : strArr) {
            Iterator<InterfaceC2273431Dru> it = c1982207ir.LIZ(str).iterator();
            while (it.hasNext()) {
                it.next().onPermissionDenied();
            }
        }
    }

    public final void LIZLLL(boolean z) {
        this.LIZLLL.LIZJ(this.LIZIZ);
        C1982207ir c1982207ir = C1982307is.LIZ;
        String[] strArr = this.LIZIZ;
        c1982207ir.getClass();
        for (String str : strArr) {
            Iterator<InterfaceC2273431Dru> it = c1982207ir.LIZ(str).iterator();
            while (it.hasNext()) {
                it.next().LIZJ();
            }
        }
        if (z) {
            this.LJII.run();
            C1982207ir c1982207ir2 = C1982307is.LIZ;
            String[] strArr2 = this.LIZJ;
            c1982207ir2.getClass();
            for (String str2 : strArr2) {
                Iterator<InterfaceC2273431Dru> it2 = c1982207ir2.LIZ(str2).iterator();
                while (it2.hasNext()) {
                    it2.next().LIZIZ();
                }
            }
        }
    }

    public C2273371Dro(String[] strArr, Runnable runnable, InterfaceC1774330wAG interfaceC1774330wAG, InterfaceC2273451Drw interfaceC2273451Drw, C0WW2 c0ww2, Runnable runnable2, C0WW4 c0ww4, Cert cert) {
        this.LIZIZ = strArr;
        this.LJI = runnable;
        this.LJII = runnable2;
        this.LIZLLL = interfaceC1774330wAG;
        this.LJ = interfaceC2273451Drw;
        this.LJFF = c0ww4;
        this.LIZ = cert;
    }
}
