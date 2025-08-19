package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fff, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1140320fff {

    @SerializedName("icon_url")
    public final String LIZ;

    @SerializedName("reward_amount")
    public final Integer LIZIZ;

    @SerializedName("reward_type")
    public final Integer LIZJ;

    @SerializedName("desc")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1140320fff)) {
            return false;
        }
        C1140320fff c1140320fff = (C1140320fff) obj;
        return Intrinsics.areEqual(this.LIZ, c1140320fff.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1140320fff.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1140320fff.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1140320fff.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RewardToastModel(iconUrl=");
        sb.append(this.LIZ);
        sb.append(", rewardAmount=");
        sb.append(this.LIZIZ);
        sb.append(", rewardType=");
        sb.append(this.LIZJ);
        sb.append(", desc=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final Integer LIZJ() {
        return this.LIZIZ;
    }

    public final Integer LIZLLL() {
        return this.LIZJ;
    }

    public C1140320fff() {
        this(null, null, null, null);
    }

    public C1140320fff(String str, Integer num, Integer num2, String str2) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = num2;
        this.LIZLLL = str2;
    }
}
