package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fUD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1133220fUD {
    public C1133210fUC LIZ;
    public final Integer LIZIZ;
    public final String LIZJ;

    public C1133220fUD() {
        this(null, null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1133220fUD)) {
            return false;
        }
        C1133220fUD c1133220fUD = (C1133220fUD) obj;
        return Intrinsics.areEqual(this.LIZ, c1133220fUD.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1133220fUD.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1133220fUD.LIZJ);
    }

    public final int hashCode() {
        C1133210fUC c1133210fUC = this.LIZ;
        int iHashCode = (c1133210fUC == null ? 0 : c1133210fUC.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NormalizedLottieGuideData(lottieData=");
        sb.append(this.LIZ);
        sb.append(", defaultImgDrawable=");
        sb.append(this.LIZIZ);
        sb.append(", defaultImageUrl=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1133220fUD(C1133210fUC c1133210fUC, String str, int i) {
        c1133210fUC = (i & 1) != 0 ? null : c1133210fUC;
        str = (i & 4) != 0 ? null : str;
        this.LIZ = c1133210fUC;
        this.LIZIZ = null;
        this.LIZJ = str;
    }
}
