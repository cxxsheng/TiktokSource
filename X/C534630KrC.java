package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KrC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C534630KrC {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    /* JADX WARN: Illegal instructions before constructor call */
    public C534630KrC() {
        String str = null;
        this(str, str, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C534630KrC)) {
            return false;
        }
        C534630KrC c534630KrC = (C534630KrC) obj;
        return Intrinsics.areEqual(this.LIZ, c534630KrC.LIZ) && Intrinsics.areEqual(this.LIZIZ, c534630KrC.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c534630KrC.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c534630KrC.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Names(name=");
        sb.append(this.LIZ);
        sb.append(", nameF=");
        sb.append(this.LIZIZ);
        sb.append(", asciName=");
        sb.append(this.LIZJ);
        sb.append(", localID=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C534630KrC(String str, String str2, int i) {
        this((i & 1) != 0 ? null : str, null, (i & 4) != 0 ? null : str2, null);
    }

    public C534630KrC(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
