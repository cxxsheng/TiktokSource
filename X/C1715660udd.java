package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0udd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1715660udd {
    public final C1716740ufN LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1715660udd)) {
            return false;
        }
        C1715660udd c1715660udd = (C1715660udd) obj;
        return Intrinsics.areEqual(this.LIZ, c1715660udd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1715660udd.LIZIZ);
    }

    public final int hashCode() {
        C1716740ufN c1716740ufN = this.LIZ;
        return ((c1716740ufN == null ? 0 : c1716740ufN.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DraftCache(result=");
        sb.append(this.LIZ);
        sb.append(", draftContnet=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1715660udd(C1716740ufN c1716740ufN, String draftContnet) {
        Intrinsics.checkNotNullParameter(draftContnet, "draftContnet");
        this.LIZ = c1716740ufN;
        this.LIZIZ = draftContnet;
    }
}
