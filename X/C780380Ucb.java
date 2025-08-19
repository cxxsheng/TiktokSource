package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ucb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C780380Ucb {
    public final String LIZ;
    public final String LIZIZ = "";
    public final String LIZJ;
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C780380Ucb)) {
            return false;
        }
        C780380Ucb c780380Ucb = (C780380Ucb) obj;
        return Intrinsics.areEqual(this.LIZ, c780380Ucb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c780380Ucb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c780380Ucb.LIZJ) && this.LIZLLL == c780380Ucb.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DoDiggUpdateCmdEvent(aid=");
        sb.append(this.LIZ);
        sb.append(", fromPage=");
        sb.append(this.LIZIZ);
        sb.append(", eventType=");
        sb.append(this.LIZJ);
        sb.append(", isDigg=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C780380Ucb(String str, String str2, boolean z) {
        this.LIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = z;
    }
}
