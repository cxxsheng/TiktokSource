package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11sC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19678511sC {

    @SerializedName("promote_scene")
    public final String LIZ;

    @SerializedName("content_id")
    public final String LIZIZ;

    @SerializedName("enter_method")
    public final String LIZJ;

    @SerializedName("traffic_source")
    public final String LIZLLL;

    @SerializedName("traffic_extra")
    public final C281500Att LJ;

    @SerializedName("promote_scene_sub")
    public final C438650H1w LJFF;

    @SerializedName("previous_page")
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19678511sC)) {
            return false;
        }
        C19678511sC c19678511sC = (C19678511sC) obj;
        return Intrinsics.areEqual(this.LIZ, c19678511sC.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19678511sC.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19678511sC.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19678511sC.LIZLLL) && Intrinsics.areEqual(this.LJ, c19678511sC.LJ) && Intrinsics.areEqual(this.LJFF, c19678511sC.LJFF) && Intrinsics.areEqual(this.LJI, c19678511sC.LJI);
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
        C281500Att c281500Att = this.LJ;
        int iHashCode5 = (iHashCode4 + (c281500Att == null ? 0 : c281500Att.hashCode())) * 31;
        C438650H1w c438650H1w = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c438650H1w == null ? 0 : c438650H1w.hashCode())) * 31;
        String str5 = this.LJI;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentSourceInfo(promoteScene=");
        sb.append(this.LIZ);
        sb.append(", contentId=");
        sb.append(this.LIZIZ);
        sb.append(", enterMethod=");
        sb.append(this.LIZJ);
        sb.append(", trafficSource=");
        sb.append(this.LIZLLL);
        sb.append(", trafficExtra=");
        sb.append(this.LJ);
        sb.append(", promoteSceneSub=");
        sb.append(this.LJFF);
        sb.append(", previousPage=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19678511sC() {
        this(null, null, null, null, null, null, null);
    }

    public C19678511sC(String str, String str2, String str3, String str4, C281500Att c281500Att, C438650H1w c438650H1w, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = c281500Att;
        this.LJFF = c438650H1w;
        this.LJI = str5;
    }
}
