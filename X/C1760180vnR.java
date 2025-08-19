package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vnR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1760180vnR {

    @SerializedName("item_id")
    public final String LIZ;

    @SerializedName("create_time")
    public final long LIZIZ;

    @SerializedName("author_id")
    public final String LIZJ;

    @SerializedName("cf_item_type")
    public final Integer LIZLLL;

    @SerializedName("story_item_type")
    public final Integer LJ;

    @SerializedName("content_type")
    public final Integer LJFF;

    @SerializedName("is_stranger_story")
    public final Boolean LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1760180vnR)) {
            return false;
        }
        C1760180vnR c1760180vnR = (C1760180vnR) obj;
        return Intrinsics.areEqual(this.LIZ, c1760180vnR.LIZ) && this.LIZIZ == c1760180vnR.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1760180vnR.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1760180vnR.LIZLLL) && Intrinsics.areEqual(this.LJ, c1760180vnR.LJ) && Intrinsics.areEqual(this.LJFF, c1760180vnR.LJFF) && Intrinsics.areEqual(this.LJI, c1760180vnR.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (i + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJ;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Boolean bool = this.LJI;
        return iHashCode5 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreloadRequestItem(itemId=");
        sb.append(this.LIZ);
        sb.append(", createTime=");
        sb.append(this.LIZIZ);
        sb.append(", authorId=");
        sb.append(this.LIZJ);
        sb.append(", cfItemType=");
        sb.append(this.LIZLLL);
        sb.append(", storyItemType=");
        sb.append(this.LJ);
        sb.append(", contentType=");
        sb.append(this.LJFF);
        sb.append(", isStrangerStory=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C1760180vnR() {
        this("", 0L, "", null, null, null, null);
    }

    public C1760180vnR(String str, long j, String str2, Integer num, Integer num2, Integer num3, Boolean bool) {
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = str2;
        this.LIZLLL = num;
        this.LJ = num2;
        this.LJFF = num3;
        this.LJI = bool;
    }
}
