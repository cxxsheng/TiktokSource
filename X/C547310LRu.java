package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LRu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C547310LRu<T> extends AbstractC547270LRq<T> {
    public final T LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C547310LRu) && Intrinsics.areEqual(this.LIZ, ((C547310LRu) obj).LIZ);
    }

    public final int hashCode() {
        T t2 = this.LIZ;
        if (t2 == null) {
            return 0;
        }
        return t2.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Success(vo=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C547310LRu(T t2) {
        this.LIZ = t2;
    }
}
