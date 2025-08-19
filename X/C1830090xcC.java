package X;

import Y.ARunnableS43S1200000_40;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListUpdateCallback;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0xcC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1830090xcC<T> {
    public final ListUpdateCallback LIZ;
    public final DiffUtil.ItemCallback<T> LIZIZ;
    public List<T> LIZLLL;
    public final List<InterfaceC1830080xcB<T>> LIZJ = new CopyOnWriteArrayList();
    public List<T> LJ = Collections.emptyList();

    public C1830090xcC(C20061113Uo c20061113Uo, C13TC c13tc) {
        this.LIZ = c13tc;
        this.LIZIZ = c20061113Uo;
    }

    public final void LIZ(List list, ARunnableS43S1200000_40 aRunnableS43S1200000_40) {
        Iterator it = ((CopyOnWriteArrayList) this.LIZJ).iterator();
        while (it.hasNext()) {
            ((InterfaceC1830080xcB) it.next()).LIZ(list, this.LJ);
        }
        aRunnableS43S1200000_40.run();
    }
}
