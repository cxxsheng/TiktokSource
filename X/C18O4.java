package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18O4, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18O4 {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;

    public C18O4() {
        this(null, null, 0, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18O4)) {
            return false;
        }
        C18O4 c18o4 = (C18O4) obj;
        return Intrinsics.areEqual(this.LIZ, c18o4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c18o4.LIZIZ) && this.LIZJ == c18o4.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RequestPreloadParams(ugRewardInfo=");
        sb.append(this.LIZ);
        sb.append(", nextRewardTaskKey=");
        sb.append(this.LIZIZ);
        sb.append(", needOneStageAmount=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C18O4(String str, String str2, int i, int i2) {
        str = (i2 & 1) != 0 ? null : str;
        str2 = (i2 & 2) != 0 ? null : str2;
        i = (i2 & 4) != 0 ? 0 : i;
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
    }
}
