package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XLP, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XLP<T, E> {
    public final T LIZ;
    public final List<E> LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;

    public C0XLP() {
        this(null, null, false, false, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0XLP)) {
            return false;
        }
        C0XLP c0xlp = (C0XLP) obj;
        return Intrinsics.areEqual(this.LIZ, c0xlp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0xlp.LIZIZ) && this.LIZJ == c0xlp.LIZJ && this.LIZLLL == c0xlp.LIZLLL;
    }

    public final int hashCode() {
        T t2 = this.LIZ;
        return ((((((t2 == null ? 0 : t2.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Response(body=");
        sb.append(this.LIZ);
        sb.append(", list=");
        sb.append(this.LIZIZ);
        sb.append(", hasMore=");
        sb.append(this.LIZJ);
        sb.append(", isRefresh=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0XLP(Object obj, List list, boolean z, boolean z2, int i) {
        obj = (i & 1) != 0 ? (T) null : obj;
        list = (i & 2) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list;
        z = (i & 4) != 0 ? false : z;
        z2 = (i & 8) != 0 ? false : z2;
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZ = (T) obj;
        this.LIZIZ = list;
        this.LIZJ = z;
        this.LIZLLL = z2;
    }
}
