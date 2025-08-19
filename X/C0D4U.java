package X;

import com.bytedance.android.shopping.api.IPdpTransitionDepend;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D4U, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D4U {
    public final Integer LIZ;
    public final String LIZIZ;
    public final IPdpTransitionDepend LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0D4U)) {
            return false;
        }
        C0D4U c0d4u = (C0D4U) obj;
        return Intrinsics.areEqual(this.LIZ, c0d4u.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0d4u.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0d4u.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0d4u.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        IPdpTransitionDepend iPdpTransitionDepend = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (iPdpTransitionDepend == null ? 0 : iPdpTransitionDepend.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PdpTransitionData(transitionViewId=");
        sb.append(this.LIZ);
        sb.append(", shareElementTransitionName=");
        sb.append(this.LIZIZ);
        sb.append(", pdpTransitionDepend=");
        sb.append(this.LIZJ);
        sb.append(", coverImgUrl=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0D4U() {
        this(null, null, null, null);
    }

    public C0D4U(Integer num, String str, IPdpTransitionDepend iPdpTransitionDepend, String str2) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = iPdpTransitionDepend;
        this.LIZLLL = str2;
    }
}
