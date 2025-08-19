package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eZY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1098090eZY {
    public final String LIZ;
    public final String LIZIZ;
    public final float LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1098090eZY)) {
            return false;
        }
        C1098090eZY c1098090eZY = (C1098090eZY) obj;
        return Intrinsics.areEqual(this.LIZ, c1098090eZY.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1098090eZY.LIZIZ) && Float.compare(this.LIZJ, c1098090eZY.LIZJ) == 0;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Float.floatToIntBits(this.LIZJ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterLeftViewBgData(rvColor=");
        sb.append(this.LIZ);
        sb.append(", placeHolderColor=");
        sb.append(this.LIZIZ);
        sb.append(", radius=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1098090eZY(String str, String str2, float f) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = f;
    }
}
