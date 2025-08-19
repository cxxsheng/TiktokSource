package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14E4, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14E4 {
    public final String LIZ;
    public final Integer LIZIZ = null;
    public final Integer LIZJ;
    public final Integer LIZLLL;
    public final Integer LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14E4)) {
            return false;
        }
        C14E4 c14e4 = (C14E4) obj;
        return Intrinsics.areEqual(this.LIZ, c14e4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c14e4.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c14e4.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c14e4.LIZLLL) && Intrinsics.areEqual(this.LJ, c14e4.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LJ;
        return iHashCode4 + (num4 != null ? num4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabLandBackStyleConfig(title=");
        sb.append(this.LIZ);
        sb.append(", icon=");
        sb.append(this.LIZIZ);
        sb.append(", bottomMargin=");
        sb.append(this.LIZJ);
        sb.append(", autoFoldTime=");
        sb.append(this.LIZLLL);
        sb.append(", autoCloseTime=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C14E4(String str, Integer num, Integer num2, Integer num3) {
        this.LIZ = str;
        this.LIZJ = num;
        this.LIZLLL = num2;
        this.LJ = num3;
    }
}
