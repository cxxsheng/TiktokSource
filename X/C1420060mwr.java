package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mwr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1420060mwr {

    @SerializedName("group_owner_id")
    public final String LIZ;

    @SerializedName("user_id")
    public final String LIZIZ;

    @SerializedName("conversation_id")
    public final String LIZJ;

    @SerializedName("conversation_short_id")
    public final String LIZLLL;

    @SerializedName("source_type")
    public final Integer LJ;

    @SerializedName("enter_from")
    public final String LJFF;

    @SerializedName("back_url")
    public final String LJI;

    @SerializedName("group_entry_limit")
    public final String LJII;

    @SerializedName("check_participant")
    public final int LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1420060mwr)) {
            return false;
        }
        C1420060mwr c1420060mwr = (C1420060mwr) obj;
        return Intrinsics.areEqual(this.LIZ, c1420060mwr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1420060mwr.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1420060mwr.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1420060mwr.LIZLLL) && Intrinsics.areEqual(this.LJ, c1420060mwr.LJ) && Intrinsics.areEqual(this.LJFF, c1420060mwr.LJFF) && Intrinsics.areEqual(this.LJI, c1420060mwr.LJI) && Intrinsics.areEqual(this.LJII, c1420060mwr.LJII) && this.LJIIIIZZ == c1420060mwr.LJIIIIZZ;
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
        Integer num = this.LJ;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJII;
        return ((iHashCode7 + (str7 != null ? str7.hashCode() : 0)) * 31) + this.LJIIIIZZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Params(groupOwnerId=");
        sb.append(this.LIZ);
        sb.append(", userId=");
        sb.append(this.LIZIZ);
        sb.append(", conversationId=");
        sb.append(this.LIZJ);
        sb.append(", conversationShortId=");
        sb.append(this.LIZLLL);
        sb.append(", sourceType=");
        sb.append(this.LJ);
        sb.append(", enterFrom=");
        sb.append(this.LJFF);
        sb.append(", url=");
        sb.append(this.LJI);
        sb.append(", groupEntryLimit=");
        sb.append(this.LJII);
        sb.append(", checkParticipant=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LJIIIIZZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LJFF;
    }

    public final String LJ() {
        return this.LJII;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public final Integer LJI() {
        return this.LJ;
    }

    public final String LJII() {
        return this.LIZIZ;
    }

    public C1420060mwr(String str, String str2, String str3, String str4, Integer num, String str5, String str6, String str7, int i) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = num;
        this.LJFF = str5;
        this.LJI = str6;
        this.LJII = str7;
        this.LJIIIIZZ = i;
    }
}
