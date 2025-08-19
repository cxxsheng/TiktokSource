package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dbk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2263411Dbk {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2263411Dbk)) {
            return false;
        }
        C2263411Dbk c2263411Dbk = (C2263411Dbk) obj;
        return Intrinsics.areEqual(this.LIZ, c2263411Dbk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2263411Dbk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2263411Dbk.LIZJ) && this.LIZLLL == c2263411Dbk.LIZLLL && this.LJ == c2263411Dbk.LJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return ((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProfileBugMonitorParams(headerUid=");
        sb.append(this.LIZ);
        sb.append(", contentUid=");
        sb.append(this.LIZIZ);
        sb.append(", from=");
        sb.append(this.LIZJ);
        sb.append(", isSelf=");
        sb.append(this.LIZLLL);
        sb.append(", tabId=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2263411Dbk(String str, String str2, String str3, boolean z, int i) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = z;
        this.LJ = i;
    }
}
