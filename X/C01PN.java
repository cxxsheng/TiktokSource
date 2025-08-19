package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01PN, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01PN {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("type")
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01PN)) {
            return false;
        }
        C01PN c01pn = (C01PN) obj;
        return Intrinsics.areEqual(this.LIZ, c01pn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01pn.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ValueEntity(text=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C01PN() {
        this(null, null);
    }

    public C01PN(String str, Integer num) {
        this.LIZ = str;
        this.LIZIZ = num;
    }
}
