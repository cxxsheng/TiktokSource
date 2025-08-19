package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cbh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1022540cbh {
    public final C1022560cbj LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1022540cbh)) {
            return false;
        }
        C1022540cbh c1022540cbh = (C1022540cbh) obj;
        return Intrinsics.areEqual(this.LIZ, c1022540cbh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1022540cbh.LIZIZ);
    }

    public final int hashCode() {
        return (this.LIZ.LIZ * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("(count=");
        sb.append(this.LIZ);
        sb.append(", strategy='");
        sb.append(this.LIZIZ);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public C1022540cbh(C1022560cbj dotModel, String strategy) {
        Intrinsics.checkNotNullParameter(dotModel, "dotModel");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        this.LIZ = dotModel;
        this.LIZIZ = strategy;
    }
}
