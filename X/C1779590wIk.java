package X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0wIk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1779590wIk {
    public final List<C1779580wIj> LIZ;
    public final int LIZIZ;
    public final boolean LIZJ = false;

    public final int hashCode() {
        return ((ArrayList) this.LIZ).hashCode() ^ Boolean.valueOf(this.LIZJ).hashCode();
    }

    public final String toString() {
        return "{ " + this.LIZ + " }";
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1779590wIk)) {
            return false;
        }
        C1779590wIk c1779590wIk = (C1779590wIk) obj;
        if (!((ArrayList) this.LIZ).equals(c1779590wIk.LIZ) || this.LIZJ != c1779590wIk.LIZJ) {
            return false;
        }
        return true;
    }

    public C1779590wIk(List list, int i) {
        this.LIZ = new ArrayList(list);
        this.LIZIZ = i;
    }
}
