package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fYV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1135880fYV {
    public final C1135700fYD LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1135880fYV)) {
            return false;
        }
        C1135880fYV c1135880fYV = (C1135880fYV) obj;
        return Intrinsics.areEqual(this.LIZ, c1135880fYV.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1135880fYV.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1135880fYV.LIZJ) && this.LIZLLL == c1135880fYV.LIZLLL && this.LJ == c1135880fYV.LJ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        return ((((iHashCode2 + (num2 != null ? num2.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LottieAnimationData(lottieResource=");
        sb.append(this.LIZ);
        sb.append(", delay=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1135880fYV(C1135700fYD lottieResource, Integer num, int i) {
        Integer num2;
        boolean z;
        if ((i & 2) != 0) {
            num2 = 0;
        } else {
            num2 = null;
        }
        num = (i & 4) != 0 ? 0 : num;
        if ((i & 16) != 0) {
            z = true;
        } else {
            z = false;
        }
        Intrinsics.checkNotNullParameter(lottieResource, "lottieResource");
        this.LIZ = lottieResource;
        this.LIZIZ = num2;
        this.LIZJ = num;
        this.LIZLLL = false;
        this.LJ = z;
    }
}
