package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D6A, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D6A {

    @SerializedName("vid")
    public final String LIZ;

    @SerializedName("play_url_list")
    public final List<String> LIZIZ;

    @SerializedName("url_expire")
    public final String LIZJ;

    @SerializedName("width")
    public final int LIZLLL;

    @SerializedName("height")
    public final int LJ;

    @SerializedName("poster_image")
    public final String LJFF;

    @SerializedName("music_url")
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0D6A)) {
            return false;
        }
        C0D6A c0d6a = (C0D6A) obj;
        return Intrinsics.areEqual(this.LIZ, c0d6a.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0d6a.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0d6a.LIZJ) && this.LIZLLL == c0d6a.LIZLLL && this.LJ == c0d6a.LJ && Intrinsics.areEqual(this.LJFF, c0d6a.LJFF) && Intrinsics.areEqual(this.LJI, c0d6a.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZLLL) * 31) + this.LJ) * 31;
        String str3 = this.LJFF;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJI;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiVideo(vid=");
        sb.append(this.LIZ);
        sb.append(", playUrlList=");
        sb.append(this.LIZIZ);
        sb.append(", urlExpire=");
        sb.append(this.LIZJ);
        sb.append(", width=");
        sb.append(this.LIZLLL);
        sb.append(", height=");
        sb.append(this.LJ);
        sb.append(", posterImage=");
        sb.append(this.LJFF);
        sb.append(", musicUrl=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public C0D6A() {
        this(null, null, null, 0, 0, null, null);
    }

    public C0D6A(String str, List<String> list, String str2, int i, int i2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = str2;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = str3;
        this.LJI = str4;
    }
}
