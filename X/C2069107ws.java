package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07ws, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2069107ws {

    @SerializedName("intercept_nickname")
    public final Boolean LIZ;

    @SerializedName("intercept_avatar")
    public final Boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2069107ws)) {
            return false;
        }
        C2069107ws c2069107ws = (C2069107ws) obj;
        return Intrinsics.areEqual(this.LIZ, c2069107ws.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2069107ws.LIZIZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.LIZIZ;
        return iHashCode + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterpriseInterceptProfileModifyRule(interceptNickname=");
        sb.append(this.LIZ);
        sb.append(", interceptAvatar=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZ;
    }

    public C2069107ws() {
        this(Boolean.FALSE, Boolean.FALSE);
    }

    public C2069107ws(Boolean bool, Boolean bool2) {
        this.LIZ = bool;
        this.LIZIZ = bool2;
    }
}
