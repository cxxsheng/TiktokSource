package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0Yb3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C881340Yb3<E> {
    public final List<E> LIZ = new ArrayList();
    public boolean LIZIZ = false;
    public List<E> LIZJ = new ArrayList();

    public final synchronized List<E> LIZ() {
        if (this.LIZIZ) {
            this.LIZJ = new ArrayList(((ArrayList) this.LIZ).size());
            Iterator<E> it = ((ArrayList) this.LIZ).iterator();
            while (it.hasNext()) {
                this.LIZJ.add(it.next());
            }
            this.LIZIZ = false;
        }
        return this.LIZJ;
    }
}
