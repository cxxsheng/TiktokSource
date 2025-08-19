package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zm4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1913090zm4 {

    @SerializedName("skeleton_y")
    public final int LIZ;

    @SerializedName("skeleton_corner")
    public final int LIZIZ;

    @SerializedName("skeleton_background_color")
    public final List<String> LIZJ;

    @SerializedName("item_corner")
    public final int LIZLLL;

    @SerializedName("item_color")
    public final List<String> LJ;

    @SerializedName("items")
    public final List<C1913060zm1> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1913090zm4)) {
            return false;
        }
        C1913090zm4 c1913090zm4 = (C1913090zm4) obj;
        return this.LIZ == c1913090zm4.LIZ && this.LIZIZ == c1913090zm4.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1913090zm4.LIZJ) && this.LIZLLL == c1913090zm4.LIZLLL && Intrinsics.areEqual(this.LJ, c1913090zm4.LJ) && Intrinsics.areEqual(this.LJFF, c1913090zm4.LJFF);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        List<String> list = this.LIZJ;
        int iHashCode = (((i + (list == null ? 0 : list.hashCode())) * 31) + this.LIZLLL) * 31;
        List<String> list2 = this.LJ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<C1913060zm1> list3 = this.LJFF;
        return iHashCode2 + (list3 != null ? list3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiSkeletonModel(skeletonY=");
        sb.append(this.LIZ);
        sb.append(", skeletonCorner=");
        sb.append(this.LIZIZ);
        sb.append(", skeletonBgColor=");
        sb.append(this.LIZJ);
        sb.append(", itemCorner=");
        sb.append(this.LIZLLL);
        sb.append(", itemBgColor=");
        sb.append(this.LJ);
        sb.append(", skeletonItemModels=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LJ;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final List<String> LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public final List<C1913060zm1> LJ() {
        return this.LJFF;
    }

    public final int LJFF() {
        return this.LIZ;
    }

    public C1913090zm4() {
        this(0, 0, null, 0, null, null);
    }

    public C1913090zm4(int i, int i2, List<String> list, int i3, List<String> list2, List<C1913060zm1> list3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = list;
        this.LIZLLL = i3;
        this.LJ = list2;
        this.LJFF = list3;
    }
}
