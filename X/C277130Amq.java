package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Amq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C277130Amq {
    public final boolean LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C277130Amq)) {
            return false;
        }
        C277130Amq c277130Amq = (C277130Amq) obj;
        return this.LIZ == c277130Amq.LIZ && this.LIZIZ == c277130Amq.LIZIZ && Intrinsics.areEqual(this.LIZJ, c277130Amq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c277130Amq.LIZLLL) && Intrinsics.areEqual(this.LJ, c277130Amq.LJ);
    }

    public final int hashCode() {
        int iHashCode = (((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31;
        String str = this.LIZLLL;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InnerDrawData(isDraw=");
        sb.append(this.LIZ);
        sb.append(", drawType=");
        sb.append(this.LIZIZ);
        sb.append(", url=");
        sb.append(this.LIZJ);
        sb.append(", reqFromSetting=");
        sb.append(this.LIZLLL);
        sb.append(", sourceKey=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C277130Amq() {
        this(false, 0, "", null, "");
    }

    public C277130Amq(boolean z, int i, String url, String str, String sourceKey) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(sourceKey, "sourceKey");
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = url;
        this.LIZLLL = str;
        this.LJ = sourceKey;
    }
}
