package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yYS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1866210yYS {

    @SerializedName("title_refactor")
    public Boolean LIZ;

    @SerializedName("plus_refactor")
    public Boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1866210yYS)) {
            return false;
        }
        C1866210yYS c1866210yYS = (C1866210yYS) obj;
        return Intrinsics.areEqual(this.LIZ, c1866210yYS.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1866210yYS.LIZIZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.LIZIZ;
        return iHashCode + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RefactorOption(titleRefactor=");
        sb.append(this.LIZ);
        sb.append(", plusRefactor=");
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

    public C1866210yYS() {
        this(Boolean.FALSE, Boolean.FALSE);
    }

    public C1866210yYS(Boolean bool, Boolean bool2) {
        this.LIZ = bool;
        this.LIZIZ = bool2;
    }
}
