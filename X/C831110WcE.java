package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WcE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C831110WcE {

    @SerializedName("type")
    public final int LIZ;

    @SerializedName("id")
    public final String LIZIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZJ;

    @SerializedName("schema")
    public final String LIZLLL;

    @SerializedName("update_at")
    public final String LJ;

    @SerializedName("cover")
    public final String LJFF;

    @SerializedName("seq_total")
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C831110WcE)) {
            return false;
        }
        C831110WcE c831110WcE = (C831110WcE) obj;
        return this.LIZ == c831110WcE.LIZ && Intrinsics.areEqual(this.LIZIZ, c831110WcE.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c831110WcE.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c831110WcE.LIZLLL) && Intrinsics.areEqual(this.LJ, c831110WcE.LJ) && Intrinsics.areEqual(this.LJFF, c831110WcE.LJFF) && Intrinsics.areEqual(this.LJI, c831110WcE.LJI);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJI;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LongAlbumHistoryBean(type=");
        sb.append(this.LIZ);
        sb.append(", id=");
        sb.append(this.LIZIZ);
        sb.append(", title=");
        sb.append(this.LIZJ);
        sb.append(", schema=");
        sb.append(this.LIZLLL);
        sb.append(", updateAt=");
        sb.append(this.LJ);
        sb.append(", cover=");
        sb.append(this.LJFF);
        sb.append(", seqTotal=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public C831110WcE() {
        this(-1, null, null, null, null, null, null);
    }

    public C831110WcE(int i, String str, String str2, String str3, String str4, String str5, String str6) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = str6;
    }
}
