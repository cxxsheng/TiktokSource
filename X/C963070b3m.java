package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b3m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963070b3m {

    @SerializedName("gradient_colors")
    public List<String> LIZ;

    @SerializedName("gradient_start")
    public List<Float> LIZIZ;

    @SerializedName("gradient_end")
    public List<Float> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C963070b3m)) {
            return false;
        }
        C963070b3m c963070b3m = (C963070b3m) obj;
        return Intrinsics.areEqual(this.LIZ, c963070b3m.LIZ) && Intrinsics.areEqual(this.LIZIZ, c963070b3m.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c963070b3m.LIZJ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<Float> list2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Float> list3 = this.LIZJ;
        return iHashCode2 + (list3 != null ? list3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CapsuleGradient(gradientColors=");
        sb.append(this.LIZ);
        sb.append(", gradientStart=");
        sb.append(this.LIZIZ);
        sb.append(", gradientEnd=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public final List<Float> LIZIZ() {
        return this.LIZJ;
    }

    public final List<Float> LIZJ() {
        return this.LIZIZ;
    }

    public C963070b3m() {
        this(null, null, null);
    }

    public C963070b3m(List<String> list, List<Float> list2, List<Float> list3) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = list3;
    }
}
