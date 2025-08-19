package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bD3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968820bD3 {

    @SerializedName("item_id")
    public long LIZ;

    @SerializedName("author_avatar")
    public UrlStruct LIZIZ;

    @SerializedName("avatar_type")
    public int LIZJ;

    @SerializedName("user_id")
    public String LIZLLL;

    @SerializedName("nick_name")
    public String LJ;

    @SerializedName("gender")
    public Integer LJFF;

    @SerializedName("source")
    public String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C968820bD3)) {
            return false;
        }
        C968820bD3 c968820bD3 = (C968820bD3) obj;
        return this.LIZ == c968820bD3.LIZ && Intrinsics.areEqual(this.LIZIZ, c968820bD3.LIZIZ) && this.LIZJ == c968820bD3.LIZJ && Intrinsics.areEqual(this.LIZLLL, c968820bD3.LIZLLL) && Intrinsics.areEqual(this.LJ, c968820bD3.LJ) && Intrinsics.areEqual(this.LJFF, c968820bD3.LJFF) && Intrinsics.areEqual(this.LJI, c968820bD3.LJI);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        UrlStruct urlStruct = this.LIZIZ;
        int iHashCode = (((i + (urlStruct == null ? 0 : urlStruct.hashCode())) * 31) + this.LIZJ) * 31;
        String str = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LJFF;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.LJI;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DuoshanDiscoveryTabInfoStruct(itemId=");
        sb.append(this.LIZ);
        sb.append(", authorAvatar=");
        sb.append(this.LIZIZ);
        sb.append(", avatarType=");
        sb.append(this.LIZJ);
        sb.append(", userId=");
        sb.append(this.LIZLLL);
        sb.append(", nickName=");
        sb.append(this.LJ);
        sb.append(", gender=");
        sb.append(this.LJFF);
        sb.append(", source=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long LIZ() {
        return this.LIZ;
    }

    public C968820bD3() {
        this(0L, null, 0, null, null, null, null);
    }

    public C968820bD3(long j, UrlStruct urlStruct, int i, String str, String str2, Integer num, String str3) {
        this.LIZ = j;
        this.LIZIZ = urlStruct;
        this.LIZJ = i;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = num;
        this.LJI = str3;
    }
}
