package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eh2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1102730eh2 {

    @SerializedName("feed_bar_enable")
    public Boolean LIZ;

    @SerializedName("bottom_title")
    public String LIZIZ;

    @SerializedName("bottom_button_text")
    public String LIZJ;

    @SerializedName("coin_icon_url")
    public String LIZLLL;

    @SerializedName("bottom_button_schema")
    public String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1102730eh2)) {
            return false;
        }
        C1102730eh2 c1102730eh2 = (C1102730eh2) obj;
        return Intrinsics.areEqual(this.LIZ, c1102730eh2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1102730eh2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1102730eh2.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1102730eh2.LIZLLL) && Intrinsics.areEqual(this.LJ, c1102730eh2.LJ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FriendDiggFeedBarInfo(feedBarEnabled=");
        sb.append(this.LIZ);
        sb.append(", bottomTitle=");
        sb.append(this.LIZIZ);
        sb.append(", bottomButtonText=");
        sb.append(this.LIZJ);
        sb.append(", coinIconUrl=");
        sb.append(this.LIZLLL);
        sb.append(", bottomButtonSchema=");
        sb.append(this.LJ);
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
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final Boolean LJ() {
        return this.LIZ;
    }

    public C1102730eh2() {
        this(null, null, null, null, null);
    }

    public C1102730eh2(Boolean bool, String str, String str2, String str3, String str4) {
        this.LIZ = bool;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
    }
}
