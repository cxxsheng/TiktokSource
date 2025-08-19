package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: X.0GBZ, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GBZ {
    public long LIZIZ;
    public long LIZJ;
    public String LIZ = "";
    public final Set<Integer> LIZLLL = new LinkedHashSet();
    public final Set<Integer> LJ = new LinkedHashSet();

    public final int LIZIZ() {
        return this.LIZLLL.size() - this.LJ.size();
    }

    public final boolean LIZJ() {
        if (this.LIZLLL.size() <= 0 && this.LIZIZ <= 0) {
            return false;
        }
        return true;
    }

    public final String LIZ() {
        if (this.LIZIZ == 0) {
            return "null";
        }
        if (LIZIZ() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZIZ);
            sb.append("(keep)");
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.LIZIZ);
        sb2.append('(');
        sb2.append(this.LIZIZ - (System.currentTimeMillis() - this.LIZJ));
        sb2.append(')');
        return StringBuilderCache.release(sb2);
    }

    public final boolean LIZLLL(int i) {
        if (this.LJ.contains(Integer.valueOf(i)) || this.LIZLLL.contains(Integer.valueOf(i))) {
            return true;
        }
        return false;
    }
}
