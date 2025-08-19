package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11id, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19619211id {

    @SerializedName("anti_hijack_content")
    public final String LIZ;

    @SerializedName("anti_hijack_image")
    public final String LIZIZ;

    @SerializedName("download_extra")
    public final String LIZJ;

    @SerializedName("has_group_task")
    public final Boolean LIZLLL;

    @SerializedName("id")
    public final String LJ;

    @SerializedName("name")
    public final String LJFF;

    @SerializedName("is_download_support")
    public final Boolean LJI;

    @SerializedName("package_size_switch")
    public final Boolean LJII;

    @SerializedName("support_platforms")
    public final Long LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19619211id)) {
            return false;
        }
        C19619211id c19619211id = (C19619211id) obj;
        return Intrinsics.areEqual(this.LIZ, c19619211id.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19619211id.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19619211id.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19619211id.LIZLLL) && Intrinsics.areEqual(this.LJ, c19619211id.LJ) && Intrinsics.areEqual(this.LJFF, c19619211id.LJFF) && Intrinsics.areEqual(this.LJI, c19619211id.LJI) && Intrinsics.areEqual(this.LJII, c19619211id.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c19619211id.LJIIIIZZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LJII;
        int iHashCode8 = (iHashCode7 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Long l = this.LJIIIIZZ;
        return iHashCode8 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RelativeBigGameDownloadInfo(antiHijackContent=");
        sb.append(this.LIZ);
        sb.append(", antiHijackImage=");
        sb.append(this.LIZIZ);
        sb.append(", downloadExtra=");
        sb.append(this.LIZJ);
        sb.append(", hasGroupTask=");
        sb.append(this.LIZLLL);
        sb.append(", id=");
        sb.append(this.LJ);
        sb.append(", name=");
        sb.append(this.LJFF);
        sb.append(", isDownloadSupport=");
        sb.append(this.LJI);
        sb.append(", packageSizeSwitch=");
        sb.append(this.LJII);
        sb.append(", supportPlatform=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final Boolean LIZIZ() {
        return this.LIZLLL;
    }

    public final Boolean LIZJ() {
        return this.LJII;
    }

    public final Long LIZLLL() {
        return this.LJIIIIZZ;
    }

    public C19619211id() {
        this("", "", "", null, "", "", null, null, 0L);
    }

    public C19619211id(String str, String str2, String str3, Boolean bool, String str4, String str5, Boolean bool2, Boolean bool3, Long l) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = bool;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = bool2;
        this.LJII = bool3;
        this.LJIIIIZZ = l;
    }
}
