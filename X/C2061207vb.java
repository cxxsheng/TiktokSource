package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07vb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2061207vb {

    @SerializedName("scene_list")
    public final List<String> LIZ;

    @SerializedName("frequency_update_cycle")
    public Integer LIZIZ;

    @SerializedName("is_logout_reset_frequency")
    public Boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2061207vb)) {
            return false;
        }
        C2061207vb c2061207vb = (C2061207vb) obj;
        return Intrinsics.areEqual(this.LIZ, c2061207vb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2061207vb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2061207vb.LIZJ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoginPanelFrequencyExtra(sceneList=");
        sb.append(this.LIZ);
        sb.append(", frequencyUpdateCycle=");
        sb.append(this.LIZIZ);
        sb.append(", isLogoutResetFrequency=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public C2061207vb() {
        this(null, null, null);
    }

    public C2061207vb(List<String> list, Integer num, Boolean bool) {
        this.LIZ = list;
        this.LIZIZ = num;
        this.LIZJ = bool;
    }
}
