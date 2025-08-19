package X;

import java.util.Iterator;
import java.util.List;

/* renamed from: X.0rjQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1603930rjQ {
    public static boolean LIZ;
    public static final C1603940rjR LIZIZ = new C1603940rjR(true, 62);
    public static final C1603940rjR LIZJ = new C1603940rjR(false, 62);

    public static void LIZ(List list, C1603940rjR c1603940rjR) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1604070rje c1604070rje = (C1604070rje) it.next();
            if (c1604070rje.LIZIZ() != null) {
                if (c1604070rje.LIZLLL() != null && c1604070rje.LIZLLL().longValue() > 0) {
                    c1603940rjR.LIZIZ.put(c1604070rje.LIZIZ(), c1604070rje.LIZLLL());
                }
                if (c1604070rje.LIZJ() != null && c1604070rje.LIZJ().longValue() > 0) {
                    c1603940rjR.LIZJ.put(c1604070rje.LIZIZ(), c1604070rje.LIZJ());
                }
                if (c1604070rje.LIZ() != null) {
                    c1603940rjR.LIZLLL.put(c1604070rje.LIZIZ(), c1604070rje.LIZ());
                }
                if (c1604070rje.LJ() != null) {
                    for (C1604130rjk c1604130rjk : c1604070rje.LJ()) {
                        if (c1604130rjk.LIZIZ() != null) {
                            if (c1604130rjk.LIZJ() != null && c1604130rjk.LIZJ().longValue() > 0) {
                                c1603940rjR.LJ.put(c1604130rjk.LIZIZ(), c1604130rjk.LIZJ());
                            }
                            if (c1604130rjk.LIZ() != null) {
                                c1603940rjR.LJFF.put(c1604130rjk.LIZIZ(), c1604130rjk.LIZ());
                            }
                        }
                    }
                }
            }
        }
    }
}
