package X;

import Y.ARunnableS147S0000000_10;
import com.bytedance.bpea.basics.Cert;
import java.util.Iterator;

/* renamed from: X.1Ds0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2273491Ds0 {
    public final Cert LIZ;
    public final String[] LIZIZ;
    public String[] LIZJ = new String[0];
    public final InterfaceC2273531Ds4 LIZLLL;
    public final C0WW6 LJ;
    public final Runnable LJFF;
    public final Runnable LJI;

    public final void LIZ() {
        this.LJFF.run();
        C1982007ip c1982007ip = C1982107iq.LIZ;
        String[] strArr = this.LIZJ;
        c1982007ip.getClass();
        for (String str : strArr) {
            Iterator<InterfaceC2273521Ds3> it = c1982007ip.LIZ(str).iterator();
            while (it.hasNext()) {
                it.next().LIZ();
            }
        }
    }

    public final void LIZIZ() {
        this.LIZLLL.LIZ(this.LIZIZ);
        C1982007ip c1982007ip = C1982107iq.LIZ;
        String[] strArr = this.LIZJ;
        c1982007ip.getClass();
        for (String str : strArr) {
            Iterator<InterfaceC2273521Ds3> it = c1982007ip.LIZ(str).iterator();
            while (it.hasNext()) {
                it.next().onPermissionDenied();
            }
        }
    }

    public final void LIZJ(boolean z) {
        this.LIZLLL.LIZJ(this.LIZIZ);
        C1982007ip c1982007ip = C1982107iq.LIZ;
        String[] strArr = this.LIZIZ;
        c1982007ip.getClass();
        for (String str : strArr) {
            Iterator<InterfaceC2273521Ds3> it = c1982007ip.LIZ(str).iterator();
            while (it.hasNext()) {
                it.next().LIZJ();
            }
        }
        if (z) {
            this.LJI.run();
            C1982007ip c1982007ip2 = C1982107iq.LIZ;
            String[] strArr2 = this.LIZJ;
            c1982007ip2.getClass();
            for (String str2 : strArr2) {
                Iterator<InterfaceC2273521Ds3> it2 = c1982007ip2.LIZ(str2).iterator();
                while (it2.hasNext()) {
                    it2.next().LIZIZ();
                }
            }
        }
    }

    public C2273491Ds0(String[] strArr, ARunnableS147S0000000_10 aRunnableS147S0000000_10, InterfaceC2273531Ds4 interfaceC2273531Ds4, C828640WVv c828640WVv, ARunnableS147S0000000_10 aRunnableS147S0000000_102, C0WW6 c0ww6, Cert cert) {
        this.LIZIZ = strArr;
        this.LJFF = aRunnableS147S0000000_10;
        this.LJI = aRunnableS147S0000000_102;
        this.LIZLLL = interfaceC2273531Ds4;
        this.LJ = c0ww6;
        this.LIZ = cert;
    }
}
