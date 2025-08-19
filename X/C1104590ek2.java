package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ek2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1104590ek2 {

    @SerializedName("message")
    public final String LIZ;

    @SerializedName("schemas")
    public final List<String> LIZIZ;

    @SerializedName("pop_schemas")
    public final List<String> LIZJ;

    @SerializedName("instance_list")
    public final List<C1105170eky> LIZLLL;

    @SerializedName("caption")
    public final C0XV2 LJ;

    @SerializedName("toast")
    public final String LJFF;

    @SerializedName("audio_url")
    public final String LJI;

    @SerializedName("undertake_task")
    public final C1104920ekZ LJII;

    @SerializedName("feedback_schema")
    public final C1104610ek4 LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1104590ek2)) {
            return false;
        }
        C1104590ek2 c1104590ek2 = (C1104590ek2) obj;
        return Intrinsics.areEqual(this.LIZ, c1104590ek2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1104590ek2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1104590ek2.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1104590ek2.LIZLLL) && Intrinsics.areEqual(this.LJ, c1104590ek2.LJ) && Intrinsics.areEqual(this.LJFF, c1104590ek2.LJFF) && Intrinsics.areEqual(this.LJI, c1104590ek2.LJI) && Intrinsics.areEqual(this.LJII, c1104590ek2.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1104590ek2.LJIIIIZZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<C1105170eky> list3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31;
        C0XV2 c0xv2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (c0xv2 == null ? 0 : c0xv2.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        C1104920ekZ c1104920ekZ = this.LJII;
        int iHashCode8 = (iHashCode7 + (c1104920ekZ == null ? 0 : c1104920ekZ.hashCode())) * 31;
        C1104610ek4 c1104610ek4 = this.LJIIIIZZ;
        return iHashCode8 + (c1104610ek4 != null ? c1104610ek4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DoActionResp(message=");
        sb.append(this.LIZ);
        sb.append(", schemas=");
        sb.append(this.LIZIZ);
        sb.append(", popSchemas=");
        sb.append(this.LIZJ);
        sb.append(", instanceList=");
        sb.append(this.LIZLLL);
        sb.append(", caption=");
        sb.append(this.LJ);
        sb.append(", toast=");
        sb.append(this.LJFF);
        sb.append(", audioUrl=");
        sb.append(this.LJI);
        sb.append(", provideTask=");
        sb.append(this.LJII);
        sb.append(", feedback_schema=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJI;
    }

    public final C0XV2 LIZIZ() {
        return this.LJ;
    }

    public final List<C1105170eky> LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final List<String> LJ() {
        return this.LIZJ;
    }

    public final C1104920ekZ LJFF() {
        return this.LJII;
    }

    public final List<String> LJI() {
        return this.LIZIZ;
    }

    public final String LJII() {
        return this.LJFF;
    }

    public C1104590ek2() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public C1104590ek2(String str, List<String> list, List<String> list2, List<C1105170eky> list3, C0XV2 c0xv2, String str2, String str3, C1104920ekZ c1104920ekZ, C1104610ek4 c1104610ek4) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = list2;
        this.LIZLLL = list3;
        this.LJ = c0xv2;
        this.LJFF = str2;
        this.LJI = str3;
        this.LJII = c1104920ekZ;
        this.LJIIIIZZ = c1104610ek4;
    }
}
