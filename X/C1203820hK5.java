package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hK5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1203820hK5 {
    public final String LIZ;
    public final String LIZIZ;
    public final C1202580hI5 LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;

    public C1203820hK5() {
        this(null, null, null, false, false, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1203820hK5)) {
            return false;
        }
        C1203820hK5 c1203820hK5 = (C1203820hK5) obj;
        return Intrinsics.areEqual(this.LIZ, c1203820hK5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1203820hK5.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1203820hK5.LIZJ) && this.LIZLLL == c1203820hK5.LIZLLL && this.LJ == c1203820hK5.LJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        C1202580hI5 c1202580hI5 = this.LIZJ;
        return ((((iHashCode2 + (c1202580hI5 != null ? c1202580hI5.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConversationParams(conversationId=");
        sb.append(this.LIZ);
        sb.append(", searchId=");
        sb.append(this.LIZIZ);
        sb.append(", historyExtra=");
        sb.append(this.LIZJ);
        sb.append(", fromPageConfig=");
        sb.append(this.LIZLLL);
        sb.append(", forceNewConversation=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1203820hK5(String str, String str2, C1202580hI5 c1202580hI5, boolean z, boolean z2, int i) {
        str = (i & 1) != 0 ? null : str;
        str2 = (i & 2) != 0 ? null : str2;
        c1202580hI5 = (i & 4) != 0 ? null : c1202580hI5;
        z = (i & 8) != 0 ? false : z;
        z2 = (i & 16) != 0 ? false : z2;
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = c1202580hI5;
        this.LIZLLL = z;
        this.LJ = z2;
    }
}
