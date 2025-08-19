package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AQU, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AQU {
    public final Integer LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0AQU)) {
            return false;
        }
        C0AQU c0aqu = (C0AQU) obj;
        return Intrinsics.areEqual(this.LIZ, c0aqu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0aqu.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0aqu.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0aqu.LIZLLL) && Intrinsics.areEqual(this.LJ, c0aqu.LJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GiftSendBtnVO(type=");
        sb.append(this.LIZ);
        sb.append(", text=");
        sb.append(this.LIZIZ);
        sb.append(", icon=");
        sb.append(this.LIZJ);
        sb.append(", bgColor=");
        sb.append(this.LIZLLL);
        sb.append(", textColor=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0AQU(Integer num, String str, String str2, String str3, String str4) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
    }
}
