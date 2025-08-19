package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Wq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C389701Wq {

    @SerializedName("interval")
    public Long LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C389701Wq) && Intrinsics.areEqual(this.LIZ, ((C389701Wq) obj).LIZ);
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
        sb.append("DetailRequestConfig(bubbleRequestInterval=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZ;
    }

    public C389701Wq() {
        this(5L);
    }

    public C389701Wq(Long l) {
        this.LIZ = l;
    }
}
