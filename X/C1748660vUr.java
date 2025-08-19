package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vUr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1748660vUr {

    @SerializedName("min")
    public final Integer LIZ;

    @SerializedName("max")
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1748660vUr)) {
            return false;
        }
        C1748660vUr c1748660vUr = (C1748660vUr) obj;
        return Intrinsics.areEqual(this.LIZ, c1748660vUr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1748660vUr.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMIncentiveGroupSizeLimit(min=");
        sb.append(this.LIZ);
        sb.append(", max=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public C1748660vUr() {
        this(null, null);
    }

    public C1748660vUr(Integer num, Integer num2) {
        this.LIZ = num;
        this.LIZIZ = num2;
    }
}
