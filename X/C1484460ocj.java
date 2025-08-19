package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ocj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1484460ocj {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1484460ocj)) {
            return false;
        }
        C1484460ocj c1484460ocj = (C1484460ocj) obj;
        return this.LIZ == c1484460ocj.LIZ && this.LIZIZ == c1484460ocj.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1484460ocj.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1484460ocj.LIZLLL);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveMethodFailInfo(errorCode=");
        sb.append(this.LIZ);
        sb.append(", errNo=");
        sb.append(this.LIZIZ);
        sb.append(", errorType=");
        sb.append(this.LIZJ);
        sb.append(", errorMsg=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1484460ocj(int i, int i2, String str, String str2) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = str;
        this.LIZLLL = str2;
    }
}
