package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UiR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C784000UiR {

    @SerializedName("is_enable")
    public final boolean LIZ;

    @SerializedName("update_period")
    public final long LIZIZ;

    @SerializedName("show_rules")
    public final List<Object> LIZJ;

    @SerializedName("black_list")
    public final List<String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C784000UiR)) {
            return false;
        }
        C784000UiR c784000UiR = (C784000UiR) obj;
        return this.LIZ == c784000UiR.LIZ && this.LIZIZ == c784000UiR.LIZIZ && Intrinsics.areEqual(this.LIZJ, c784000UiR.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c784000UiR.LIZLLL);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    public final int hashCode() {
        boolean z = this.LIZ;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        long j = this.LIZIZ;
        int i = ((r0 * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        List<Object> list = this.LIZJ;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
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

    public C784000UiR() {
        this(true, 30L, null, null);
    }

    public C784000UiR(boolean z, long j, List<Object> list, List<String> list2) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = list;
        this.LIZLLL = list2;
    }
}
