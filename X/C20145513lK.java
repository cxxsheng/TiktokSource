package X;

import java.util.ArrayDeque;
import java.util.List;
import java.util.NoSuchElementException;

/* renamed from: X.13lK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20145513lK {
    public final List<String> LIZ;
    public final ArrayDeque<C20145413lJ> LIZIZ;
    public final ArrayDeque<C20145413lJ> LIZJ;

    public final boolean LIZ() {
        if (this.LIZIZ.isEmpty() && this.LIZJ.isEmpty()) {
            return false;
        }
        return true;
    }

    public final C20145413lJ LIZIZ() {
        if (!this.LIZIZ.isEmpty()) {
            return this.LIZIZ.removeFirst();
        }
        if (!this.LIZJ.isEmpty()) {
            return this.LIZJ.removeFirst();
        }
        throw new NoSuchElementException();
    }

    public C20145513lK(List<String> list) {
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            this.LIZ = list;
            this.LIZIZ = new ArrayDeque<>(size);
            this.LIZJ = new ArrayDeque<>(size);
            for (String str : list) {
                if (C20146313lS.LJIIIZ(str)) {
                    this.LIZIZ.add(new C20145413lJ(this, str));
                }
            }
            return;
        }
        throw new IllegalArgumentException("urls is empty");
    }
}
