package X;

import android.view.animation.Interpolator;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03r8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1014303r8 {
    public final Integer LIZ;
    public final Long LIZIZ;
    public final Long LIZJ;
    public final Interpolator LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1014303r8)) {
            return false;
        }
        C1014303r8 c1014303r8 = (C1014303r8) obj;
        return Intrinsics.areEqual(this.LIZ, c1014303r8.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1014303r8.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1014303r8.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1014303r8.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Interpolator interpolator = this.LIZLLL;
        return iHashCode3 + (interpolator != null ? interpolator.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnimParams(animType=");
        sb.append(this.LIZ);
        sb.append(", duration=");
        sb.append(this.LIZIZ);
        sb.append(", delay=");
        sb.append(this.LIZJ);
        sb.append(", interpolator=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1014303r8() {
        this(0, 0L, 0L, null);
    }

    public C1014303r8(Integer num, Long l, Long l2, Interpolator interpolator) {
        this.LIZ = num;
        this.LIZIZ = l;
        this.LIZJ = l2;
        this.LIZLLL = interpolator;
    }
}
