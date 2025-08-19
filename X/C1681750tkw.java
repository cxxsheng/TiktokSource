package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tkw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1681750tkw {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("top_edge_height")
    public final int LIZIZ;

    @SerializedName("bottom_edge_height")
    public final int LIZJ;

    @SerializedName("dynamic_height")
    public final int LIZLLL;

    @SerializedName("page_list")
    public final List<String> LJ;

    @SerializedName("depend_on_hand")
    public final boolean LJFF;

    @SerializedName("edge_width")
    public final int LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1681750tkw)) {
            return false;
        }
        C1681750tkw c1681750tkw = (C1681750tkw) obj;
        return this.LIZ == c1681750tkw.LIZ && this.LIZIZ == c1681750tkw.LIZIZ && this.LIZJ == c1681750tkw.LIZJ && this.LIZLLL == c1681750tkw.LIZLLL && Intrinsics.areEqual(this.LJ, c1681750tkw.LJ) && this.LJFF == c1681750tkw.LJFF && this.LJI == c1681750tkw.LJI;
    }

    public final int hashCode() {
        int i = ((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        List<String> list = this.LJ;
        return ((((i + (list == null ? 0 : list.hashCode())) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + this.LJI;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SeekBarSystemExclusionAbConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", topEdgeHeight=");
        sb.append(this.LIZIZ);
        sb.append(", bottomEdgeHeight=");
        sb.append(this.LIZJ);
        sb.append(", dynamicHeight=");
        sb.append(this.LIZLLL);
        sb.append(", pageList=");
        sb.append(this.LJ);
        sb.append(", dependOnHand=");
        sb.append(this.LJFF);
        sb.append(", edgeWidth=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LJFF;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LJI;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public final List<String> LJFF() {
        return this.LJ;
    }

    public final int LJI() {
        return this.LIZIZ;
    }

    public C1681750tkw() {
        this(0, 58, 48, 0, new ArrayList(), false, 18);
    }

    public C1681750tkw(int i, int i2, int i3, int i4, List<String> list, boolean z, int i5) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = list;
        this.LJFF = z;
        this.LJI = i5;
    }
}
