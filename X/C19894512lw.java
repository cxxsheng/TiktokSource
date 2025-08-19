package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12lw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19894512lw {

    @SerializedName("delay_time")
    public final int LIZ;

    @SerializedName("set_list")
    public final List<Integer> LIZIZ;

    @SerializedName("recover_list")
    public final List<Integer> LIZJ;

    @SerializedName("enable_cold_start")
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19894512lw)) {
            return false;
        }
        C19894512lw c19894512lw = (C19894512lw) obj;
        return this.LIZ == c19894512lw.LIZ && Intrinsics.areEqual(this.LIZIZ, c19894512lw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19894512lw.LIZJ) && this.LIZLLL == c19894512lw.LIZLLL;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        List<Integer> list = this.LIZIZ;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<Integer> list2 = this.LIZJ;
        return ((iHashCode + (list2 != null ? list2.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConfigPolicy(delaySet=");
        sb.append(this.LIZ);
        sb.append(", setList=");
        sb.append(this.LIZIZ);
        sb.append(", recoverList=");
        sb.append(this.LIZJ);
        sb.append(", enableColdStart=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZLLL;
    }

    public final List<Integer> LIZJ() {
        return this.LIZJ;
    }

    public final List<Integer> LIZLLL() {
        return this.LIZIZ;
    }

    public C19894512lw() {
        this(0, null, null, true);
    }

    public C19894512lw(int i, List<Integer> list, List<Integer> list2, boolean z) {
        this.LIZ = i;
        this.LIZIZ = list;
        this.LIZJ = list2;
        this.LIZLLL = z;
    }
}
