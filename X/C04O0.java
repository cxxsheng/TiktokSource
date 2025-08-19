package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04O0, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04O0 {
    public Boolean LIZ;
    public Boolean LIZIZ;
    public String LIZJ;
    public String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C04O0)) {
            return false;
        }
        C04O0 c04o0 = (C04O0) obj;
        return Intrinsics.areEqual(this.LIZ, c04o0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c04o0.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c04o0.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c04o0.LIZLLL);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveActivityNodeMonitor(isOnCreateSuccess=");
        sb.append(this.LIZ);
        sb.append(", isExcRoomFragmentSuccess=");
        sb.append(this.LIZIZ);
        sb.append(", enterMethod=");
        sb.append(this.LIZJ);
        sb.append(", enterFromMerge=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C04O0() {
        Boolean bool = Boolean.FALSE;
        this(bool, bool, "", "");
    }

    public C04O0(Boolean bool, Boolean bool2, String str, String str2) {
        this.LIZ = bool;
        this.LIZIZ = bool2;
        this.LIZJ = str;
        this.LIZLLL = str2;
    }
}
