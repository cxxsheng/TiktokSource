package X;

import com.bytedance.gamecp.cloudgame_impl.float_view.LynxFloatContainerAniType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UUf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C777260UUf {
    public final LynxFloatContainerAniType LIZ;
    public final Long LIZIZ;
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C777260UUf)) {
            return false;
        }
        C777260UUf c777260UUf = (C777260UUf) obj;
        return this.LIZ == c777260UUf.LIZ && Intrinsics.areEqual(this.LIZIZ, c777260UUf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c777260UUf.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Integer num = this.LIZJ;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxFloatContainerAnimationInfo(type=");
        sb.append(this.LIZ);
        sb.append(", duration=");
        sb.append(this.LIZIZ);
        sb.append(", foldWidth=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C777260UUf(LynxFloatContainerAniType type, Long l, Integer num) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = l;
        this.LIZJ = num;
    }
}
