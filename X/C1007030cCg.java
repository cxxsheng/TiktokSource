package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cCg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1007030cCg implements Comparable<C1007030cCg> {
    public final InterfaceC1007060cCj<?> a;
    public final long b;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyGuideWrapper(guide=");
        sb.append(this.a);
        sb.append(", enqueueTime=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // java.lang.Comparable
    public final int compareTo(C1007030cCg c1007030cCg) {
        C1007030cCg other = c1007030cCg;
        Intrinsics.checkNotNullParameter(other, "other");
        return this.a.compareTo(other.a);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1007030cCg)) {
            return false;
        }
        return Intrinsics.areEqual(this.a, ((C1007030cCg) obj).a);
    }

    public C1007030cCg(InterfaceC1007060cCj<?> guide, long j) {
        Intrinsics.checkNotNullParameter(guide, "guide");
        this.a = guide;
        this.b = j;
    }
}
