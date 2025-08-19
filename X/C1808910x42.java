package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0x42, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1808910x42 {

    @SerializedName("data_type")
    public final int LIZ;

    @SerializedName("value")
    public final String LIZIZ;

    @SerializedName("priority")
    public final Integer LIZJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String LIZLLL;

    @SerializedName("open_id")
    public final String LJ;

    @SerializedName("sec_uid")
    public final String LJFF;

    @SerializedName("user_img")
    public final String LJI;

    @SerializedName("nick_name")
    public final String LJII;

    @SerializedName("utime")
    public final long LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1808910x42)) {
            return false;
        }
        C1808910x42 c1808910x42 = (C1808910x42) obj;
        return this.LIZ == c1808910x42.LIZ && Intrinsics.areEqual(this.LIZIZ, c1808910x42.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1808910x42.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1808910x42.LIZLLL) && Intrinsics.areEqual(this.LJ, c1808910x42.LJ) && Intrinsics.areEqual(this.LJFF, c1808910x42.LJFF) && Intrinsics.areEqual(this.LJI, c1808910x42.LJI) && Intrinsics.areEqual(this.LJII, c1808910x42.LJII) && this.LJIIIIZZ == c1808910x42.LJIIIIZZ;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31;
        Integer num = this.LIZJ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode3 = (((((((((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31;
        long j = this.LJIIIIZZ;
        return iHashCode3 + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RankResItem(dataType=");
        sb.append(this.LIZ);
        sb.append(", value=");
        sb.append(this.LIZIZ);
        sb.append(", priority=");
        sb.append(this.LIZJ);
        sb.append(", extra=");
        sb.append(this.LIZLLL);
        sb.append(", openId=");
        sb.append(this.LJ);
        sb.append(", secUid=");
        sb.append(this.LJFF);
        sb.append(", userImg=");
        sb.append(this.LJI);
        sb.append(", nickName=");
        sb.append(this.LJII);
        sb.append(", uTime=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJII;
    }

    public final String LIZIZ() {
        return this.LJFF;
    }

    public final String LIZJ() {
        return this.LJI;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public C1808910x42(int i, String value, Integer num, String str, String openId, String secUid, String userImg, String nickName, long j) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(openId, "openId");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(userImg, "userImg");
        Intrinsics.checkNotNullParameter(nickName, "nickName");
        this.LIZ = i;
        this.LIZIZ = value;
        this.LIZJ = num;
        this.LIZLLL = str;
        this.LJ = openId;
        this.LJFF = secUid;
        this.LJI = userImg;
        this.LJII = nickName;
        this.LJIIIIZZ = j;
    }
}
