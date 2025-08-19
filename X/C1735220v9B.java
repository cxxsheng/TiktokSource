package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v9B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1735220v9B {
    public final List<C1734760v8R> LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1735220v9B)) {
            return false;
        }
        C1735220v9B c1735220v9B = (C1735220v9B) obj;
        return Intrinsics.areEqual(this.LIZ, c1735220v9B.LIZ) && this.LIZIZ == c1735220v9B.LIZIZ && this.LIZJ == c1735220v9B.LIZJ;
    }

    public final int hashCode() {
        List<C1734760v8R> list = this.LIZ;
        return ((((list == null ? 0 : list.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DataChangeEvent(data=");
        sb.append(this.LIZ);
        sb.append(", loadMore=");
        sb.append(this.LIZIZ);
        sb.append(", hasMore=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1735220v9B(List<C1734760v8R> list, boolean z, boolean z2) {
        this.LIZ = list;
        this.LIZIZ = z;
        this.LIZJ = z2;
    }
}
