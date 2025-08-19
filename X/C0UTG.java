package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UTG, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UTG {

    @SerializedName("need_additional_req")
    public final Boolean LIZ;

    @SerializedName("additional_req_interval")
    public final Long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UTG)) {
            return false;
        }
        C0UTG c0utg = (C0UTG) obj;
        return Intrinsics.areEqual(this.LIZ, c0utg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0utg.LIZIZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Long l = this.LIZIZ;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(needAdditionalReq=");
        sb.append(this.LIZ);
        sb.append(", additionalReqInterval=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZ;
    }

    public C0UTG(Boolean bool, Long l) {
        this.LIZ = bool;
        this.LIZIZ = l;
    }
}
