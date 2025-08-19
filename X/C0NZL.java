package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NZL, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NZL {

    @SerializedName("data")
    public final Integer LIZ;

    @SerializedName("scope_key")
    public final String LIZIZ;

    @SerializedName("action")
    public final Integer LIZJ;

    @SerializedName("limit")
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0NZL)) {
            return false;
        }
        C0NZL c0nzl = (C0NZL) obj;
        return Intrinsics.areEqual(this.LIZ, c0nzl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0nzl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0nzl.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0nzl.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZLLL;
        return iHashCode3 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowModuleRuleDTO(period=");
        sb.append(this.LIZ);
        sb.append(", scopeKey=");
        sb.append(this.LIZIZ);
        sb.append(", action=");
        sb.append(this.LIZJ);
        sb.append(", limit=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZJ;
    }

    public final Integer LIZIZ() {
        return this.LIZLLL;
    }

    public final Integer LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public C0NZL() {
        this(null, null, null, null);
    }

    public C0NZL(Integer num, String str, Integer num2, Integer num3) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = num2;
        this.LIZLLL = num3;
    }
}
