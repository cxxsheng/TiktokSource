package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UiS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C784010UiS {

    @SerializedName("is_enable")
    public final boolean LIZ;

    @SerializedName("update_period")
    public final long LIZIZ;

    @SerializedName("show_rules")
    public final List<C618780O8r> LIZJ;

    @SerializedName("black_list")
    public final List<String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C784010UiS)) {
            return false;
        }
        C784010UiS c784010UiS = (C784010UiS) obj;
        return this.LIZ == c784010UiS.LIZ && this.LIZIZ == c784010UiS.LIZIZ && Intrinsics.areEqual(this.LIZJ, c784010UiS.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c784010UiS.LIZLLL);
    }

    public final int hashCode() {
        int i = this.LIZ ? 1231 : 1237;
        long j = this.LIZIZ;
        int i2 = ((i * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        List<C618780O8r> list = this.LIZJ;
        int iHashCode = (i2 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LIZLLL;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShoppingWidgetConfigModel(isEnable=");
        sb.append(this.LIZ);
        sb.append(", updatePeriod=");
        sb.append(this.LIZIZ);
        sb.append(", showRulesModel=");
        sb.append(this.LIZJ);
        sb.append(", blackList=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public C784010UiS() {
        this(true, 30L, null, null);
    }

    public C784010UiS(boolean z, long j, List<C618780O8r> list, List<String> list2) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = list;
        this.LIZLLL = list2;
    }
}
