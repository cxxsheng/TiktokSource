package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fsa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2324811Fsa {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public String LJII;
    public String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2324811Fsa)) {
            return false;
        }
        C2324811Fsa c2324811Fsa = (C2324811Fsa) obj;
        return Intrinsics.areEqual(this.LIZ, c2324811Fsa.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2324811Fsa.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2324811Fsa.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2324811Fsa.LIZLLL) && Intrinsics.areEqual(this.LJ, c2324811Fsa.LJ) && Intrinsics.areEqual(this.LJFF, c2324811Fsa.LJFF) && Intrinsics.areEqual(this.LJI, c2324811Fsa.LJI);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        return ((((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SendEventData(sessionId=");
        sb.append(this.LIZ);
        sb.append(", rawQuery=");
        sb.append(this.LIZIZ);
        sb.append(", queryText=");
        sb.append(this.LIZJ);
        sb.append(", queryType=");
        sb.append(this.LIZLLL);
        sb.append(", queryTextId=");
        sb.append(this.LJ);
        sb.append(", messageId=");
        sb.append(this.LJFF);
        sb.append(", messageType=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2324811Fsa(String sessionId, String str, String str2, String str3, String str4, String messageId, String messageType) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(messageType, "messageType");
        this.LIZ = sessionId;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = messageId;
        this.LJI = messageType;
    }
}
