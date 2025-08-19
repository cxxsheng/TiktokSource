package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ut6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C790610Ut6 {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C790610Ut6)) {
            return false;
        }
        C790610Ut6 c790610Ut6 = (C790610Ut6) obj;
        return Intrinsics.areEqual(this.LIZ, c790610Ut6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c790610Ut6.LIZIZ);
    }

    public final int hashCode() {
        return (this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TimeoutDetectObj(seriesName='");
        sb.append(this.LIZ);
        sb.append("', businessId='");
        sb.append(this.LIZIZ);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public C790610Ut6(String seriesName, String businessId) {
        Intrinsics.checkNotNullParameter(seriesName, "seriesName");
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        this.LIZ = seriesName;
        this.LIZIZ = businessId;
    }
}
