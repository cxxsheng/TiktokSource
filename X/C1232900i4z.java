package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0i4z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1232900i4z {
    public List<Runnable> LIZ;
    public boolean LIZIZ;

    public final void LIZ() {
        if (LIZJ()) {
            return;
        }
        ((ArrayList) this.LIZ).clear();
    }

    public final boolean LIZJ() {
        List<Runnable> list = this.LIZ;
        if (list != null && !((ArrayList) list).isEmpty()) {
            return false;
        }
        return true;
    }

    public final void LIZIZ() {
        if (this.LIZIZ || LIZJ()) {
            return;
        }
        this.LIZIZ = true;
        Iterator it = new ArrayList(this.LIZ).iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        ((ArrayList) this.LIZ).clear();
        this.LIZIZ = false;
    }
}
