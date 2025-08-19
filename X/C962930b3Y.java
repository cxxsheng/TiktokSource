package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b3Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962930b3Y {

    @SerializedName("evaluation_detail")
    public final List<C1209380hT3> LIZ;

    @SerializedName("user_mention_percentage")
    public final String LIZIZ;

    @SerializedName("recommend_people_number_text")
    public final String LIZJ;

    @SerializedName("jump_schema")
    public String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C962930b3Y)) {
            return false;
        }
        C962930b3Y c962930b3Y = (C962930b3Y) obj;
        return Intrinsics.areEqual(this.LIZ, c962930b3Y.LIZ) && Intrinsics.areEqual(this.LIZIZ, c962930b3Y.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c962930b3Y.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c962930b3Y.LIZLLL);
    }

    public final int hashCode() {
        List<C1209380hT3> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        return ((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DisEvaluationInfo(evaluationDetail=");
        sb.append(this.LIZ);
        sb.append(", userMentionPercentage=");
        sb.append(this.LIZIZ);
        sb.append(", recommendPeopleNum=");
        sb.append(this.LIZJ);
        sb.append(", jumpSchema=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C1209380hT3> LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C962930b3Y() {
        this(null, null, "", "");
    }

    public C962930b3Y(List<C1209380hT3> list, String str, String recommendPeopleNum, String jumpSchema) {
        Intrinsics.checkNotNullParameter(recommendPeopleNum, "recommendPeopleNum");
        Intrinsics.checkNotNullParameter(jumpSchema, "jumpSchema");
        this.LIZ = list;
        this.LIZIZ = str;
        this.LIZJ = recommendPeopleNum;
        this.LIZLLL = jumpSchema;
    }
}
