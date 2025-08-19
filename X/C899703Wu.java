package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Wu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C899703Wu {

    @SerializedName("allowance_amount")
    public final Integer LIZ;

    @SerializedName("anchor_icon")
    public final String LIZIZ;

    @SerializedName("title_tag")
    public final String LIZJ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZLLL;

    @SerializedName("highlight_title_text")
    public final String LJ;

    @SerializedName("highlight_title_color")
    public final String LJFF;

    @SerializedName("max_show_times_day")
    public final Integer LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C899703Wu)) {
            return false;
        }
        C899703Wu c899703Wu = (C899703Wu) obj;
        return Intrinsics.areEqual(this.LIZ, c899703Wu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c899703Wu.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c899703Wu.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c899703Wu.LIZLLL) && Intrinsics.areEqual(this.LJ, c899703Wu.LJ) && Intrinsics.areEqual(this.LJFF, c899703Wu.LJFF) && Intrinsics.areEqual(this.LJI, c899703Wu.LJI);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num2 = this.LJI;
        return iHashCode6 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorWithInnerFlow(allowanceAmount=");
        sb.append(this.LIZ);
        sb.append(", anchorIcon=");
        sb.append(this.LIZIZ);
        sb.append(", titleTag=");
        sb.append(this.LIZJ);
        sb.append(", title=");
        sb.append(this.LIZLLL);
        sb.append(", highlightTitleText=");
        sb.append(this.LJ);
        sb.append(", highlightTitleColor=");
        sb.append(this.LJFF);
        sb.append(", maxShowTimesDay=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C899703Wu() {
        this(0, null, null, null, null, null, 0);
    }

    public C899703Wu(Integer num, String str, String str2, String str3, String str4, String str5, Integer num2) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = num2;
    }
}
