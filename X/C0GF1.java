package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GF1, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GF1 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0GF1)) {
            return false;
        }
        C0GF1 c0gf1 = (C0GF1) obj;
        return Intrinsics.areEqual(this.LIZ, c0gf1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0gf1.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0gf1.LIZJ) && this.LIZLLL == c0gf1.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageDetectResultData(stickerId=");
        sb.append(this.LIZ);
        sb.append(", imagePath=");
        sb.append(this.LIZIZ);
        sb.append(", scanAlgorithm=");
        sb.append(this.LIZJ);
        sb.append(", scanResult=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0GF1(String str, String str2, String str3, boolean z) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = z;
    }
}
