package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f1d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1115500f1d {

    @SerializedName("continue_type")
    public final Integer LIZ;

    @SerializedName("popup_show_order")
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1115500f1d)) {
            return false;
        }
        C1115500f1d c1115500f1d = (C1115500f1d) obj;
        return Intrinsics.areEqual(this.LIZ, c1115500f1d.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1115500f1d.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ContinueStrategy(continue_type=");
        sb.append(this.LIZ);
        sb.append(", popup_show_order=");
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

    public C1115500f1d() {
        this(null, null);
    }

    public C1115500f1d(Integer num, Integer num2) {
        this.LIZ = num;
        this.LIZIZ = num2;
    }
}
