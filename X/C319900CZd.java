package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CZd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319900CZd {

    @SerializedName("ec_search_gson_adapter_opt")
    public final Integer LIZ;

    @SerializedName("ec_search_gson_class_loader_opt")
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319900CZd)) {
            return false;
        }
        C319900CZd c319900CZd = (C319900CZd) obj;
        return Intrinsics.areEqual(this.LIZ, c319900CZd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c319900CZd.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchGsonConfig(adapterEnable=");
        sb.append(this.LIZ);
        sb.append(", reflectEnable=");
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

    public C319900CZd() {
        this(0, 0);
    }

    public C319900CZd(Integer num, Integer num2) {
        this.LIZ = num;
        this.LIZIZ = num2;
    }
}
