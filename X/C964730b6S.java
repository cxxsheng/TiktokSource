package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b6S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964730b6S {

    @SerializedName("media_type")
    public final Integer LIZ;

    @SerializedName("id")
    public final Long LIZIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZJ;

    @SerializedName("author_name")
    public final String LIZLLL;

    @SerializedName("author_avatar")
    public final String LJ;

    @SerializedName("relation")
    public final String LJFF;

    @SerializedName("desc")
    public final String LJI;

    @SerializedName("schema")
    public final String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C964730b6S)) {
            return false;
        }
        C964730b6S c964730b6S = (C964730b6S) obj;
        return Intrinsics.areEqual(this.LIZ, c964730b6S.LIZ) && Intrinsics.areEqual(this.LIZIZ, c964730b6S.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c964730b6S.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c964730b6S.LIZLLL) && Intrinsics.areEqual(this.LJ, c964730b6S.LJ) && Intrinsics.areEqual(this.LJFF, c964730b6S.LJFF) && Intrinsics.areEqual(this.LJI, c964730b6S.LJI) && Intrinsics.areEqual(this.LJII, c964730b6S.LJII);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJII;
        return iHashCode7 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Item(mediaType=");
        sb.append(this.LIZ);
        sb.append(", id=");
        sb.append(this.LIZIZ);
        sb.append(", title=");
        sb.append(this.LIZJ);
        sb.append(", authorName=");
        sb.append(this.LIZLLL);
        sb.append(", authorAvatar=");
        sb.append(this.LJ);
        sb.append(", relation=");
        sb.append(this.LJFF);
        sb.append(", desc=");
        sb.append(this.LJI);
        sb.append(", schema=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LJI;
    }

    public final String LIZLLL() {
        return this.LJFF;
    }

    public final String LJ() {
        return this.LJII;
    }

    public C964730b6S() {
        this(null, null, null, null, null, null, null, null);
    }

    public C964730b6S(Integer num, Long l, String str, String str2, String str3, String str4, String str5, String str6) {
        this.LIZ = num;
        this.LIZIZ = l;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = str5;
        this.LJII = str6;
    }
}
