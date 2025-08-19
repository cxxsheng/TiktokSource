package X;

import X.AbstractC1267890izQ;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0izO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1267870izO<T extends AbstractC1267890izQ<?>> {
    public volatile C1267870izO<T> LIZ;
    public final List<C1267870izO<T>> LIZIZ = new CopyOnWriteArrayList();
    public volatile T LIZJ;

    public C1267870izO(T t2) {
        this.LIZJ = t2;
    }

    public final C1267870izO<T> LIZ(String str) {
        if (str != null) {
            Iterator it = ((CopyOnWriteArrayList) this.LIZIZ).iterator();
            while (it.hasNext()) {
                C1267870izO<T> c1267870izO = (C1267870izO) it.next();
                if (str.equals(c1267870izO.LIZJ.LIZIZ)) {
                    return c1267870izO;
                }
            }
            return null;
        }
        return null;
    }

    public final C1267870izO<T> LIZIZ(String str) {
        if (str != null) {
            Iterator it = ((CopyOnWriteArrayList) this.LIZIZ).iterator();
            while (it.hasNext()) {
                C1267870izO<T> c1267870izO = (C1267870izO) it.next();
                if (str.equals(c1267870izO.LIZJ.LIZIZ)) {
                    ((CopyOnWriteArrayList) this.LIZIZ).remove(c1267870izO);
                    return c1267870izO;
                }
            }
            return null;
        }
        return null;
    }
}
