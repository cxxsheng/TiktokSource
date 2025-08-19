package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03nj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C993203nj {

    @SerializedName("amount")
    public final Integer LIZ;

    @SerializedName("amount_type")
    public final Integer LIZIZ;

    @SerializedName("text")
    public final List<C01Q2> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C993203nj)) {
            return false;
        }
        C993203nj c993203nj = (C993203nj) obj;
        return Intrinsics.areEqual(this.LIZ, c993203nj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c993203nj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c993203nj.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<C01Q2> list = this.LIZJ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InvitePush(amount=");
        sb.append(this.LIZ);
        sb.append(", amountType=");
        sb.append(this.LIZIZ);
        sb.append(", text=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final List<C01Q2> LIZIZ() {
        return this.LIZJ;
    }

    public C993203nj() {
        this(null, null, null);
    }

    public C993203nj(Integer num, Integer num2, List<C01Q2> list) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = list;
    }
}
