package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bV0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C979950bV0 {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C979950bV0)) {
            return false;
        }
        C979950bV0 c979950bV0 = (C979950bV0) obj;
        return Intrinsics.areEqual(this.LIZ, c979950bV0.LIZ) && this.LIZIZ == c979950bV0.LIZIZ && Intrinsics.areEqual(this.LIZJ, c979950bV0.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c979950bV0.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TransParams(nearbyDiamondMessage=");
        sb.append(this.LIZ);
        sb.append(", firstPullScene=");
        sb.append(this.LIZIZ);
        sb.append(", diamondTransInfo=");
        sb.append(this.LIZJ);
        sb.append(", guideParam=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C979950bV0(String str, int i, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = str2;
        this.LIZLLL = str3;
    }
}
