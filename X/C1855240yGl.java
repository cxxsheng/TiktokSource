package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yGl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1855240yGl extends AbstractC1855430yH4 {
    public final Boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1855240yGl() {
        String str = null;
        this(str, str, str, str, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1855240yGl)) {
            return false;
        }
        C1855240yGl c1855240yGl = (C1855240yGl) obj;
        return Intrinsics.areEqual(this.LIZ, c1855240yGl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1855240yGl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1855240yGl.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1855240yGl.LIZLLL) && Intrinsics.areEqual(this.LJ, c1855240yGl.LJ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IncentiveChatIndicatorDynamicData(isEstablished=");
        sb.append(this.LIZ);
        sb.append(", coldStartServerData=");
        sb.append(this.LIZIZ);
        sb.append(", enterChatServerData=");
        sb.append(this.LIZJ);
        sb.append(", byteSyncServerData=");
        sb.append(this.LIZLLL);
        sb.append(", commandMessageServerData=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1855240yGl(Boolean bool, String str, String str2, String str3, String str4) {
        this.LIZ = bool;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
    }

    public /* synthetic */ C1855240yGl(String str, String str2, String str3, String str4, int i) {
        this((Boolean) null, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4);
    }
}
