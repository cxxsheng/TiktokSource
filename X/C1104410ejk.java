package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ejk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1104410ejk {

    @SerializedName("video_type")
    public List<String> LIZ;

    @SerializedName("page")
    public List<String> LIZIZ;

    @SerializedName("host_info")
    public final C1104450ejo LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1104410ejk)) {
            return false;
        }
        C1104410ejk c1104410ejk = (C1104410ejk) obj;
        return Intrinsics.areEqual(this.LIZ, c1104410ejk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1104410ejk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1104410ejk.LIZJ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        C1104450ejo c1104450ejo = this.LIZJ;
        return iHashCode2 + (c1104450ejo != null ? c1104450ejo.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RuleData(video_type=");
        sb.append(this.LIZ);
        sb.append(", page=");
        sb.append(this.LIZIZ);
        sb.append(", host_info=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1104450ejo LIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZ;
    }

    public C1104410ejk() {
        this(null, null, null);
    }

    public C1104410ejk(List<String> list, List<String> list2, C1104450ejo c1104450ejo) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = c1104450ejo;
    }
}
