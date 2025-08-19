package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UVD, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UVD {

    @SerializedName("enable")
    public final Boolean LIZ;

    @SerializedName("sampling")
    public final int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UVD)) {
            return false;
        }
        C0UVD c0uvd = (C0UVD) obj;
        return Intrinsics.areEqual(this.LIZ, c0uvd.LIZ) && this.LIZIZ == c0uvd.LIZIZ;
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        return ((bool == null ? 0 : bool.hashCode()) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GoodsDetailParamsValidatorStrategy(enable=");
        sb.append(this.LIZ);
        sb.append(", sampling=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C0UVD() {
        this(Boolean.FALSE, 0);
    }

    public C0UVD(Boolean bool, int i) {
        this.LIZ = bool;
        this.LIZIZ = i;
    }
}
