package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hoq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1222890hoq {
    public final String LIZ = "caijing_half_blank_detection";
    public final boolean LIZIZ = false;
    public final String LIZJ = null;
    public final float LIZLLL = 5.0f;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1222890hoq)) {
            return false;
        }
        C1222890hoq c1222890hoq = (C1222890hoq) obj;
        return Intrinsics.areEqual(this.LIZ, c1222890hoq.LIZ) && this.LIZIZ == c1222890hoq.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1222890hoq.LIZJ) && Float.compare(this.LIZLLL, c1222890hoq.LIZLLL) == 0;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String str = this.LIZJ;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Float.floatToIntBits(this.LIZLLL);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaskConfig(businessName=");
        sb.append(this.LIZ);
        sb.append(", sync=");
        sb.append(this.LIZIZ);
        sb.append(", entrance=");
        sb.append(this.LIZJ);
        sb.append(", pendingTimeout=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
