package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07wF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2065207wF {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("is_need_kick")
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2065207wF)) {
            return false;
        }
        C2065207wF c2065207wF = (C2065207wF) obj;
        return Intrinsics.areEqual(this.LIZ, c2065207wF.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2065207wF.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SpamConfig(text=");
        sb.append(this.LIZ);
        sb.append(", isNeedKick=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public C2065207wF() {
        this(null, null);
    }

    public C2065207wF(String str, Integer num) {
        this.LIZ = str;
        this.LIZIZ = num;
    }
}
