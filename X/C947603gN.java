package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03gN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C947603gN {
    public final String LIZ = "";
    public final double LIZIZ = 10.0d;
    public final HashMap<String, Object> LIZJ = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C947603gN)) {
            return false;
        }
        C947603gN c947603gN = (C947603gN) obj;
        return Intrinsics.areEqual(this.LIZ, c947603gN.LIZ) && Double.compare(this.LIZIZ, c947603gN.LIZIZ) == 0 && Intrinsics.areEqual(this.LIZJ, c947603gN.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long jDoubleToLongBits = Double.doubleToLongBits(this.LIZIZ);
        int i = (iHashCode + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31;
        HashMap<String, Object> map = this.LIZJ;
        return i + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreCreateLynxCardData(lynxData=");
        sb.append(this.LIZ);
        sb.append(", predictHeight=");
        sb.append(this.LIZIZ);
        sb.append(", trackData=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
