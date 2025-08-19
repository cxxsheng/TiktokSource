package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16y8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20989316y8 {
    public final Integer LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20989316y8)) {
            return false;
        }
        C20989316y8 c20989316y8 = (C20989316y8) obj;
        return Intrinsics.areEqual(this.LIZ, c20989316y8.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20989316y8.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20989316y8.LIZJ);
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
        sb.append("StreamInfoParams(biteRateKpbs=");
        sb.append(this.LIZ);
        sb.append(", resolutionWidth=");
        sb.append(this.LIZIZ);
        sb.append(", resolutionHeight=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20989316y8() {
        this(null, null, null);
    }

    public C20989316y8(Integer num, Integer num2, Integer num3) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
    }
}
