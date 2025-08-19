package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FEa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C390850FEa {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C390850FEa)) {
            return false;
        }
        C390850FEa c390850FEa = (C390850FEa) obj;
        return Intrinsics.areEqual(this.LIZ, c390850FEa.LIZ) && Intrinsics.areEqual(this.LIZIZ, c390850FEa.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c390850FEa.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c390850FEa.LIZLLL) && Intrinsics.areEqual(this.LJ, c390850FEa.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UITransferDialog(uid=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", subTitle=");
        sb.append(this.LIZJ);
        sb.append(", cancelBtnText=");
        sb.append(this.LIZLLL);
        sb.append(", confirmBtnText=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C390850FEa(String str, String str2, String str3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
    }
}
