package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.039D, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C039D {

    @SerializedName("enable_tabs")
    public final Set<String> LIZ;

    @SerializedName("max_waiting_time")
    public final Long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C039D)) {
            return false;
        }
        C039D c039d = (C039D) obj;
        return Intrinsics.areEqual(this.LIZ, c039d.LIZ) && Intrinsics.areEqual(this.LIZIZ, c039d.LIZIZ);
    }

    public final int hashCode() {
        Set<String> set = this.LIZ;
        int iHashCode = (set == null ? 0 : set.hashCode()) * 31;
        Long l = this.LIZIZ;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BubbleBarrierConfig(enableTabs=");
        sb.append(this.LIZ);
        sb.append(", maxWaitingTime=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Set<String> LIZ() {
        return this.LIZ;
    }

    public final Long LIZIZ() {
        return this.LIZIZ;
    }

    public C039D() {
        this(null, null);
    }

    public C039D(Set<String> set, Long l) {
        this.LIZ = set;
        this.LIZIZ = l;
    }
}
