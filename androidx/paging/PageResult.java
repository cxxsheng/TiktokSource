package androidx.paging;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collections;
import java.util.List;

/* loaded from: classes42.dex */
public final class PageResult<T> {
    public static final PageResult LJ = new PageResult(Collections.emptyList(), 0);
    public static final PageResult LJFF = new PageResult(Collections.emptyList(), 0);
    public final List<T> LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Result ");
        sb.append(this.LIZIZ);
        sb.append(", ");
        sb.append(this.LIZ);
        sb.append(", ");
        sb.append(this.LIZJ);
        sb.append(", offset ");
        sb.append(this.LIZLLL);
        return StringBuilderCache.release(sb);
    }

    public PageResult(List<T> list, int i) {
        this.LIZ = list;
        this.LIZLLL = i;
    }

    public PageResult(List<T> list, int i, int i2, int i3) {
        this.LIZ = list;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
    }
}
