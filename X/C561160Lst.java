package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lst, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C561160Lst {

    @SerializedName("invitor")
    public final C561170Lsu LIZ;

    @SerializedName("source_type")
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C561160Lst)) {
            return false;
        }
        C561160Lst c561160Lst = (C561160Lst) obj;
        return Intrinsics.areEqual(this.LIZ, c561160Lst.LIZ) && Intrinsics.areEqual(this.LIZIZ, c561160Lst.LIZIZ);
    }

    public final int hashCode() {
        C561170Lsu c561170Lsu = this.LIZ;
        int iHashCode = (c561170Lsu == null ? 0 : c561170Lsu.hashCode()) * 31;
        Integer num = this.LIZIZ;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InvitationInfo(invitor=");
        sb.append(this.LIZ);
        sb.append(", sourceType=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C561170Lsu LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public C561160Lst(C561170Lsu c561170Lsu, Integer num) {
        this.LIZ = c561170Lsu;
        this.LIZIZ = num;
    }
}
