package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G1h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C413020G1h {

    @SerializedName("message_id")
    public final Long LIZ;

    @SerializedName("msg_type")
    public final Long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C413020G1h)) {
            return false;
        }
        C413020G1h c413020G1h = (C413020G1h) obj;
        return Intrinsics.areEqual(this.LIZ, c413020G1h.LIZ) && Intrinsics.areEqual(this.LIZIZ, c413020G1h.LIZIZ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        return iHashCode + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIUserRetryMessageInfo(messageId=");
        sb.append(this.LIZ);
        sb.append(", msgType=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C413020G1h() {
        this(null, null);
    }

    public C413020G1h(Long l, Long l2) {
        this.LIZ = l;
        this.LIZIZ = l2;
    }
}
