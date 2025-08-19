package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01ec, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C427101ec {

    @SerializedName("server_time")
    public final Long LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C427101ec) && Intrinsics.areEqual(this.LIZ, ((C427101ec) obj).LIZ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        if (l == null) {
            return 0;
        }
        return l.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PeriodInfo(serverTime=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C427101ec() {
        this(null);
    }

    public C427101ec(Long l) {
        this.LIZ = l;
    }
}
