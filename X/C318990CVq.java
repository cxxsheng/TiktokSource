package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CVq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C318990CVq {
    public final Integer LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C318990CVq)) {
            return false;
        }
        C318990CVq c318990CVq = (C318990CVq) obj;
        return Intrinsics.areEqual(this.LIZ, c318990CVq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c318990CVq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c318990CVq.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZJ;
        return iHashCode2 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicCoverDominantColorModel(detailBgColor=");
        sb.append(this.LIZ);
        sb.append(", coverShaderColor=");
        sb.append(this.LIZIZ);
        sb.append(", coverBorderColor=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C318990CVq(Integer num, Integer num2, Integer num3) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
    }
}
