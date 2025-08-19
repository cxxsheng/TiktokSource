package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BQi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2208851BQi {

    @SerializedName("can_recycle")
    public Boolean LIZ;

    @SerializedName("is_in_black_list")
    public Boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2208851BQi)) {
            return false;
        }
        C2208851BQi c2208851BQi = (C2208851BQi) obj;
        return Intrinsics.areEqual(this.LIZ, c2208851BQi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2208851BQi.LIZIZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.LIZIZ;
        return iHashCode + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SideBarStatus(canRecycle=");
        sb.append(this.LIZ);
        sb.append(", isInBlackList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2208851BQi() {
        this(null, null);
    }

    public final void LIZ(Boolean bool) {
        this.LIZ = bool;
    }

    public final void LIZIZ(Boolean bool) {
        this.LIZIZ = bool;
    }

    public C2208851BQi(Boolean bool, Boolean bool2) {
        this.LIZ = bool;
        this.LIZIZ = bool2;
    }
}
