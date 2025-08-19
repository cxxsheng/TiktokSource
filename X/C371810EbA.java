package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EbA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C371810EbA {

    @SerializedName("border_radius")
    public final List<Float> LIZ;

    @SerializedName("border_top_left_radius")
    public final Float LIZIZ;

    @SerializedName("border_top_right_radius")
    public final Float LIZJ;

    @SerializedName("border_bottom_right_radius")
    public final Float LIZLLL;

    @SerializedName("border_bottom_left_radius")
    public final Float LJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C371810EbA() {
        this(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 31, 0 == true ? 1 : 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C371810EbA)) {
            return false;
        }
        C371810EbA c371810EbA = (C371810EbA) obj;
        return Intrinsics.areEqual(this.LIZ, c371810EbA.LIZ) && Intrinsics.areEqual((Object) this.LIZIZ, (Object) c371810EbA.LIZIZ) && Intrinsics.areEqual((Object) this.LIZJ, (Object) c371810EbA.LIZJ) && Intrinsics.areEqual((Object) this.LIZLLL, (Object) c371810EbA.LIZLLL) && Intrinsics.areEqual((Object) this.LJ, (Object) c371810EbA.LJ);
    }

    public final int hashCode() {
        List<Float> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Float f = this.LIZIZ;
        int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (f3 == null ? 0 : f3.hashCode())) * 31;
        Float f4 = this.LJ;
        return iHashCode4 + (f4 != null ? f4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StdBorderVO(borderRadius=");
        sb.append(this.LIZ);
        sb.append(", borderTopLeftRadius=");
        sb.append(this.LIZIZ);
        sb.append(", borderTopRightRadius=");
        sb.append(this.LIZJ);
        sb.append(", borderBottomRightRadius=");
        sb.append(this.LIZLLL);
        sb.append(", borderBottomLeftRadius=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C371810EbA(List<Float> list, Float f, Float f2, Float f3, Float f4) {
        this.LIZ = list;
        this.LIZIZ = f;
        this.LIZJ = f2;
        this.LIZLLL = f3;
        this.LJ = f4;
    }

    public /* synthetic */ C371810EbA(List list, Float f, Float f2, Float f3, Float f4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : f, (i & 4) != 0 ? null : f2, (i & 8) != 0 ? null : f3, (i & 16) == 0 ? f4 : null);
    }
}
