package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ucc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C780390Ucc {

    @SerializedName("duration")
    public Long LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C780390Ucc) && Intrinsics.areEqual(this.LIZ, ((C780390Ucc) obj).LIZ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        if (l == null) {
            return 0;
        }
        return l.hashCode();
    }

    public final Long LIZ() {
        return this.LIZ;
    }

    public C780390Ucc() {
        this(null);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CountDownData(duration=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C780390Ucc(Long l) {
        this.LIZ = l;
    }
}
