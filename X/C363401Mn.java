package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Mn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C363401Mn {

    @SerializedName("ConvNextReportTimestamp")
    public final Long LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C363401Mn) && Intrinsics.areEqual(this.LIZ, ((C363401Mn) obj).LIZ);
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
        sb.append("ConsecutiveChatResponseBody(convNextReportTimestamp=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZ;
    }

    public C363401Mn() {
        this(null);
    }

    public C363401Mn(Long l) {
        this.LIZ = l;
    }
}
