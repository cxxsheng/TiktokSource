package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DvK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C358830DvK {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("tab_counts")
    public final int LIZIZ;

    @SerializedName("type")
    public final String LIZJ;

    @SerializedName("badge_info")
    public final C358840DvL LIZLLL;

    @SerializedName("tab_tip")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C358830DvK)) {
            return false;
        }
        C358830DvK c358830DvK = (C358830DvK) obj;
        return Intrinsics.areEqual(this.LIZ, c358830DvK.LIZ) && this.LIZIZ == c358830DvK.LIZIZ && Intrinsics.areEqual(this.LIZJ, c358830DvK.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c358830DvK.LIZLLL) && Intrinsics.areEqual(this.LJ, c358830DvK.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        C358840DvL c358840DvL = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (c358840DvL == null ? 0 : c358840DvL.hashCode())) * 31;
        String str3 = this.LJ;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabItem(text=");
        sb.append(this.LIZ);
        sb.append(", tabCount=");
        sb.append(this.LIZIZ);
        sb.append(", tabType=");
        sb.append(this.LIZJ);
        sb.append(", badgeInfo=");
        sb.append(this.LIZLLL);
        sb.append(", tabTip=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C358840DvL LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public C358830DvK() {
        this("", 0, "", null, null);
    }

    public C358830DvK(String str, int i, String str2, C358840DvL c358840DvL, String str3) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = str2;
        this.LIZLLL = c358840DvL;
        this.LJ = str3;
    }
}
