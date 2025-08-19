package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jmM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1298230jmM {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final InterfaceC1297890jlo LIZLLL;
    public int LJ = 1;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1298230jmM)) {
            return false;
        }
        C1298230jmM c1298230jmM = (C1298230jmM) obj;
        return Intrinsics.areEqual(this.LIZ, c1298230jmM.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1298230jmM.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1298230jmM.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1298230jmM.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        InterfaceC1297890jlo interfaceC1297890jlo = this.LIZLLL;
        return iHashCode3 + (interfaceC1297890jlo != null ? interfaceC1297890jlo.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FullEmojiParams(sourceName=");
        sb.append(this.LIZ);
        sb.append(", conversationId=");
        sb.append(this.LIZIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZJ);
        sb.append(", callback=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1298230jmM(String str, String str2, String str3, InterfaceC1297890jlo interfaceC1297890jlo) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = interfaceC1297890jlo;
    }
}
