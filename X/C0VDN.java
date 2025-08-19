package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VDN, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VDN {
    public final Integer LIZJ;
    public final Integer LIZ = null;
    public final Integer LIZIZ = null;
    public final Integer LIZLLL = null;
    public final Integer LJ = null;
    public final Integer LJFF = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0VDN)) {
            return false;
        }
        C0VDN c0vdn = (C0VDN) obj;
        return Intrinsics.areEqual(this.LIZ, c0vdn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0vdn.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0vdn.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0vdn.LIZLLL) && Intrinsics.areEqual(this.LJ, c0vdn.LJ) && Intrinsics.areEqual(this.LJFF, c0vdn.LJFF);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.LJFF;
        return iHashCode5 + (num6 != null ? num6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoginCustomUIColors(cursorColor=");
        sb.append(this.LIZ);
        sb.append(", cursorDrawable=");
        sb.append(this.LIZIZ);
        sb.append(", lastLoginTagBgColor=");
        sb.append(this.LIZJ);
        sb.append(", lastLoginTagTextColor=");
        sb.append(this.LIZLLL);
        sb.append(", checkboxRes=");
        sb.append(this.LJ);
        sb.append(", loginBtnTextColor=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0VDN(Integer num) {
        this.LIZJ = num;
    }
}
