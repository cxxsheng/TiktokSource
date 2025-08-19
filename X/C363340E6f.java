package X;

import com.bytedance.android.ec.yata.common.biz.IYaTaInstance;
import com.bytedance.android.ec.yata.common.protocol.data.NodeData;

/* renamed from: X.0E6f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C363340E6f {
    public static final void LIZIZ(C363660E7l c363660E7l, C363390E6k c363390E6k) {
        String strLJIIJ;
        c363660E7l.LJIIJ(String.valueOf(c363390E6k.LIZLLL));
        IYaTaInstance iYaTaInstance = c363390E6k.LIZ;
        String str = c363390E6k.LIZJ;
        if (str == null) {
            str = "";
        }
        NodeData nodeDataLJIILJJIL = iYaTaInstance.LJIILJJIL(str);
        if (nodeDataLJIILJJIL != null) {
            strLJIIJ = nodeDataLJIILJJIL.LJIIJ();
        } else {
            strLJIIJ = null;
        }
        c363660E7l.LJII(strLJIIJ);
        c363660E7l.LJI(String.valueOf(c363390E6k.LIZJ));
        String strValueOf = String.valueOf(c363390E6k.LIZJ);
        c363660E7l.LJ = strValueOf;
        c363660E7l.LJIIIIZZ("raw_key", strValueOf);
        String str2 = c363390E6k.LJFF;
        c363660E7l.LJIIIIZZ("chain_start_source", str2);
        c363660E7l.LJIIIIZZ("trigger_start_source", str2);
        c363660E7l.LJIIIIZZ("event_input_build_tag", c363390E6k.LJI);
    }

    public static final C363660E7l LIZ(C363660E7l c363660E7l, C0E62 c0e62) {
        String strLJIIJ;
        String strLJIIJ2;
        if (c0e62 != null) {
            c363660E7l.LJIIJ(String.valueOf(c0e62.LJIJ()));
            C0E6Y c0e6yLJIJI = c0e62.LJIJI();
            String strLJIJJ = null;
            if (c0e6yLJIJI == null || (strLJIIJ = c0e6yLJIJI.LJIJ()) == null) {
                IYaTaInstance iYaTaInstanceLJIILIIL = c0e62.LJIILIIL();
                String strLJIJJ2 = c0e62.LJIJJ();
                if (strLJIJJ2 == null) {
                    strLJIJJ2 = "";
                }
                NodeData nodeDataLJIILJJIL = iYaTaInstanceLJIILIIL.LJIILJJIL(strLJIJJ2);
                if (nodeDataLJIILJJIL != null) {
                    strLJIIJ = nodeDataLJIILJJIL.LJIIJ();
                } else {
                    strLJIIJ = null;
                }
            }
            c363660E7l.LJII(strLJIIJ);
            C363060E5d c363060E5dLJJI = c0e62.LJJI();
            if (c363060E5dLJJI != null) {
                strLJIIJ2 = c363060E5dLJJI.LJIIJ();
            } else {
                strLJIIJ2 = null;
            }
            String strValueOf = String.valueOf(strLJIIJ2);
            c363660E7l.LIZJ = strValueOf;
            c363660E7l.LJIIIIZZ("event", strValueOf);
            C0E6Y c0e6yLJIJI2 = c0e62.LJIJI();
            if (c0e6yLJIJI2 != null) {
                strLJIJJ = c0e6yLJIJI2.LJIJJ();
            }
            c363660E7l.LJI(String.valueOf(strLJIJJ));
            String strValueOf2 = String.valueOf(c0e62.LJIJJ());
            c363660E7l.LJ = strValueOf2;
            c363660E7l.LJIIIIZZ("raw_key", strValueOf2);
            String strLJIIIZ = c0e62.LJIIIZ();
            c363660E7l.LJIIIIZZ("chain_start_source", strLJIIIZ);
            c363660E7l.LJIIIIZZ("trigger_start_source", strLJIIIZ);
            c363660E7l.LJIIIIZZ("event_input_build_tag", c0e62.LJIILL());
        }
        return c363660E7l;
    }
}
