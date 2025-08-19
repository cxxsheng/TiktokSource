package X;

import com.bytedance.ies.argus.bean.AspectConfigItem;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0peg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1524110peg {
    public final String LIZ;
    public final AspectConfigItem LIZIZ;
    public final Long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1524110peg)) {
            return false;
        }
        C1524110peg c1524110peg = (C1524110peg) obj;
        return Intrinsics.areEqual(this.LIZ, c1524110peg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1524110peg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1524110peg.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        AspectConfigItem aspectConfigItem = this.LIZIZ;
        int iHashCode2 = (iHashCode + (aspectConfigItem == null ? 0 : aspectConfigItem.hashCode())) * 31;
        Long l = this.LIZJ;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AspectConfigInfo(cId=");
        sb.append(this.LIZ);
        sb.append(", config=");
        sb.append(this.LIZIZ);
        sb.append(", version=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1524110peg(String cId, AspectConfigItem aspectConfigItem) {
        Intrinsics.checkNotNullParameter(cId, "cId");
        this.LIZ = cId;
        this.LIZIZ = aspectConfigItem;
        this.LIZJ = null;
    }
}
