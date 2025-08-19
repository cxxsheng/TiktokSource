package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07wy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2069707wy {

    @SerializedName("ec_doframe_opt_strategy")
    public final Integer LIZ;

    @SerializedName("ec_doframe_opt_scene")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2069707wy)) {
            return false;
        }
        C2069707wy c2069707wy = (C2069707wy) obj;
        return Intrinsics.areEqual(this.LIZ, c2069707wy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2069707wy.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchDoFrameBalanceConfig(strategy=");
        sb.append(this.LIZ);
        sb.append(", scene=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public C2069707wy() {
        this(0, "");
    }

    public C2069707wy(Integer num, String str) {
        this.LIZ = num;
        this.LIZIZ = str;
    }
}
