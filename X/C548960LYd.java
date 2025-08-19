package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LYd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C548960LYd {

    @SerializedName("trigger_list")
    public final List<String> LIZ;

    @SerializedName("interface_list")
    public final List<String> LIZIZ;

    @SerializedName("fetch_interval")
    public final Integer LIZJ;

    @SerializedName("period_limit")
    public final C1994507kq LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C548960LYd)) {
            return false;
        }
        C548960LYd c548960LYd = (C548960LYd) obj;
        return Intrinsics.areEqual(this.LIZ, c548960LYd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c548960LYd.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c548960LYd.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c548960LYd.LIZLLL);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        C1994507kq c1994507kq = this.LIZLLL;
        return iHashCode3 + (c1994507kq != null ? c1994507kq.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HomeCombineFrequencyConfig(triggerList=");
        sb.append(this.LIZ);
        sb.append(", interfaceList=");
        sb.append(this.LIZIZ);
        sb.append(", fetchIntervalSec=");
        sb.append(this.LIZJ);
        sb.append(", periodLimit=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public final C1994507kq LIZJ() {
        return this.LIZLLL;
    }

    public final List<String> LIZLLL() {
        return this.LIZ;
    }

    public C548960LYd() {
        this(null, null, null, null);
    }

    public C548960LYd(List<String> list, List<String> list2, Integer num, C1994507kq c1994507kq) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = num;
        this.LIZLLL = c1994507kq;
    }
}
