package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1042, reason: invalid class name */
/* loaded from: classes33.dex */
public final class AnonymousClass1042 {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final AnonymousClass1041 LIZLLL;
    public final C414070G5i LJ;
    public final boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass1042)) {
            return false;
        }
        AnonymousClass1042 anonymousClass1042 = (AnonymousClass1042) obj;
        return Intrinsics.areEqual(this.LIZ, anonymousClass1042.LIZ) && this.LIZIZ == anonymousClass1042.LIZIZ && Intrinsics.areEqual(this.LIZJ, anonymousClass1042.LIZJ) && Intrinsics.areEqual(this.LIZLLL, anonymousClass1042.LIZLLL) && Intrinsics.areEqual(this.LJ, anonymousClass1042.LJ) && this.LJFF == anonymousClass1042.LJFF;
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31;
        AnonymousClass1041 anonymousClass1041 = this.LIZLLL;
        int iHashCode2 = (iHashCode + (anonymousClass1041 == null ? 0 : anonymousClass1041.hashCode())) * 31;
        C414070G5i c414070G5i = this.LJ;
        return ((iHashCode2 + (c414070G5i != null ? c414070G5i.hashCode() : 0)) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabInfoForClient(tabId=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", tabName=");
        sb.append(this.LIZJ);
        sb.append(", tabData=");
        sb.append(this.LIZLLL);
        sb.append(", videoTab=");
        sb.append(this.LJ);
        sb.append(", isSelect=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public AnonymousClass1042(String tabId, int i, String tabName, AnonymousClass1041 anonymousClass1041, C414070G5i c414070G5i, boolean z) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        this.LIZ = tabId;
        this.LIZIZ = i;
        this.LIZJ = tabName;
        this.LIZLLL = anonymousClass1041;
        this.LJ = c414070G5i;
        this.LJFF = z;
    }
}
