package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07p9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2021207p9 {

    @SerializedName("remove_target")
    public final String LIZ;

    @SerializedName("remove_index")
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2021207p9)) {
            return false;
        }
        C2021207p9 c2021207p9 = (C2021207p9) obj;
        return Intrinsics.areEqual(this.LIZ, c2021207p9.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2021207p9.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RemoveAbilityDTO(removeTarget=");
        sb.append(this.LIZ);
        sb.append(", removeIndex=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C2021207p9(String str, Integer num) {
        this.LIZ = str;
        this.LIZIZ = num;
    }
}
