package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.126g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197431126g extends AnonymousClass1292 {
    public final Integer LIZ;
    public final Long LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C197431126g)) {
            return false;
        }
        C197431126g c197431126g = (C197431126g) obj;
        return Intrinsics.areEqual(this.LIZ, c197431126g.LIZ) && Intrinsics.areEqual(this.LIZIZ, c197431126g.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c197431126g.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c197431126g.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZLLL;
        return iHashCode3 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QueueStateUpdate(ranking=");
        sb.append(this.LIZ);
        sb.append(", waitingTime=");
        sb.append(this.LIZIZ);
        sb.append(", rankTotal=");
        sb.append(this.LIZJ);
        sb.append(", surpass=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C197431126g(Integer num, Integer num2, Integer num3, Long l) {
        this.LIZ = num;
        this.LIZIZ = l;
        this.LIZJ = num2;
        this.LIZLLL = num3;
    }
}
