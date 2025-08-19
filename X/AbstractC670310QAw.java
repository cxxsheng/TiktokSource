package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0QAw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC670310QAw {
    public final Object LIZ;
    public C0QB9 LIZIZ;
    public boolean LIZJ;

    public abstract void LIZ();

    public AbstractC670310QAw() {
        this(null);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{type:");
        sb.append(getClass());
        sb.append(",working:");
        sb.append(this.LIZJ);
        sb.append(",token:");
        sb.append(this.LIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public AbstractC670310QAw(Object obj) {
        this.LIZ = obj;
        this.LIZJ = true;
    }
}
