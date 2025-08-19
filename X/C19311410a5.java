package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.MateRelationStructData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10a5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19311410a5 {

    @SerializedName("user_id")
    public final String LIZ;

    @SerializedName("success")
    public final int LIZIZ;

    @SerializedName("mate_info")
    public final MateRelationStructData LIZJ;

    @SerializedName("follow_status")
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19311410a5)) {
            return false;
        }
        C19311410a5 c19311410a5 = (C19311410a5) obj;
        return Intrinsics.areEqual(this.LIZ, c19311410a5.LIZ) && this.LIZIZ == c19311410a5.LIZIZ && Intrinsics.areEqual(this.LIZJ, c19311410a5.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19311410a5.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31;
        MateRelationStructData mateRelationStructData = this.LIZJ;
        int iHashCode2 = (iHashCode + (mateRelationStructData == null ? 0 : mateRelationStructData.hashCode())) * 31;
        Integer num = this.LIZLLL;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MateCommitResult(userId=");
        sb.append(this.LIZ);
        sb.append(", success=");
        sb.append(this.LIZIZ);
        sb.append(", mateInfo=");
        sb.append(this.LIZJ);
        sb.append(", followStatus=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZLLL;
    }

    public final MateRelationStructData LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public C19311410a5() {
        this("", 0, null, null);
    }

    public C19311410a5(String str, int i, MateRelationStructData mateRelationStructData, Integer num) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = mateRelationStructData;
        this.LIZLLL = num;
    }
}
