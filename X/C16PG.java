package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16PG, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16PG {

    @SerializedName("enableJato")
    public final Boolean LIZ;

    @SerializedName("enableBlockGC")
    public final Boolean LIZIZ;

    @SerializedName("enableCloseClassVerify")
    public final Boolean LIZJ;

    @SerializedName("duration")
    public final Boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16PG)) {
            return false;
        }
        C16PG c16pg = (C16PG) obj;
        return Intrinsics.areEqual(this.LIZ, c16pg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c16pg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c16pg.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c16pg.LIZLLL);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.LIZLLL;
        return iHashCode3 + (bool4 != null ? bool4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Jato(enableJato=");
        sb.append(this.LIZ);
        sb.append(", enableBlockGC=");
        sb.append(this.LIZIZ);
        sb.append(", enableCloseClassVerify=");
        sb.append(this.LIZJ);
        sb.append(", duration=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZJ;
    }

    public final Boolean LIZJ() {
        return this.LIZ;
    }

    public C16PG() {
        this(null, null, null, null);
    }

    public C16PG(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4) {
        this.LIZ = bool;
        this.LIZIZ = bool2;
        this.LIZJ = bool3;
        this.LIZLLL = bool4;
    }
}
