package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01L9, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01L9 {
    public final String LIZ = null;
    public final String LIZIZ = null;
    public final String LIZJ = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01L9)) {
            return false;
        }
        C01L9 c01l9 = (C01L9) obj;
        return Intrinsics.areEqual(this.LIZ, c01l9.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01l9.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c01l9.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GlobalConfig(ab_result=");
        sb.append(this.LIZ);
        sb.append(", address_info=");
        sb.append(this.LIZIZ);
        sb.append(", common_info=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
