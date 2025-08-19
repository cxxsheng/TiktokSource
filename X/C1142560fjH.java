package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fjH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1142560fjH {

    @SerializedName("icon")
    public final String LIZ;

    @SerializedName("schema")
    public final String LIZIZ;

    @SerializedName("btn_text")
    public final String LIZJ;

    @SerializedName("duration")
    public final long LIZLLL;

    @SerializedName("activity_name")
    public final String LJ;

    @SerializedName("position")
    public final String LJFF;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LJI;

    @SerializedName("title_config")
    public final Map<String, C01Q1> LJII;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String LJIIIIZZ;

    @SerializedName("content_config")
    public final Map<String, C01Q1> LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1142560fjH)) {
            return false;
        }
        C1142560fjH c1142560fjH = (C1142560fjH) obj;
        return Intrinsics.areEqual(this.LIZ, c1142560fjH.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1142560fjH.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1142560fjH.LIZJ) && this.LIZLLL == c1142560fjH.LIZLLL && Intrinsics.areEqual(this.LJ, c1142560fjH.LJ) && Intrinsics.areEqual(this.LJFF, c1142560fjH.LJFF) && Intrinsics.areEqual(this.LJI, c1142560fjH.LJI) && Intrinsics.areEqual(this.LJII, c1142560fjH.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1142560fjH.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1142560fjH.LJIIIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = str3 == null ? 0 : str3.hashCode();
        long j = this.LIZLLL;
        int i = (((iHashCode2 + iHashCode3) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str4 = this.LJ;
        int iHashCode4 = (i + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJI;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Map<String, C01Q1> map = this.LJII;
        int iHashCode7 = (iHashCode6 + (map == null ? 0 : map.hashCode())) * 31;
        String str7 = this.LJIIIIZZ;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Map<String, C01Q1> map2 = this.LJIIIZ;
        return iHashCode8 + (map2 != null ? map2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StationLetterModel(icon=");
        sb.append(this.LIZ);
        sb.append(", schema=");
        sb.append(this.LIZIZ);
        sb.append(", btnText=");
        sb.append(this.LIZJ);
        sb.append(", duration=");
        sb.append(this.LIZLLL);
        sb.append(", activityName=");
        sb.append(this.LJ);
        sb.append(", position=");
        sb.append(this.LJFF);
        sb.append(", title=");
        sb.append(this.LJI);
        sb.append(", titleConfig=");
        sb.append(this.LJII);
        sb.append(", content=");
        sb.append(this.LJIIIIZZ);
        sb.append(", contentConfig=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LJIIIIZZ;
    }

    public final Map<String, C01Q1> LIZLLL() {
        return this.LJIIIZ;
    }

    public final long LJ() {
        return this.LIZLLL;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public final String LJI() {
        return this.LJFF;
    }

    public final String LJII() {
        return this.LIZIZ;
    }

    public final String LJIIIIZZ() {
        return this.LJI;
    }

    public final Map<String, C01Q1> LJIIIZ() {
        return this.LJII;
    }

    public C1142560fjH() {
        this("", "", "", 5000L, "", "", "", null, "", null);
    }

    public C1142560fjH(String str, String str2, String str3, long j, String str4, String str5, String str6, Map<String, C01Q1> map, String str7, Map<String, C01Q1> map2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = j;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = str6;
        this.LJII = map;
        this.LJIIIIZZ = str7;
        this.LJIIIZ = map2;
    }
}
