package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NkP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C606860NkP {

    @SerializedName("id")
    public final Integer LIZ;

    @SerializedName("name")
    public final String LIZIZ;

    @SerializedName("is_checked")
    public final Boolean LIZJ;

    @SerializedName("tooltip")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C606860NkP)) {
            return false;
        }
        C606860NkP c606860NkP = (C606860NkP) obj;
        return Intrinsics.areEqual(this.LIZ, c606860NkP.LIZ) && Intrinsics.areEqual(this.LIZIZ, c606860NkP.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c606860NkP.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c606860NkP.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterTypeDTO(id=");
        sb.append(this.LIZ);
        sb.append(", name=");
        sb.append(this.LIZIZ);
        sb.append(", isChecked=");
        sb.append(this.LIZJ);
        sb.append(", toolTip=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final Boolean LIZLLL() {
        return this.LIZJ;
    }

    public C606860NkP(Integer num, String str, Boolean bool, String str2) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = bool;
        this.LIZLLL = str2;
    }
}
