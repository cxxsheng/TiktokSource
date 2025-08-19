package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;

/* renamed from: X.138W, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C138W {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Map<String, Float> LIZLLL;
    public final long LJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{");
        sb.append(this.LIZ);
        sb.append(", ");
        sb.append(this.LIZJ);
        sb.append(", ");
        sb.append(this.LIZLLL);
        sb.append(", ");
        sb.append(this.LJ);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    public C138W(Map<String, Float> map) {
        this.LIZLLL = map;
        String strLIZ = C200027138c.LIZ(map);
        this.LIZIZ = strLIZ;
        this.LIZJ = C200027138c.LIZJ(strLIZ);
        this.LIZ = C200027138c.LIZIZ(strLIZ);
        this.LJ = System.currentTimeMillis() / 1000;
    }
}
