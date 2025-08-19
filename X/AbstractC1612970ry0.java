package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ry0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1612970ry0 implements InterfaceC1613910rzW {
    public final List<InterfaceC1612980ry1> a = new ArrayList();

    @Override // X.InterfaceC1613910rzW
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC1613910rzW
    public final int LIZ() {
        return ((ArrayList) this.a).size();
    }

    public final void LJFF() {
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            InterfaceC1612980ry1 interfaceC1612980ry1 = (InterfaceC1612980ry1) it.next();
            it.remove();
            if (interfaceC1612980ry1 != null) {
                interfaceC1612980ry1.LIZ();
            }
        }
    }

    @Override // X.InterfaceC1613910rzW
    public final boolean LIZIZ(InterfaceC1612980ry1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        List<InterfaceC1612980ry1> list = this.a;
        boolean z = false;
        if (list == null) {
            return false;
        }
        Iterator it = ((ArrayList) list).iterator();
        while (true) {
            if (it.hasNext()) {
                if (Intrinsics.areEqual(it.next(), callback)) {
                    z = true;
                    break;
                }
            } else {
                ((ArrayList) this.a).add(callback);
                break;
            }
        }
        return !z;
    }

    @Override // X.InterfaceC1613910rzW
    public final boolean LIZJ(InterfaceC1612980ry1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Iterator it = ((ArrayList) this.a).iterator();
        if (it.hasNext() && Intrinsics.areEqual(it.next(), callback)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1613910rzW
    public final boolean LJ(InterfaceC1612980ry1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        List<InterfaceC1612980ry1> list = this.a;
        if (list == null || ((ArrayList) list).isEmpty()) {
            return false;
        }
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next(), callback)) {
                it.remove();
                return true;
            }
        }
        return false;
    }
}
