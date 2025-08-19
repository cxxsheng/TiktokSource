package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0elb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1105560elb {

    @SerializedName("biz_code")
    public final int LIZ;

    @SerializedName("toast")
    public final String LIZIZ;

    @SerializedName("schemas")
    public final List<String> LIZJ;

    @SerializedName("reward_amount")
    public final Integer LIZLLL;

    @SerializedName("has_next")
    public final Boolean LJ;

    @SerializedName("popup")
    public final C1105480elT LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1105560elb)) {
            return false;
        }
        C1105560elb c1105560elb = (C1105560elb) obj;
        return this.LIZ == c1105560elb.LIZ && Intrinsics.areEqual(this.LIZIZ, c1105560elb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1105560elb.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1105560elb.LIZLLL) && Intrinsics.areEqual(this.LJ, c1105560elb.LJ) && Intrinsics.areEqual(this.LJFF, c1105560elb.LJFF);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.LIZJ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.LJ;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        C1105480elT c1105480elT = this.LJFF;
        return iHashCode4 + (c1105480elT != null ? c1105480elT.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TopicResponseEntity(bizCode=");
        sb.append(this.LIZ);
        sb.append(", toast=");
        sb.append(this.LIZIZ);
        sb.append(", schemas=");
        sb.append(this.LIZJ);
        sb.append(", amount=");
        sb.append(this.LIZLLL);
        sb.append(", hasNext=");
        sb.append(this.LJ);
        sb.append(", popup=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final Boolean LIZJ() {
        return this.LJ;
    }

    public final C1105480elT LIZLLL() {
        return this.LJFF;
    }

    public final List<String> LJ() {
        return this.LIZJ;
    }

    public final String LJFF() {
        return this.LIZIZ;
    }

    public C1105560elb() {
        this(-1, null, null, null, null, null);
    }

    public C1105560elb(int i, String str, List<String> list, Integer num, Boolean bool, C1105480elT c1105480elT) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = list;
        this.LIZLLL = num;
        this.LJ = bool;
        this.LJFF = c1105480elT;
    }
}
