package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eP3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1091580eP3 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final InterfaceC1369005Hh LIZLLL;
    public final Integer LJ;

    public C1091580eP3() {
        this(null, null, null, null, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1091580eP3)) {
            return false;
        }
        C1091580eP3 c1091580eP3 = (C1091580eP3) obj;
        return Intrinsics.areEqual(this.LIZ, c1091580eP3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1091580eP3.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1091580eP3.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1091580eP3.LIZLLL) && Intrinsics.areEqual(this.LJ, c1091580eP3.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        InterfaceC1369005Hh interfaceC1369005Hh = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (interfaceC1369005Hh == null ? 0 : interfaceC1369005Hh.hashCode())) * 31;
        Integer num = this.LJ;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BottomDeleteDialogConfig(title=");
        sb.append(this.LIZ);
        sb.append(", confirmBtnText=");
        sb.append(this.LIZIZ);
        sb.append(", cancelBtnText=");
        sb.append(this.LIZJ);
        sb.append(", callback=");
        sb.append(this.LIZLLL);
        sb.append(", style=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1091580eP3(String str, String str2, InterfaceC1369005Hh interfaceC1369005Hh, Integer num, int i) {
        str = (i & 1) != 0 ? null : str;
        str2 = (i & 2) != 0 ? null : str2;
        interfaceC1369005Hh = (i & 8) != 0 ? null : interfaceC1369005Hh;
        num = (i & 16) != 0 ? null : num;
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = null;
        this.LIZLLL = interfaceC1369005Hh;
        this.LJ = num;
    }
}
