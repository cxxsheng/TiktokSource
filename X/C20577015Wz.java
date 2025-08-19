package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.poi.player.entity.PoiMediaStyle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Wz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20577015Wz {

    @SerializedName("style")
    public final int LIZ;

    @SerializedName("media_id")
    public final String LIZIZ;

    @SerializedName("author_id")
    public final String LIZJ;

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public final C0D6A LIZLLL;

    @SerializedName("album")
    public final C1919030zve LJ;

    @SerializedName("create_source")
    public final String LJFF;

    @SerializedName("update_source")
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20577015Wz)) {
            return false;
        }
        C20577015Wz c20577015Wz = (C20577015Wz) obj;
        return this.LIZ == c20577015Wz.LIZ && Intrinsics.areEqual(this.LIZIZ, c20577015Wz.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20577015Wz.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20577015Wz.LIZLLL) && Intrinsics.areEqual(this.LJ, c20577015Wz.LJ) && Intrinsics.areEqual(this.LJFF, c20577015Wz.LJFF) && Intrinsics.areEqual(this.LJI, c20577015Wz.LJI);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        C0D6A c0d6a = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (c0d6a == null ? 0 : c0d6a.hashCode())) * 31;
        C1919030zve c1919030zve = this.LJ;
        int iHashCode4 = (iHashCode3 + (c1919030zve == null ? 0 : c1919030zve.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJI;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiMedia(style=");
        sb.append(this.LIZ);
        sb.append(", mediaId=");
        sb.append(this.LIZIZ);
        sb.append(", authorId=");
        sb.append(this.LIZJ);
        sb.append(", video=");
        sb.append(this.LIZLLL);
        sb.append(", album=");
        sb.append(this.LJ);
        sb.append(", createSource=");
        sb.append(this.LJFF);
        sb.append(", updateSource=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1919030zve LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public final String LJFF() {
        return this.LJI;
    }

    public final C0D6A LJI() {
        return this.LIZLLL;
    }

    public C20577015Wz() {
        this(PoiMediaStyle.POI_MEDIA_STYLE_VIDEO.getStyle(), null, null, null, null, null, null);
    }

    public C20577015Wz(int i, String str, String str2, C0D6A c0d6a, C1919030zve c1919030zve, String str3, String str4) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = c0d6a;
        this.LJ = c1919030zve;
        this.LJFF = str3;
        this.LJI = str4;
    }
}
