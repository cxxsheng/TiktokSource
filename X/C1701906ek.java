package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06ek, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1701906ek {
    public final Integer LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1701906ek)) {
            return false;
        }
        C1701906ek c1701906ek = (C1701906ek) obj;
        return Intrinsics.areEqual(this.LIZ, c1701906ek.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1701906ek.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1701906ek.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1701906ek.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LIZLLL;
        return iHashCode3 + (num4 != null ? num4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VSToolbarExtend(landscapeIcon=");
        sb.append(this.LIZ);
        sb.append(", landscapeName=");
        sb.append(this.LIZIZ);
        sb.append(", portraitIcon=");
        sb.append(this.LIZJ);
        sb.append(", extraBgRes=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1701906ek() {
        this(null, null, null, null);
    }

    public C1701906ek(Integer num, Integer num2, Integer num3, Integer num4) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = num4;
    }
}
