package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.13lX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20146813lX {
    public final String LIZ;
    public final String LIZIZ;
    public final List<C20146213lR> LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final long LJFF;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HttpRequest{url='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", method='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", headers=");
        sb.append(this.LIZJ);
        sb.append(", connectTimeout=");
        sb.append(this.LIZLLL);
        sb.append(", readTimeout=");
        sb.append(this.LJ);
        sb.append(", writeTimeout=");
        sb.append(this.LJFF);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C20146813lX(C20147313lc c20147313lc) {
        this.LIZ = c20147313lc.LIZ;
        this.LIZIZ = c20147313lc.LIZIZ;
        this.LIZJ = c20147313lc.LIZJ;
        this.LIZLLL = c20147313lc.LIZLLL;
        this.LJ = c20147313lc.LJ;
        this.LJFF = c20147313lc.LJFF;
    }

    public final String LIZ(String str) {
        Iterator it = ((ArrayList) this.LIZJ).iterator();
        while (it.hasNext()) {
            C20146213lR c20146213lR = (C20146213lR) it.next();
            if (c20146213lR.LIZ.equalsIgnoreCase(str)) {
                return c20146213lR.LIZIZ;
            }
        }
        return null;
    }
}
