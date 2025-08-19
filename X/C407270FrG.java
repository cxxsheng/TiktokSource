package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FrG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C407270FrG {

    @SerializedName("conversation_short_id")
    public Long LIZ;

    @SerializedName("update_type")
    public Integer LIZIZ;

    @SerializedName("recommend_id")
    public String LIZJ;

    @SerializedName("recommend_type")
    public Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C407270FrG)) {
            return false;
        }
        C407270FrG c407270FrG = (C407270FrG) obj;
        return Intrinsics.areEqual(this.LIZ, c407270FrG.LIZ) && Intrinsics.areEqual(this.LIZIZ, c407270FrG.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c407270FrG.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c407270FrG.LIZLLL);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UpdateGroupNormalRecommendRequestBody(shortId=");
        sb.append(this.LIZ);
        sb.append(", updateType=");
        sb.append(this.LIZIZ);
        sb.append(", recommendId=");
        sb.append(this.LIZJ);
        sb.append(", recommendType=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C407270FrG() {
        this(null, null, null, null);
    }

    public C407270FrG(Long l, Integer num, String str, Integer num2) {
        this.LIZ = l;
        this.LIZIZ = num;
        this.LIZJ = str;
        this.LIZLLL = num2;
    }
}
