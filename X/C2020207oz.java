package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07oz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2020207oz {
    public final Integer LIZ;
    public final boolean LIZIZ = true;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2020207oz)) {
            return false;
        }
        C2020207oz c2020207oz = (C2020207oz) obj;
        return Intrinsics.areEqual(this.LIZ, c2020207oz.LIZ) && this.LIZIZ == c2020207oz.LIZIZ;
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        return ((num == null ? 0 : num.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SwitchTrackStyle(style=");
        sb.append(this.LIZ);
        sb.append(", shouldRecordStyle=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2020207oz(Integer num) {
        this.LIZ = num;
    }
}
