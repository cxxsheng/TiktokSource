package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tSF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1670160tSF {
    public final boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1670160tSF)) {
            return false;
        }
        C1670160tSF c1670160tSF = (C1670160tSF) obj;
        return this.LIZ == c1670160tSF.LIZ && Intrinsics.areEqual(this.LIZIZ, c1670160tSF.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1670160tSF.LIZJ);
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
        sb.append("contentId=");
        sb.append(this.LIZIZ);
        sb.append(", parentContentId=");
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }

    public C1670160tSF(boolean z, String str, String str2) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
