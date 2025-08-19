package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Xg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public abstract class AbstractC21596919Xg implements Comparable<AbstractC21596919Xg> {
    public final int a;
    public final int b;

    public final int LIZIZ() {
        return this.a;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(getClass().getSimpleName());
        sb.append("]: value = ");
        sb.append(this.a);
        sb.append(", priority = ");
        sb.append(this.b);
        return StringBuilderCache.release(sb);
    }

    @Override // java.lang.Comparable
    public final int compareTo(AbstractC21596919Xg abstractC21596919Xg) {
        AbstractC21596919Xg other = abstractC21596919Xg;
        Intrinsics.checkNotNullParameter(other, "other");
        return Intrinsics.compare(this.b, other.b);
    }

    public AbstractC21596919Xg(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
