package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kiz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C529540Kiz {

    @SerializedName("topic_update_time")
    public final Long LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C529540Kiz) && Intrinsics.areEqual(this.LIZ, ((C529540Kiz) obj).LIZ);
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
        sb.append("ContextData(topicUpdateTime=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C529540Kiz() {
        this(null);
    }

    public C529540Kiz(Long l) {
        this.LIZ = l;
    }
}
