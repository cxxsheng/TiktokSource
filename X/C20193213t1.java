package X;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.13t1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20193213t1 {
    public static void LIZIZ(InterfaceC20193113t0 interfaceC20193113t0) {
        Iterator<T> it = interfaceC20193113t0.LIZ().iterator();
        while (it.hasNext()) {
            ((InterfaceC20193313t2) it.next()).onShow();
        }
    }

    public static boolean LIZ(InterfaceC20193113t0 interfaceC20193113t0) {
        List<InterfaceC20193313t2> listLIZ = interfaceC20193113t0.LIZ();
        if (!(listLIZ instanceof Collection) || !listLIZ.isEmpty()) {
            Iterator<T> it = listLIZ.iterator();
            while (it.hasNext()) {
                if (!((InterfaceC20193313t2) it.next()).canShow()) {
                    return true;
                }
            }
        }
        return false;
    }
}
