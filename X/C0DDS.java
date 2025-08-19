package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DDS, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DDS {

    @SerializedName("prefix")
    public final String LIZ;

    @SerializedName("suffix")
    public final String LIZIZ;

    @SerializedName("min_price")
    public final Long LIZJ;

    @SerializedName("max_price")
    public final Long LIZLLL;

    @SerializedName("text_ui")
    public final C338980DAn LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0DDS)) {
            return false;
        }
        C0DDS c0dds = (C0DDS) obj;
        return Intrinsics.areEqual(this.LIZ, c0dds.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0dds.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0dds.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0dds.LIZLLL) && Intrinsics.areEqual(this.LJ, c0dds.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        C338980DAn c338980DAn = this.LJ;
        return iHashCode4 + (c338980DAn != null ? c338980DAn.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Price(prefix=");
        sb.append(this.LIZ);
        sb.append(", suffix=");
        sb.append(this.LIZIZ);
        sb.append(", minPrice=");
        sb.append(this.LIZJ);
        sb.append(", maxPrice=");
        sb.append(this.LIZLLL);
        sb.append(", textUI=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C0DDS() {
        this(null, null, null, null, null);
    }

    public C0DDS(String str, String str2, Long l, Long l2, C338980DAn c338980DAn) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = l;
        this.LIZLLL = l2;
        this.LJ = c338980DAn;
    }
}
