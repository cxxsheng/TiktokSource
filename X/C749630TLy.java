package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.port.in.publish.IMetadataCacheManager$AIGCInfo;
import com.ss.android.ugc.aweme.port.in.publish.IMetadataCacheManager$TemplateInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TLy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C749630TLy {

    @SerializedName("product")
    public String LIZ;

    @SerializedName("prop_list")
    public String LIZIZ;

    @SerializedName("aigc_info")
    public IMetadataCacheManager$AIGCInfo LIZJ;

    @SerializedName("template")
    public IMetadataCacheManager$TemplateInfo LIZLLL;

    @SerializedName("metadata")
    public String LJ;

    @SerializedName("edit_info")
    public long LJFF;

    @SerializedName("ai_generated_music")
    public String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C749630TLy)) {
            return false;
        }
        C749630TLy c749630TLy = (C749630TLy) obj;
        return Intrinsics.areEqual(this.LIZ, c749630TLy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c749630TLy.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c749630TLy.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c749630TLy.LIZLLL) && Intrinsics.areEqual(this.LJ, c749630TLy.LJ) && this.LJFF == c749630TLy.LJFF && Intrinsics.areEqual(this.LJI, c749630TLy.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        IMetadataCacheManager$AIGCInfo iMetadataCacheManager$AIGCInfo = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (iMetadataCacheManager$AIGCInfo == null ? 0 : iMetadataCacheManager$AIGCInfo.hashCode())) * 31;
        IMetadataCacheManager$TemplateInfo iMetadataCacheManager$TemplateInfo = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (iMetadataCacheManager$TemplateInfo == null ? 0 : iMetadataCacheManager$TemplateInfo.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode5 = str3 == null ? 0 : str3.hashCode();
        long j = this.LJFF;
        int i = (((iHashCode4 + iHashCode5) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str4 = this.LJI;
        return i + (str4 != null ? str4.hashCode() : 0);
    }

    public final String LIZ() {
        return this.LJI;
    }

    public final IMetadataCacheManager$AIGCInfo LIZIZ() {
        return this.LIZJ;
    }

    public final long LIZJ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final IMetadataCacheManager$TemplateInfo LJFF() {
        return this.LIZLLL;
    }

    public C749630TLy() {
        this(null, null, null, null, null, 0L, null);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prop_list=");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public C749630TLy(String str, String str2, IMetadataCacheManager$AIGCInfo iMetadataCacheManager$AIGCInfo, IMetadataCacheManager$TemplateInfo iMetadataCacheManager$TemplateInfo, String str3, long j, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = iMetadataCacheManager$AIGCInfo;
        this.LIZLLL = iMetadataCacheManager$TemplateInfo;
        this.LJ = str3;
        this.LJFF = j;
        this.LJI = str4;
    }
}
