package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11oU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19655511oU implements InterfaceC673990QPa {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final Boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19655511oU)) {
            return false;
        }
        C19655511oU c19655511oU = (C19655511oU) obj;
        return Intrinsics.areEqual(this.LIZ, c19655511oU.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19655511oU.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19655511oU.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19655511oU.LIZLLL) && Intrinsics.areEqual(this.LJ, c19655511oU.LJ) && Intrinsics.areEqual(this.LJFF, c19655511oU.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.LJFF;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameCommentTabProps(tabId=");
        sb.append(this.LIZ);
        sb.append(", tabName=");
        sb.append(this.LIZIZ);
        sb.append(", gameId=");
        sb.append(this.LIZJ);
        sb.append(", gameName=");
        sb.append(this.LIZLLL);
        sb.append(", packageName=");
        sb.append(this.LJ);
        sb.append(", enableInternalEntrance=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19655511oU(String tabId, String tabName, String str, String str2, String str3, Boolean bool) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        this.LIZ = tabId;
        this.LIZIZ = tabName;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = bool;
    }
}
