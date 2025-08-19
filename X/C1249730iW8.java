package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iW8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1249730iW8 {

    @SerializedName("scheme_rule")
    public final C1249750iWA LIZ;

    @SerializedName("host_rule")
    public final C1249750iWA LIZIZ;

    @SerializedName("path_rule")
    public final C1249750iWA LIZJ;

    @SerializedName("query_rule")
    public final List<C1249760iWB> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1249730iW8)) {
            return false;
        }
        C1249730iW8 c1249730iW8 = (C1249730iW8) obj;
        return Intrinsics.areEqual(this.LIZ, c1249730iW8.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1249730iW8.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1249730iW8.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1249730iW8.LIZLLL);
    }

    public final int hashCode() {
        C1249750iWA c1249750iWA = this.LIZ;
        int iHashCode = (c1249750iWA == null ? 0 : c1249750iWA.hashCode()) * 31;
        C1249750iWA c1249750iWA2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1249750iWA2 == null ? 0 : c1249750iWA2.hashCode())) * 31;
        C1249750iWA c1249750iWA3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1249750iWA3 == null ? 0 : c1249750iWA3.hashCode())) * 31;
        List<C1249760iWB> list = this.LIZLLL;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UriRule(schemeRule=");
        sb.append(this.LIZ);
        sb.append(", hostRule=");
        sb.append(this.LIZIZ);
        sb.append(", pathRule=");
        sb.append(this.LIZJ);
        sb.append(", queryRule=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1249750iWA LIZ() {
        return this.LIZIZ;
    }

    public final C1249750iWA LIZIZ() {
        return this.LIZJ;
    }

    public final List<C1249760iWB> LIZJ() {
        return this.LIZLLL;
    }

    public final C1249750iWA LIZLLL() {
        return this.LIZ;
    }

    public C1249730iW8() {
        this(null, null, null, null);
    }

    public C1249730iW8(C1249750iWA c1249750iWA, C1249750iWA c1249750iWA2, C1249750iWA c1249750iWA3, List<C1249760iWB> list) {
        this.LIZ = c1249750iWA;
        this.LIZIZ = c1249750iWA2;
        this.LIZJ = c1249750iWA3;
        this.LIZLLL = list;
    }
}
