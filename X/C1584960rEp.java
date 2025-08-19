package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rEp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1584960rEp {

    @SerializedName("item_id")
    public final Long LIZ;

    @SerializedName("item_type")
    public final Long LIZIZ;

    @SerializedName("url")
    public final String LIZJ;

    @SerializedName("count")
    public final Long LIZLLL;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LJ;

    @SerializedName("nick_name")
    public final String LJFF;

    @SerializedName("avatar")
    public final String LJI;

    @SerializedName("create_time")
    public final Long LJII;

    @SerializedName("width")
    public final Long LJIIIIZZ;

    @SerializedName("height")
    public final Long LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1584960rEp)) {
            return false;
        }
        C1584960rEp c1584960rEp = (C1584960rEp) obj;
        return Intrinsics.areEqual(this.LIZ, c1584960rEp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1584960rEp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1584960rEp.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1584960rEp.LIZLLL) && Intrinsics.areEqual(this.LJ, c1584960rEp.LJ) && Intrinsics.areEqual(this.LJFF, c1584960rEp.LJFF) && Intrinsics.areEqual(this.LJI, c1584960rEp.LJI) && Intrinsics.areEqual(this.LJII, c1584960rEp.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1584960rEp.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1584960rEp.LJIIIZ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Long l3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l3 == null ? 0 : l3.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Long l4 = this.LJII;
        int iHashCode8 = (iHashCode7 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (l5 == null ? 0 : l5.hashCode())) * 31;
        Long l6 = this.LJIIIZ;
        return iHashCode9 + (l6 != null ? l6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeVideo(itemId=");
        sb.append(this.LIZ);
        sb.append(", itemType=");
        sb.append(this.LIZIZ);
        sb.append(", coverUrl=");
        sb.append(this.LIZJ);
        sb.append(", likeCount=");
        sb.append(this.LIZLLL);
        sb.append(", title=");
        sb.append(this.LJ);
        sb.append(", nickName=");
        sb.append(this.LJFF);
        sb.append(", avatar=");
        sb.append(this.LJI);
        sb.append(", createTime=");
        sb.append(this.LJII);
        sb.append(", width=");
        sb.append(this.LJIIIIZZ);
        sb.append(", height=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJI;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final Long LIZJ() {
        return this.LJII;
    }

    public final Long LIZLLL() {
        return this.LJIIIZ;
    }

    public final Long LJ() {
        return this.LIZ;
    }

    public final Long LJFF() {
        return this.LIZIZ;
    }

    public final String LJI() {
        return this.LJFF;
    }

    public final String LJII() {
        return this.LJ;
    }

    public final Long LJIIIIZZ() {
        return this.LJIIIIZZ;
    }

    public C1584960rEp() {
        this(null, null, null, null, null, null, null, null, null, null);
    }

    public C1584960rEp(Long l, Long l2, String str, Long l3, String str2, String str3, String str4, Long l4, Long l5, Long l6) {
        this.LIZ = l;
        this.LIZIZ = l2;
        this.LIZJ = str;
        this.LIZLLL = l3;
        this.LJ = str2;
        this.LJFF = str3;
        this.LJI = str4;
        this.LJII = l4;
        this.LJIIIIZZ = l5;
        this.LJIIIZ = l6;
    }
}
