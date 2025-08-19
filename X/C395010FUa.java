package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FUa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C395010FUa {
    public final Integer LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;
    public final boolean LIZLLL;
    public final InterfaceC395120FUl LJ;

    public C395010FUa() {
        this(null, null, null, false, null, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C395010FUa)) {
            return false;
        }
        C395010FUa c395010FUa = (C395010FUa) obj;
        return Intrinsics.areEqual(this.LIZ, c395010FUa.LIZ) && Intrinsics.areEqual(this.LIZIZ, c395010FUa.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c395010FUa.LIZJ) && this.LIZLLL == c395010FUa.LIZLLL && Intrinsics.areEqual(this.LJ, c395010FUa.LJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        InterfaceC395120FUl interfaceC395120FUl = this.LJ;
        return iHashCode3 + (interfaceC395120FUl != null ? interfaceC395120FUl.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommonSubscribePanelCancelParams(code=");
        sb.append(this.LIZ);
        sb.append(", msg=");
        sb.append(this.LIZIZ);
        sb.append(", taskHashCode=");
        sb.append(this.LIZJ);
        sb.append(", timeout=");
        sb.append(this.LIZLLL);
        sb.append(", callback=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C395010FUa(Integer num, String str, Integer num2, boolean z, InterfaceC395120FUl interfaceC395120FUl, int i) {
        num = (i & 1) != 0 ? null : num;
        str = (i & 2) != 0 ? null : str;
        num2 = (i & 4) != 0 ? null : num2;
        z = (i & 8) != 0 ? false : z;
        interfaceC395120FUl = (i & 16) != 0 ? null : interfaceC395120FUl;
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = num2;
        this.LIZLLL = z;
        this.LJ = interfaceC395120FUl;
    }
}
