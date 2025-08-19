package X;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0Mso, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C586590Mso {
    public final CopyOnWriteArrayList<InterfaceC586980MtR> LIZ = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<InterfaceC586990MtS> LIZIZ = new CopyOnWriteArrayList<>();

    public final void LIZ(boolean z) {
        Iterator<InterfaceC586980MtR> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LJ(z);
        }
    }
}
