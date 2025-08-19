package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rLU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1589090rLU implements InterfaceC1586940rI1 {
    public final C1592980rRl LIZ;
    public final C1586990rI6 LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1589090rLU)) {
            return false;
        }
        C1589090rLU c1589090rLU = (C1589090rLU) obj;
        return Intrinsics.areEqual(this.LIZ, c1589090rLU.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1589090rLU.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C1586990rI6 c1586990rI6 = this.LIZIZ;
        return iHashCode + (c1586990rI6 == null ? 0 : c1586990rI6.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreRendDataV2(rendResult=");
        sb.append(this.LIZ);
        sb.append(", rendExtraInfo=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1589090rLU(C1592980rRl rendResult, C1586990rI6 c1586990rI6) {
        Intrinsics.checkNotNullParameter(rendResult, "rendResult");
        this.LIZ = rendResult;
        this.LIZIZ = c1586990rI6;
    }
}
