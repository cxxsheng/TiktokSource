package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07w2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2063907w2 {

    @SerializedName("uid_has_next")
    public final Boolean LIZ;

    @SerializedName("chat_has_next")
    public final Boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2063907w2)) {
            return false;
        }
        C2063907w2 c2063907w2 = (C2063907w2) obj;
        return Intrinsics.areEqual(this.LIZ, c2063907w2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2063907w2.LIZIZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.LIZIZ;
        return iHashCode + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NormalTaskRespExtra(uidHasNext=");
        sb.append(this.LIZ);
        sb.append(", chatHasNext=");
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

    public C2063907w2() {
        this(Boolean.FALSE, Boolean.FALSE);
    }

    public C2063907w2(Boolean bool, Boolean bool2) {
        this.LIZ = bool;
        this.LIZIZ = bool2;
    }
}
