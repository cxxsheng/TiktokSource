package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MHH, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MHH {

    @SerializedName("template_title")
    public final String LIZ;

    @SerializedName("template_id")
    public final String LIZIZ;

    @SerializedName("template_type")
    public final String LIZJ;

    @SerializedName("template_max_count")
    public final String LIZLLL;

    @SerializedName("template_cover_url")
    public final String LJ;

    @SerializedName("template_extra")
    public final Map<String, String> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0MHH)) {
            return false;
        }
        C0MHH c0mhh = (C0MHH) obj;
        return Intrinsics.areEqual(this.LIZ, c0mhh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0mhh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0mhh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0mhh.LIZLLL) && Intrinsics.areEqual(this.LJ, c0mhh.LJ) && Intrinsics.areEqual(this.LJFF, c0mhh.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Map<String, String> map = this.LJFF;
        return iHashCode5 + (map != null ? map.hashCode() : 0);
    }

    public final Map<String, String> LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public final String LJFF() {
        return this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("templateTitle=");
        sb.append(this.LIZ);
        sb.append(", templateId=");
        sb.append(this.LIZIZ);
        sb.append(", templateType=");
        sb.append(this.LIZJ);
        sb.append(", templateMaxCount=");
        sb.append(this.LIZLLL);
        sb.append(", templateCoverUrl=");
        sb.append(this.LJ);
        return StringBuilderCache.release(sb);
    }

    public C0MHH(String str, String str2, String str3, String str4, String str5, Map<String, String> map) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = map;
    }
}
