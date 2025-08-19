package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zuB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1918120zuB {

    @SerializedName("allow_mode")
    public final int LIZ;

    @SerializedName("white_nodes_list")
    public final List<String> LIZIZ;

    @SerializedName("black_nodes_list")
    public final List<String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1918120zuB)) {
            return false;
        }
        C1918120zuB c1918120zuB = (C1918120zuB) obj;
        return this.LIZ == c1918120zuB.LIZ && Intrinsics.areEqual(this.LIZIZ, c1918120zuB.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1918120zuB.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        List<String> list = this.LIZIZ;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LIZJ;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DeliveryGoodsDetailPresetSizeSettingInfo(allowMode=");
        sb.append(this.LIZ);
        sb.append(", whiteNodesList=");
        sb.append(this.LIZIZ);
        sb.append(", blackNodesList=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZJ() {
        return this.LIZIZ;
    }

    public C1918120zuB() {
        this(1, null, null);
    }

    public C1918120zuB(int i, List<String> list, List<String> list2) {
        this.LIZ = i;
        this.LIZIZ = list;
        this.LIZJ = list2;
    }
}
