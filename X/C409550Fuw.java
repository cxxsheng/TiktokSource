package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fuw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409550Fuw {

    @SerializedName("album_id")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    @SerializedName("sub_title")
    public final String LIZJ;

    @SerializedName("cover")
    public final String LIZLLL;

    @SerializedName("tag")
    public final String LJ;

    @SerializedName("rating_score")
    public final Double LJFF;

    @SerializedName("jump_url")
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C409550Fuw)) {
            return false;
        }
        C409550Fuw c409550Fuw = (C409550Fuw) obj;
        return Intrinsics.areEqual(this.LIZ, c409550Fuw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c409550Fuw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c409550Fuw.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c409550Fuw.LIZLLL) && Intrinsics.areEqual(this.LJ, c409550Fuw.LJ) && Intrinsics.areEqual((Object) this.LJFF, (Object) c409550Fuw.LJFF) && Intrinsics.areEqual(this.LJI, c409550Fuw.LJI);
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
        Double d = this.LJFF;
        int iHashCode6 = (iHashCode5 + (d == null ? 0 : d.hashCode())) * 31;
        String str6 = this.LJI;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PadXiGuaInfo(albumId=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", sub_title=");
        sb.append(this.LIZJ);
        sb.append(", cover=");
        sb.append(this.LIZLLL);
        sb.append(", tag=");
        sb.append(this.LJ);
        sb.append(", ratingScore=");
        sb.append(this.LJFF);
        sb.append(", jumpUrl=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LJI;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public C409550Fuw() {
        this(null, null, null, null, null, Double.valueOf(0.0d), null);
    }

    public C409550Fuw(String str, String str2, String str3, String str4, String str5, Double d, String str6) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = d;
        this.LJI = str6;
    }
}
