package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CYC, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CYC {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CYC)) {
            return false;
        }
        C0CYC c0cyc = (C0CYC) obj;
        return Intrinsics.areEqual(this.LIZ, c0cyc.LIZ) && this.LIZIZ == c0cyc.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0cyc.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0cyc.LIZLLL) && Intrinsics.areEqual(this.LJ, c0cyc.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChatCellInteractionParams(uid=");
        sb.append(this.LIZ);
        sb.append(", cellOrder=");
        sb.append(this.LIZIZ);
        sb.append(", conversationId=");
        sb.append(this.LIZJ);
        sb.append(", chatType=");
        sb.append(this.LIZLLL);
        sb.append(", confName=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CYC() {
        this(null, 0, null, null, null);
    }

    public C0CYC(String str, int i, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
    }
}
