package X;

import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.protocol.Strategy;
import com.bytedance.android.ec.yata.store.core.YataStoreData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0xbe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1829750xbe {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(YaTaInstance yaTaInstance, YataStoreData yataStoreData, List list, List list2, boolean z) {
        if (!yaTaInstance.LJIILJJIL.LIZIZ || !yaTaInstance.LJIIZILJ || C1829760xbf.LIZ(yaTaInstance.LJI())) {
            return false;
        }
        if (z) {
            return true;
        }
        Strategy strategy = yataStoreData.LIZJ;
        String str = yataStoreData.LJ;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InterfaceC1829780xbh interfaceC1829780xbh = (InterfaceC1829780xbh) it.next();
            String strLJIJJ = interfaceC1829780xbh.LIZJ().LJIJJ();
            arrayList.add(strLJIJJ);
            C0E5Z c0e5zLJIILJJIL = interfaceC1829780xbh.LIZJ().LJIILJJIL();
            if (c0e5zLJIILJJIL != null && c0e5zLJIILJJIL.LJIILL(yaTaInstance, strategy, str)) {
                arrayList2.add(strLJIJJ);
            }
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            InterfaceC1829780xbh interfaceC1829780xbh2 = (InterfaceC1829780xbh) it2.next();
            String strLJIJJ2 = interfaceC1829780xbh2.LIZJ().LJIJJ();
            arrayList3.add(strLJIJJ2);
            C0E5Z c0e5zLJIILJJIL2 = interfaceC1829780xbh2.LIZJ().LJIILJJIL();
            if (c0e5zLJIILJJIL2 != null && c0e5zLJIILJJIL2.LJIIL(yaTaInstance, strategy, str)) {
                arrayList4.add(strLJIJJ2);
            }
            if (arrayList.contains(strLJIJJ2) && c0e5zLJIILJJIL2 != null && c0e5zLJIILJJIL2.LJIILIIL(yaTaInstance, strategy, str)) {
                arrayList5.add(strLJIJJ2);
            }
        }
        Iterator it3 = arrayList4.iterator();
        while (true) {
            if (it3.hasNext()) {
                if (!arrayList.contains(it3.next())) {
                    break;
                }
            } else {
                Iterator it4 = arrayList2.iterator();
                while (it4.hasNext()) {
                    if (!arrayList3.contains(it4.next())) {
                        return true;
                    }
                }
                if (!(!arrayList5.isEmpty())) {
                    return false;
                }
            }
        }
        return true;
    }
}
