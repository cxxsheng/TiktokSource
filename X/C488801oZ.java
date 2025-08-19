package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01oZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C488801oZ {

    @SerializedName("display_interval")
    public final Integer LIZ;

    @SerializedName("display_days")
    public final List<Integer> LIZIZ;

    @SerializedName("display_when_active")
    public final boolean LIZJ;

    @SerializedName("display_limit_same_day")
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C488801oZ)) {
            return false;
        }
        C488801oZ c488801oZ = (C488801oZ) obj;
        return Intrinsics.areEqual(this.LIZ, c488801oZ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c488801oZ.LIZIZ) && this.LIZJ == c488801oZ.LIZJ && this.LIZLLL == c488801oZ.LIZLLL;
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        List<Integer> list = this.LIZIZ;
        return ((((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FireAnimationConfig(interval=");
        sb.append(this.LIZ);
        sb.append(", displayDay=");
        sb.append(this.LIZIZ);
        sb.append(", isActivePlay=");
        sb.append(this.LIZJ);
        sb.append(", samedayLimit=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Integer> LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZLLL;
    }

    public final boolean LIZLLL() {
        return this.LIZJ;
    }

    public C488801oZ() {
        this(null, null, false, false);
    }

    public C488801oZ(Integer num, List<Integer> list, boolean z, boolean z2) {
        this.LIZ = num;
        this.LIZIZ = list;
        this.LIZJ = z;
        this.LIZLLL = z2;
    }
}
