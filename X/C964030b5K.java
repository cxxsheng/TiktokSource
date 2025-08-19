package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b5K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964030b5K implements InterfaceC966000b8V {

    @SerializedName("enable")
    public final Boolean LIZ;

    @SerializedName("bottom_tab_style_type")
    public final Integer LIZIZ;

    @SerializedName("gear_config")
    public final List<C969530bEC> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C964030b5K)) {
            return false;
        }
        C964030b5K c964030b5K = (C964030b5K) obj;
        return Intrinsics.areEqual(this.LIZ, c964030b5K.LIZ) && Intrinsics.areEqual(this.LIZIZ, c964030b5K.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c964030b5K.LIZJ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        List<C969530bEC> list = this.LIZJ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HomePageUIConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", bottomTabStyleType=");
        sb.append(this.LIZIZ);
        sb.append(", gearConfig=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZ;
    }

    public final List<C969530bEC> LIZJ() {
        return this.LIZJ;
    }

    public C964030b5K() {
        this(Boolean.FALSE, 0, null);
    }

    @Override // X.InterfaceC966000b8V
    public final boolean isValid() {
        return C965990b8U.LIZ(this.LIZ, this.LIZJ);
    }

    public C964030b5K(Boolean bool, Integer num, List<C969530bEC> list) {
        this.LIZ = bool;
        this.LIZIZ = num;
        this.LIZJ = list;
    }
}
