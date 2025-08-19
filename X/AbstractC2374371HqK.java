package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1HqK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public abstract class AbstractC2374371HqK extends AbstractC2374541Hqb {
    public int a = -1;

    public final int LJFF() {
        int i = this.a;
        if (i >= 0) {
            return i;
        }
        throw new RuntimeException("index not yet set");
    }

    public final String LJI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(Integer.toHexString(this.a));
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public final void LJII(int i) {
        if (this.a == -1) {
            this.a = i;
            return;
        }
        throw new RuntimeException("index already set");
    }
}
