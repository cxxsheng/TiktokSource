package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Odn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C628240Odn {

    @SerializedName("eq")
    public final Integer LIZ;

    @SerializedName("effect")
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C628240Odn)) {
            return false;
        }
        C628240Odn c628240Odn = (C628240Odn) obj;
        return Intrinsics.areEqual(this.LIZ, c628240Odn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c628240Odn.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HardwareEarMonitorAudioEffectMap(eq=");
        sb.append(this.LIZ);
        sb.append(", effect=");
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

    public C628240Odn() {
        this(0, 0);
    }

    public C628240Odn(Integer num, Integer num2) {
        this.LIZ = num;
        this.LIZIZ = num2;
    }
}
