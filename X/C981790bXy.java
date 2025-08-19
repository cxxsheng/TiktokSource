package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bXy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C981790bXy {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C981790bXy)) {
            return false;
        }
        C981790bXy c981790bXy = (C981790bXy) obj;
        return Intrinsics.areEqual(this.LIZ, c981790bXy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c981790bXy.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyC2WatchFeedCountFinishEvent(source=");
        sb.append(this.LIZ);
        sb.append(", triggerIndex=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C981790bXy(String source, String str) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = source;
        this.LIZIZ = str;
    }
}
