package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vnS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1760190vnS {

    @SerializedName("item_id")
    public final String LIZ;

    @SerializedName("create_time")
    public final long LIZIZ;

    @SerializedName("read_status")
    public final boolean LIZJ;

    @SerializedName("scope")
    public final int LIZLLL;

    @SerializedName("cf_item_type")
    public final Integer LJ;

    @SerializedName("story_item_type")
    public final Integer LJFF;

    @SerializedName("content_type")
    public final Integer LJI;

    @SerializedName("is_stranger_story")
    public final Boolean LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1760190vnS)) {
            return false;
        }
        C1760190vnS c1760190vnS = (C1760190vnS) obj;
        return Intrinsics.areEqual(this.LIZ, c1760190vnS.LIZ) && this.LIZIZ == c1760190vnS.LIZIZ && this.LIZJ == c1760190vnS.LIZJ && this.LIZLLL == c1760190vnS.LIZLLL && Intrinsics.areEqual(this.LJ, c1760190vnS.LJ) && Intrinsics.areEqual(this.LJFF, c1760190vnS.LJFF) && Intrinsics.areEqual(this.LJI, c1760190vnS.LJI) && Intrinsics.areEqual(this.LJII, c1760190vnS.LJII);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long j = this.LIZIZ;
        int i = (((((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL) * 31;
        Integer num = this.LJ;
        int iHashCode2 = (i + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJFF;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJI;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Boolean bool = this.LJII;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ItemInfo(itemId=");
        sb.append(this.LIZ);
        sb.append(", createTime=");
        sb.append(this.LIZIZ);
        sb.append(", readStatus=");
        sb.append(this.LIZJ);
        sb.append(", scope=");
        sb.append(this.LIZLLL);
        sb.append(", cfItemType=");
        sb.append(this.LJ);
        sb.append(", storyItemType=");
        sb.append(this.LJFF);
        sb.append(", contentType=");
        sb.append(this.LJI);
        sb.append(", isStrangerStory=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LJ;
    }

    public final Integer LIZIZ() {
        return this.LJI;
    }

    public final long LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final boolean LJ() {
        return this.LIZJ;
    }

    public final int LJFF() {
        return this.LIZLLL;
    }

    public final Integer LJI() {
        return this.LJFF;
    }

    public final Boolean LJII() {
        return this.LJII;
    }

    public C1760190vnS() {
        this("", 0L, false, 0, null, null, null, null);
    }

    public C1760190vnS(String itemId, long j, boolean z, int i, Integer num, Integer num2, Integer num3, Boolean bool) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        this.LIZ = itemId;
        this.LIZIZ = j;
        this.LIZJ = z;
        this.LIZLLL = i;
        this.LJ = num;
        this.LJFF = num2;
        this.LJI = num3;
        this.LJII = bool;
    }
}
