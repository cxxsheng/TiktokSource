package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fbn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1137920fbn {

    @SerializedName("guide_text")
    public final String LIZ;

    @SerializedName("guide_text_color")
    public final String LIZIZ;

    @SerializedName("gold_amount")
    public final String LIZJ;

    @SerializedName("gold_amount_color")
    public final String LIZLLL;

    @SerializedName("gold_icon_url")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1137920fbn)) {
            return false;
        }
        C1137920fbn c1137920fbn = (C1137920fbn) obj;
        return Intrinsics.areEqual(this.LIZ, c1137920fbn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1137920fbn.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1137920fbn.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1137920fbn.LIZLLL) && Intrinsics.areEqual(this.LJ, c1137920fbn.LJ);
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
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuideInfo(guideText=");
        sb.append(this.LIZ);
        sb.append(", guideTextColor=");
        sb.append(this.LIZIZ);
        sb.append(", goldAmount=");
        sb.append(this.LIZJ);
        sb.append(", goldAmountColor=");
        sb.append(this.LIZLLL);
        sb.append(", iconUrl=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LJ;
    }

    public C1137920fbn() {
        this(null, null, null, null, null);
    }

    public C1137920fbn(String str, String str2, String str3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
    }
}
