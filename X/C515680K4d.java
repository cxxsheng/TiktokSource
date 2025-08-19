package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0K4d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C515680K4d {

    @SerializedName("topic_id")
    public final String LIZ;

    @SerializedName("delete_time")
    public final Long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C515680K4d)) {
            return false;
        }
        C515680K4d c515680K4d = (C515680K4d) obj;
        return Intrinsics.areEqual(this.LIZ, c515680K4d.LIZ) && Intrinsics.areEqual(this.LIZIZ, c515680K4d.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.LIZIZ;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TopicDelRecord(topicId=");
        sb.append(this.LIZ);
        sb.append(", deleteTime=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C515680K4d() {
        this(null, null);
    }

    public C515680K4d(String str, Long l) {
        this.LIZ = str;
        this.LIZIZ = l;
    }
}
