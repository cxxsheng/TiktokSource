package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CYS, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CYS {

    @SerializedName("$t")
    public final String LIZ;

    @SerializedName("n")
    public final String LIZIZ;

    @SerializedName("d")
    public final Object LIZJ;

    @SerializedName("p")
    public final Object LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CYS)) {
            return false;
        }
        C0CYS c0cys = (C0CYS) obj;
        return Intrinsics.areEqual(this.LIZ, c0cys.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0cys.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0cys.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0cys.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Object obj = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.LIZLLL;
        return iHashCode3 + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Expression(id=");
        sb.append(this.LIZ);
        sb.append(", name=");
        sb.append(this.LIZIZ);
        sb.append(", defaultValue=");
        sb.append(this.LIZJ);
        sb.append(", param=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final Object LIZJ() {
        return this.LIZLLL;
    }

    public C0CYS() {
        this(null, null, null, null);
    }

    public C0CYS(String str, String str2, Object obj, Object obj2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = obj;
        this.LIZLLL = obj2;
    }
}
