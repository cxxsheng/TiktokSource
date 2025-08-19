package X;

import com.ss.android.ugc.aweme.power.powersave.PowerSavingMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.13LZ, reason: invalid class name */
/* loaded from: classes36.dex */
public class C13LZ {
    public int LIZ;
    public String LIZIZ;
    public Object LIZJ;
    public boolean LIZLLL;
    public int LJ;
    public List<C20036313La> LJFF;

    public final String toString() {
        StringBuilder sb = new StringBuilder("Item{id=");
        sb.append(this.LIZ);
        sb.append(",name=");
        sb.append(this.LIZIZ);
        if (this.LIZLLL) {
            sb.append(", conditionFlag=");
            sb.append(this.LJ);
            sb.append(", conditionList=");
            sb.append(this.LJFF);
            sb.append("}");
        } else {
            sb.append(",args=");
            sb.append(this.LIZJ);
            sb.append("}");
        }
        return sb.toString();
    }

    public final Object LIZ() {
        Object obj;
        Float f;
        Integer num;
        Integer num2;
        Integer num3;
        if (!this.LIZLLL) {
            return this.LIZJ;
        }
        List<C20036313La> list = this.LJFF;
        Object obj2 = null;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                C20036313La c20036313La = (C20036313La) it.next();
                Integer num4 = c20036313La.LIZJ;
                if (num4 != null && num4.intValue() != 0) {
                    if ((c20036313La.LIZJ.intValue() & 1) > 0 && c20036313La.LIZLLL != null && c20036313La.LJ != null) {
                        C1757560vjD.LIZ().getClass();
                        int i = C20037313Lk.LIZ().LIZ;
                        if (i < c20036313La.LIZLLL.intValue() || i > c20036313La.LJ.intValue()) {
                        }
                    }
                    boolean z = true;
                    if ((c20036313La.LIZJ.intValue() & 2) > 0 && c20036313La.LJFF != null && c20036313La.LJI != null) {
                        C1757560vjD.LIZ().getClass();
                        int i2 = C20037313Lk.LIZ().LIZIZ;
                        if (i2 >= c20036313La.LJFF.intValue() && i2 <= c20036313La.LJI.intValue()) {
                            z = true;
                        }
                    }
                    if (z) {
                        if ((c20036313La.LIZJ.intValue() & 4) > 0 && (num3 = c20036313La.LJII) != null && num3.intValue() != -1) {
                            C1757560vjD.LIZ().getClass();
                            boolean z2 = C20037313Lk.LIZ().LIZJ;
                            if ((c20036313La.LJII.intValue() != 0 || z2) && (c20036313La.LJII.intValue() != 1 || !z2)) {
                            }
                        }
                        if ((c20036313La.LIZJ.intValue() & 8) > 0 && (num2 = c20036313La.LJIIIIZZ) != null && num2.intValue() != -1) {
                            C1757560vjD.LIZ().getClass();
                            boolean z3 = PowerSavingMode.LIZ().LJIIIZ;
                            if ((c20036313La.LJIIIIZZ.intValue() != 0 || z3) && (c20036313La.LJIIIIZZ.intValue() != 1 || !z3)) {
                            }
                        }
                        if ((c20036313La.LIZJ.intValue() & 16) > 0 && (num = c20036313La.LJIIIZ) != null && num.intValue() != -1) {
                            C1757560vjD.LIZ().getClass();
                            boolean z4 = PowerSavingMode.LIZ().LJIIJ;
                            if ((c20036313La.LJIIIZ.intValue() != 0 || z4) && (c20036313La.LJIIIZ.intValue() != 1 || !z4)) {
                            }
                        }
                        if ((c20036313La.LIZJ.intValue() & 32) > 0 && (f = c20036313La.LJIIJ) != null && f.floatValue() != -1.0f) {
                            Float f2 = C20014313Co.LIZ().LIZ.get(c20036313La.LJIIJJI);
                            if (f2 == null || f2.floatValue() > c20036313La.LJIIJ.floatValue()) {
                            }
                        }
                        obj = c20036313La.LIZIZ;
                        if (obj == null) {
                        }
                    }
                } else {
                    obj = c20036313La.LIZIZ;
                    if (obj == null && obj != obj2) {
                        obj2 = obj;
                    }
                }
            }
        }
        return obj2;
    }
}
