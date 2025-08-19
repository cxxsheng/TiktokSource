package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IS6, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IS6 {

    @SerializedName("color_list")
    public final List<String> LIZ;

    @SerializedName("location_list")
    public final List<Float> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0IS6)) {
            return false;
        }
        C0IS6 c0is6 = (C0IS6) obj;
        return Intrinsics.areEqual(this.LIZ, c0is6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0is6.LIZIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<Float> list2 = this.LIZIZ;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowGradientColorDTO(colorList=");
        sb.append(this.LIZ);
        sb.append(", locationList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public final List<Float> LIZIZ() {
        return this.LIZIZ;
    }

    public C0IS6() {
        this(null, null);
    }

    public C0IS6(List<String> list, List<Float> list2) {
        this.LIZ = list;
        this.LIZIZ = list2;
    }
}
