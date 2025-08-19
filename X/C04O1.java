package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04O1, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04O1 {
    public final Boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C04O1)) {
            return false;
        }
        C04O1 c04o1 = (C04O1) obj;
        return Intrinsics.areEqual(this.LIZ, c04o1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c04o1.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c04o1.LIZJ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveActivityStartNodeMonitor(isStartSuccess=");
        sb.append(this.LIZ);
        sb.append(", enterMethod=");
        sb.append(this.LIZIZ);
        sb.append(", enterFromMerge=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C04O1(Boolean bool, String str, String str2) {
        this.LIZ = bool;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
