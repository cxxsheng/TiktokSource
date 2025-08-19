package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12iK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19872112iK {

    @SerializedName("gid")
    public final String LIZ;

    @SerializedName("position")
    public final int LIZIZ;

    @SerializedName("duration")
    public final long LIZJ;

    @SerializedName("gift_count")
    public final long LIZLLL;

    @SerializedName("gift_value")
    public final long LJ;

    @SerializedName("like_count")
    public final int LJFF;

    @SerializedName("comment_count")
    public final int LJI;

    @SerializedName("is_follow")
    public final int LJII;

    @SerializedName("is_unfollow")
    public final int LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19872112iK)) {
            return false;
        }
        C19872112iK c19872112iK = (C19872112iK) obj;
        return Intrinsics.areEqual(this.LIZ, c19872112iK.LIZ) && this.LIZIZ == c19872112iK.LIZIZ && this.LIZJ == c19872112iK.LIZJ && this.LIZLLL == c19872112iK.LIZLLL && this.LJ == c19872112iK.LJ && this.LJFF == c19872112iK.LJFF && this.LJI == c19872112iK.LJI && this.LJII == c19872112iK.LJII && this.LJIIIIZZ == c19872112iK.LJIIIIZZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31;
        long j = this.LIZJ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZLLL;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LJ;
        return ((((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + this.LJFF) * 31) + this.LJI) * 31) + this.LJII) * 31) + this.LJIIIIZZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveRoomDetailInfo(roomId=");
        sb.append(this.LIZ);
        sb.append(", position=");
        sb.append(this.LIZIZ);
        sb.append(", watchDuration=");
        sb.append(this.LIZJ);
        sb.append(", giftCount=");
        sb.append(this.LIZLLL);
        sb.append(", giftValue=");
        sb.append(this.LJ);
        sb.append(", likeCount=");
        sb.append(this.LJFF);
        sb.append(", commentCount=");
        sb.append(this.LJI);
        sb.append(", doFollow=");
        sb.append(this.LJII);
        sb.append(", doUnFollow=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19872112iK() {
        this("", 0, 0L, 0L, 0L, 0, 0, 0, 0);
    }

    public C19872112iK(String str, int i, long j, long j2, long j3, int i2, int i3, int i4, int i5) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = j;
        this.LIZLLL = j2;
        this.LJ = j3;
        this.LJFF = i2;
        this.LJI = i3;
        this.LJII = i4;
        this.LJIIIIZZ = i5;
    }
}
