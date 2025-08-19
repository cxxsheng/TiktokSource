package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MoN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C583840MoN {
    public Integer LIZ;
    public Float LIZIZ;
    public Float LIZJ;

    public C583840MoN() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C583840MoN)) {
            return false;
        }
        C583840MoN c583840MoN = (C583840MoN) obj;
        return Intrinsics.areEqual(this.LIZ, c583840MoN.LIZ) && Intrinsics.areEqual((Object) this.LIZIZ, (Object) c583840MoN.LIZIZ) && Intrinsics.areEqual((Object) this.LIZJ, (Object) c583840MoN.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Float f = this.LIZIZ;
        int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.LIZJ;
        return iHashCode2 + (f2 != null ? f2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallScreenModel(mallContainerRealWidth=");
        sb.append(this.LIZ);
        sb.append(", mallContainerMarginLeft=");
        sb.append(this.LIZIZ);
        sb.append(", mallContainerMarginRight=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C583840MoN(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }
}
