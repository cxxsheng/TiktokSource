package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bAO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967170bAO {

    @SerializedName("message_id")
    public final Long LIZ;

    @SerializedName("awe_type")
    public final Integer LIZIZ;

    @SerializedName("msg_type")
    public final Long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C967170bAO)) {
            return false;
        }
        C967170bAO c967170bAO = (C967170bAO) obj;
        return Intrinsics.areEqual(this.LIZ, c967170bAO.LIZ) && Intrinsics.areEqual(this.LIZIZ, c967170bAO.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c967170bAO.LIZJ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Long l2 = this.LIZJ;
        return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIRetryMessageInfo(messageId=");
        sb.append(this.LIZ);
        sb.append(", aweType=");
        sb.append(this.LIZIZ);
        sb.append(", msgType=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C967170bAO() {
        this(null, null, null);
    }

    public C967170bAO(Long l, Integer num, Long l2) {
        this.LIZ = l;
        this.LIZIZ = num;
        this.LIZJ = l2;
    }
}
