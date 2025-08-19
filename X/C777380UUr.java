package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UUr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C777380UUr {

    @SerializedName("ec_search_location_address_opt")
    public final Integer LIZ;

    @SerializedName("ec_search_pre_init_config")
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C777380UUr)) {
            return false;
        }
        C777380UUr c777380UUr = (C777380UUr) obj;
        return Intrinsics.areEqual(this.LIZ, c777380UUr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c777380UUr.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchOptConfig(locationEnable=");
        sb.append(this.LIZ);
        sb.append(", preInitEnable=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public C777380UUr() {
        this(0, 0);
    }

    public C777380UUr(Integer num, Integer num2) {
        this.LIZ = num;
        this.LIZIZ = num2;
    }
}
