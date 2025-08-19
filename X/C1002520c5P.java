package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c5P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1002520c5P {
    public final boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1002520c5P)) {
            return false;
        }
        C1002520c5P c1002520c5P = (C1002520c5P) obj;
        return this.LIZ == c1002520c5P.LIZ && Intrinsics.areEqual(this.LIZIZ, c1002520c5P.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1002520c5P.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CheckMockImageParam(isCacheRender=");
        sb.append(this.LIZ);
        sb.append(", dataId=");
        sb.append(this.LIZIZ);
        sb.append(", fileName=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1002520c5P(boolean z, String str, String str2) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
