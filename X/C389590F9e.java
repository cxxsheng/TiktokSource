package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F9e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C389590F9e {
    public final Integer LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;
    public final boolean LIZLLL;
    public final InterfaceC389730F9s LJ;

    public C389590F9e() {
        this(null, null, null, false, null, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C389590F9e)) {
            return false;
        }
        C389590F9e c389590F9e = (C389590F9e) obj;
        return Intrinsics.areEqual(this.LIZ, c389590F9e.LIZ) && Intrinsics.areEqual(this.LIZIZ, c389590F9e.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c389590F9e.LIZJ) && this.LIZLLL == c389590F9e.LIZLLL && Intrinsics.areEqual(this.LJ, c389590F9e.LJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        InterfaceC389730F9s interfaceC389730F9s = this.LJ;
        return iHashCode3 + (interfaceC389730F9s != null ? interfaceC389730F9s.hashCode() : 0);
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

    public C389590F9e(Integer num, String str, Integer num2, boolean z, InterfaceC389730F9s interfaceC389730F9s, int i) {
        num = (i & 1) != 0 ? null : num;
        str = (i & 2) != 0 ? null : str;
        num2 = (i & 4) != 0 ? null : num2;
        z = (i & 8) != 0 ? false : z;
        interfaceC389730F9s = (i & 16) != 0 ? null : interfaceC389730F9s;
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = num2;
        this.LIZLLL = z;
        this.LJ = interfaceC389730F9s;
    }
}
