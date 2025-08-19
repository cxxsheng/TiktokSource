package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ca5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320180Ca5 {

    @SerializedName("time")
    public final List<Long> LIZ;

    @SerializedName("strength")
    public final List<Integer> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C320180Ca5)) {
            return false;
        }
        C320180Ca5 c320180Ca5 = (C320180Ca5) obj;
        return Intrinsics.areEqual(this.LIZ, c320180Ca5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c320180Ca5.LIZIZ);
    }

    public final int hashCode() {
        List<Long> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<Integer> list2 = this.LIZIZ;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VibratorData(timings=");
        sb.append(this.LIZ);
        sb.append(", amplitudes=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Integer> LIZ() {
        return this.LIZIZ;
    }

    public final List<Long> LIZIZ() {
        return this.LIZ;
    }

    public C320180Ca5(List<Long> list, List<Integer> list2) {
        this.LIZ = list;
        this.LIZIZ = list2;
    }
}
