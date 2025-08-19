package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11rv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19676811rv {

    @SerializedName("avg_score")
    public final Double LIZ;

    @SerializedName("evaluation_info")
    public final C19684211t7 LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19676811rv)) {
            return false;
        }
        C19676811rv c19676811rv = (C19676811rv) obj;
        return Intrinsics.areEqual((Object) this.LIZ, (Object) c19676811rv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19676811rv.LIZIZ);
    }

    public final int hashCode() {
        Double d = this.LIZ;
        int iHashCode = (d == null ? 0 : d.hashCode()) * 31;
        C19684211t7 c19684211t7 = this.LIZIZ;
        return iHashCode + (c19684211t7 != null ? c19684211t7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TitleScoreInfoData(avgScore=");
        sb.append(this.LIZ);
        sb.append(", evaluationInfo=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Double LIZ() {
        return this.LIZ;
    }

    public final C19684211t7 LIZIZ() {
        return this.LIZIZ;
    }

    public C19676811rv() {
        this(null, null);
    }

    public C19676811rv(Double d, C19684211t7 c19684211t7) {
        this.LIZ = d;
        this.LIZIZ = c19684211t7;
    }
}
