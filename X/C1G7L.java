package X;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.1G7L, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G7L {
    public String LIZ;
    public Set<C1G7C> LIZIZ;

    public final String LIZ() {
        if (this.LIZ == null) {
            this.LIZ = "";
        }
        return this.LIZ;
    }

    public final Set<C1G7C> LIZIZ() {
        if (this.LIZIZ == null) {
            this.LIZIZ = new HashSet();
        }
        return this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("hostAppVersion=");
        sb.append(LIZ());
        sb.append("\n");
        Iterator<C1G7C> it = LIZIZ().iterator();
        while (it.hasNext()) {
            sb.append(it.next().toString());
            sb.append("\n");
        }
        return sb.toString();
    }
}
