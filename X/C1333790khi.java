package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0khi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1333790khi {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final InterfaceC1462190o2o LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1333790khi)) {
            return false;
        }
        C1333790khi c1333790khi = (C1333790khi) obj;
        return Intrinsics.areEqual(this.LIZ, c1333790khi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1333790khi.LIZIZ) && this.LIZJ == c1333790khi.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1333790khi.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        InterfaceC1462190o2o interfaceC1462190o2o = this.LIZLLL;
        return iHashCode + (interfaceC1462190o2o == null ? 0 : interfaceC1462190o2o.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiniAppChooseStartParameter(clickSource=");
        sb.append(this.LIZ);
        sb.append(", liveType=");
        sb.append(this.LIZIZ);
        sb.append(", supportTalent=");
        sb.append(this.LIZJ);
        sb.append(", miniAppOuterHelper=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1333790khi(String clickSource, String liveType, boolean z, InterfaceC1462190o2o interfaceC1462190o2o) {
        Intrinsics.checkNotNullParameter(clickSource, "clickSource");
        Intrinsics.checkNotNullParameter(liveType, "liveType");
        this.LIZ = clickSource;
        this.LIZIZ = liveType;
        this.LIZJ = z;
        this.LIZLLL = interfaceC1462190o2o;
    }
}
