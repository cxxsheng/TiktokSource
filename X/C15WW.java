package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15WW, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15WW {

    @SerializedName("channel_id")
    public final String LIZ;

    @SerializedName("name")
    public final String LIZIZ;

    @SerializedName(MiPushMessage.KEY_ALIAS)
    public final String LIZJ;

    @SerializedName("word_name")
    public final String LIZLLL;

    @SerializedName("search_key")
    public final String LJ;

    @SerializedName("is_selected")
    public final Integer LJFF;

    @SerializedName("rank")
    public final Integer LJI;

    @SerializedName("display_forbidden")
    public final Integer LJII;

    @SerializedName("key_rank")
    public final Integer LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15WW)) {
            return false;
        }
        C15WW c15ww = (C15WW) obj;
        return Intrinsics.areEqual(this.LIZ, c15ww.LIZ) && Intrinsics.areEqual(this.LIZIZ, c15ww.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c15ww.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c15ww.LIZLLL) && Intrinsics.areEqual(this.LJ, c15ww.LJ) && Intrinsics.areEqual(this.LJFF, c15ww.LJFF) && Intrinsics.areEqual(this.LJI, c15ww.LJI) && Intrinsics.areEqual(this.LJII, c15ww.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c15ww.LJIIIIZZ);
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
        Integer num = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJII;
        int iHashCode8 = (iHashCode7 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LJIIIIZZ;
        return iHashCode8 + (num4 != null ? num4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterCategory(channelId=");
        sb.append(this.LIZ);
        sb.append(", name=");
        sb.append(this.LIZIZ);
        sb.append(", alias=");
        sb.append(this.LIZJ);
        sb.append(", wordName=");
        sb.append(this.LIZLLL);
        sb.append(", searchKey=");
        sb.append(this.LJ);
        sb.append(", isSelected=");
        sb.append(this.LJFF);
        sb.append(", rank=");
        sb.append(this.LJI);
        sb.append(", displayForbidden=");
        sb.append(this.LJII);
        sb.append(", keyRank=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LJI;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final Integer LIZLLL() {
        return this.LJFF;
    }

    public C15WW() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public C15WW(String str, String str2, String str3, String str4, String str5, Integer num, Integer num2, Integer num3, Integer num4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = num;
        this.LJI = num2;
        this.LJII = num3;
        this.LJIIIIZZ = num4;
    }
}
