package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedList;

/* renamed from: X.0zCj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1891180zCj<I> {
    public C1891180zCj<I> LIZ;
    public final int LIZIZ;
    public final LinkedList<I> LIZJ;
    public C1891180zCj<I> LIZLLL;

    public C1891180zCj() {
        throw null;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkedEntry(key: ");
        sb.append(this.LIZIZ);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public C1891180zCj(int i, LinkedList linkedList) {
        this.LIZ = null;
        this.LIZIZ = i;
        this.LIZJ = linkedList;
        this.LIZLLL = null;
    }
}
