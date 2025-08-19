package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fzH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1152480fzH {

    @SerializedName("type")
    public final String LIZ;

    @SerializedName("value")
    public final String LIZIZ;

    @SerializedName("created_time")
    public final Long LIZJ;

    @SerializedName("last_access_time")
    public final Long LIZLLL;

    @SerializedName("last_modified_time")
    public final Long LJ;

    @SerializedName("expired_time")
    public final Long LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1152480fzH)) {
            return false;
        }
        C1152480fzH c1152480fzH = (C1152480fzH) obj;
        return Intrinsics.areEqual(this.LIZ, c1152480fzH.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1152480fzH.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1152480fzH.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1152480fzH.LIZLLL) && Intrinsics.areEqual(this.LJ, c1152480fzH.LJ) && Intrinsics.areEqual(this.LJFF, c1152480fzH.LJFF);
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
        Long l3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.LJFF;
        return iHashCode5 + (l4 != null ? l4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserDomainStorageValue(type=");
        sb.append(this.LIZ);
        sb.append(", value=");
        sb.append(this.LIZIZ);
        sb.append(", created_name=");
        sb.append(this.LIZJ);
        sb.append(", lastAccessTime=");
        sb.append(this.LIZLLL);
        sb.append(", lastModifiedTime=");
        sb.append(this.LJ);
        sb.append(", expiredTime=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZJ;
    }

    public final Long LIZIZ() {
        return this.LJFF;
    }

    public final Long LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public C1152480fzH() {
        this(null, null, null, null, null, null);
    }

    public C1152480fzH(String str, String str2, Long l, Long l2, Long l3, Long l4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = l;
        this.LIZLLL = l2;
        this.LJ = l3;
        this.LJFF = l4;
    }
}
