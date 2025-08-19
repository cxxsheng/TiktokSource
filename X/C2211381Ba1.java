package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ba1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2211381Ba1 {
    public final String LIZ;
    public String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2211381Ba1)) {
            return false;
        }
        C2211381Ba1 c2211381Ba1 = (C2211381Ba1) obj;
        return Intrinsics.areEqual(this.LIZ, c2211381Ba1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2211381Ba1.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicChartListInfo(chartId=");
        sb.append(this.LIZ);
        sb.append(", version=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2211381Ba1(String chartId) {
        Intrinsics.checkNotNullParameter(chartId, "chartId");
        this.LIZ = chartId;
        this.LIZIZ = null;
    }
}
