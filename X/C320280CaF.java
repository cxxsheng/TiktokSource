package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CaF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320280CaF {

    @SerializedName("code")
    public final Integer LIZ;

    @SerializedName("msg")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C320280CaF)) {
            return false;
        }
        C320280CaF c320280CaF = (C320280CaF) obj;
        return Intrinsics.areEqual(this.LIZ, c320280CaF.LIZ) && Intrinsics.areEqual(this.LIZIZ, c320280CaF.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GrouponProtocolError(code=");
        sb.append(this.LIZ);
        sb.append(", message=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C320280CaF() {
        this(null, null);
    }

    public C320280CaF(Integer num, String str) {
        this.LIZ = num;
        this.LIZIZ = str;
    }
}
