package X;

import com.bytedance.android.xrtc.host.context.XQContextImpl;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0xJm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1818670xJm {
    public static final List<InterfaceC1818850xK4> LIZ = new CopyOnWriteArrayList();
    public static boolean LIZIZ = true;

    static {
        XQContextImpl.LJIIIIZZ().LJII(new InterfaceC1827230xXa() { // from class: X.0xJv
            @Override // X.InterfaceC1827230xXa
            public final void onAppEnterBackground() {
                C1818670xJm.LIZIZ(true);
            }

            @Override // X.InterfaceC1827230xXa
            public final void onAppEnterForeground() {
                C1818670xJm.LIZIZ(false);
            }
        });
    }

    public static void LIZ(InterfaceC1818850xK4 interfaceC1818850xK4) {
        if (interfaceC1818850xK4 != null) {
            ((CopyOnWriteArrayList) LIZ).add(interfaceC1818850xK4);
        }
    }

    public static void LIZJ(InterfaceC1818850xK4 interfaceC1818850xK4) {
        if (interfaceC1818850xK4 != null) {
            ((CopyOnWriteArrayList) LIZ).remove(interfaceC1818850xK4);
        }
    }

    public static void LIZIZ(boolean z) {
        LIZIZ = !z;
        Iterator it = ((CopyOnWriteArrayList) LIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC1818850xK4) it.next()).onAppBackgroundSwitch(z);
        }
    }
}
