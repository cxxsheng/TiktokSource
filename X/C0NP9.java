package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NP9, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NP9 {

    @SerializedName("section_style")
    public final C0NPA LIZ;

    @SerializedName("items")
    public final List<C606960NkZ> LIZIZ;

    @SerializedName("split_config_type")
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0NP9)) {
            return false;
        }
        C0NP9 c0np9 = (C0NP9) obj;
        return Intrinsics.areEqual(this.LIZ, c0np9.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0np9.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0np9.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        List<C606960NkZ> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.LIZJ;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowSectionDTO(sectionStyleData=");
        sb.append(this.LIZ);
        sb.append(", items=");
        sb.append(this.LIZIZ);
        sb.append(", splitConfigType=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C606960NkZ> LIZ() {
        return this.LIZIZ;
    }

    public final C0NPA LIZIZ() {
        return this.LIZ;
    }

    public final Integer LIZJ() {
        return this.LIZJ;
    }

    public C0NP9(C0NPA sectionStyleData, List<C606960NkZ> list, Integer num) {
        Intrinsics.checkNotNullParameter(sectionStyleData, "sectionStyleData");
        this.LIZ = sectionStyleData;
        this.LIZIZ = list;
        this.LIZJ = num;
    }
}
