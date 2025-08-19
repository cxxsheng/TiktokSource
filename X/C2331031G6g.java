package X;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.1G6g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2331031G6g {
    public String LIZ;
    public Set<C2331051G6i> LIZIZ;

    public final String LIZ() {
        if (this.LIZ == null) {
            this.LIZ = "";
        }
        return this.LIZ;
    }

    public final Set<C2331051G6i> LIZIZ() {
        if (this.LIZIZ == null) {
            this.LIZIZ = new HashSet();
        }
        return this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("hostAppVersion=");
        sb.append(LIZ());
        sb.append("\n");
        Iterator<C2331051G6i> it = LIZIZ().iterator();
        while (it.hasNext()) {
            sb.append(it.next().toString());
            sb.append("\n");
        }
        return sb.toString();
    }
}
