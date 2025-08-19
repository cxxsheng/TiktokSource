package X;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.13eW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20103313eW implements InterfaceC20104713ek {
    public InterfaceC20076613aD LIZJ;
    public int LIZ = -1;
    public final List<InterfaceC20076613aD> LIZIZ = Collections.synchronizedList(new ArrayList());
    public boolean LIZLLL = false;

    public final boolean LIZIZ(String str) {
        InterfaceC20076613aD interfaceC20076613aD = this.LIZJ;
        if (interfaceC20076613aD == null) {
            return false;
        }
        if (!TextUtils.equals(str, interfaceC20076613aD.getKey()) && !LIZJ(str, this.LIZJ.LJIIIIZZ()) && !LIZJ(str, this.LIZJ.LJI())) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ(String str, List list) {
        if (list == null) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(((InterfaceC20079613ah) it.next()).getKey(), str)) {
                return true;
            }
        }
        return false;
    }

    public final List LIZ(int i, int i2) {
        ArrayList arrayList = new ArrayList();
        if (this.LIZ != -1 && this.LIZIZ.size() != 0) {
            int iMax = Math.max(0, this.LIZ - i);
            int iMax2 = Math.max(this.LIZ, 0);
            int iMin = Math.min(this.LIZ + 1, this.LIZIZ.size());
            int iMin2 = Math.min(this.LIZ + i2 + 1, this.LIZIZ.size());
            if (i2 != 0) {
                if (i != 0) {
                    arrayList.addAll(this.LIZIZ.subList(iMax, iMax2));
                    arrayList.addAll(this.LIZIZ.subList(iMin, iMin2));
                    return arrayList;
                }
            } else if (i != 0) {
                if (i2 == 0) {
                    return this.LIZIZ.subList(iMax, iMax2);
                }
            }
            return this.LIZIZ.subList(iMin, iMin2);
        }
        return arrayList;
    }
}
