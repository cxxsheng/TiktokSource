package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11if, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19619411if {

    @SerializedName("package_size_switch")
    public final Boolean LIZ;

    @SerializedName("support_platforms")
    public final Long LIZIZ;

    @SerializedName("unsupported_download_btn_text")
    public final String LIZJ;

    @SerializedName("map_id")
    public final String LIZLLL;

    @SerializedName("map_name")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19619411if)) {
            return false;
        }
        C19619411if c19619411if = (C19619411if) obj;
        return Intrinsics.areEqual(this.LIZ, c19619411if.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19619411if.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19619411if.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19619411if.LIZLLL) && Intrinsics.areEqual(this.LJ, c19619411if.LJ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameDownloadInfo(packageSizeSwitch=");
        sb.append(this.LIZ);
        sb.append(", supportPlatform=");
        sb.append(this.LIZIZ);
        sb.append(", unsupportedDownloadButtonText=");
        sb.append(this.LIZJ);
        sb.append(", mapId=");
        sb.append(this.LIZLLL);
        sb.append(", mapName=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public final Long LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C19619411if() {
        this(null, 0L, null, "", "");
    }

    public C19619411if(Boolean bool, Long l, String str, String str2, String str3) {
        this.LIZ = bool;
        this.LIZIZ = l;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
    }
}
