package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FF3, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FF3 {

    @SerializedName("msg_id")
    public final Long LIZ;

    @SerializedName("conv_id")
    public final Long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0FF3)) {
            return false;
        }
        C0FF3 c0ff3 = (C0FF3) obj;
        return Intrinsics.areEqual(this.LIZ, c0ff3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0ff3.LIZIZ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        return iHashCode + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MsgConvIdPair(msgId=");
        sb.append(this.LIZ);
        sb.append(", convShortId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0FF3() {
        this(0L, 0L);
    }

    public C0FF3(Long l, Long l2) {
        this.LIZ = l;
        this.LIZIZ = l2;
    }
}
