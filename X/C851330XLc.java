package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XLc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C851330XLc<T, E> {
    public final T LIZ;
    public final List<E> LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;

    public C851330XLc() {
        this(null, false, false, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C851330XLc)) {
            return false;
        }
        C851330XLc c851330XLc = (C851330XLc) obj;
        return Intrinsics.areEqual(this.LIZ, c851330XLc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c851330XLc.LIZIZ) && this.LIZJ == c851330XLc.LIZJ && this.LIZLLL == c851330XLc.LIZLLL;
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

    public C851330XLc(List list, boolean z, boolean z2, int i) {
        list = (i & 2) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list;
        z = (i & 4) != 0 ? false : z;
        z2 = (i & 8) != 0 ? false : z2;
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZ = null;
        this.LIZIZ = list;
        this.LIZJ = z;
        this.LIZLLL = z2;
    }
}
