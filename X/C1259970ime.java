package X;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0ime, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1259970ime implements InterfaceC1259980imf {
    public final CopyOnWriteArrayList<InterfaceC1259980imf> LIZ = new CopyOnWriteArrayList<>();

    @Override // X.InterfaceC1259980imf
    public final boolean LIZ() {
        Iterator<InterfaceC1259980imf> it = this.LIZ.iterator();
        while (it.hasNext()) {
            if (!it.next().LIZ()) {
                return false;
            }
        }
        return true;
    }
}
