package X;

import java.util.LinkedList;
import java.util.Queue;

/* renamed from: X.1APf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public abstract class AbstractC2183081APf<T> {
    public final int LIZ = 16;
    public final Queue<T> LIZIZ = new LinkedList();

    public abstract T LIZ();

    public abstract T LIZIZ(T t2);

    public final T LIZJ() {
        if (((LinkedList) this.LIZIZ).size() == 0) {
            return LIZ();
        }
        T t2 = (T) ((LinkedList) this.LIZIZ).poll();
        LIZIZ(t2);
        return t2;
    }
}
