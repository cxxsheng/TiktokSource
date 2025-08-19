package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1C8L, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C8L {

    @SerializedName("url")
    public final String LIZ;

    @SerializedName("expires")
    public final Long LIZIZ;

    @SerializedName("reuse")
    public final Boolean LIZJ;

    @SerializedName("namespace")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1C8L)) {
            return false;
        }
        C1C8L c1c8l = (C1C8L) obj;
        return Intrinsics.areEqual(this.LIZ, c1c8l.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1c8l.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1c8l.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1c8l.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Params(url=");
        sb.append(this.LIZ);
        sb.append(", expires=");
        sb.append(this.LIZIZ);
        sb.append(", reuse=");
        sb.append(this.LIZJ);
        sb.append(", nameSpace=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final Boolean LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public C1C8L(String str, Long l, Boolean bool, String str2) {
        this.LIZ = str;
        this.LIZIZ = l;
        this.LIZJ = bool;
        this.LIZLLL = str2;
    }
}
