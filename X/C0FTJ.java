package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FTJ, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FTJ {
    public static final /* synthetic */ int LJ = 0;
    public final Integer LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;

    /* JADX WARN: Illegal instructions before constructor call */
    public C0FTJ() {
        Integer num = null;
        this(num, num, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0FTJ)) {
            return false;
        }
        C0FTJ c0ftj = (C0FTJ) obj;
        return Intrinsics.areEqual(this.LIZ, c0ftj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0ftj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0ftj.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0ftj.LIZLLL);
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
        sb.append("KmpDuxDialogBorderSpec(leftTopRadius=");
        sb.append(this.LIZ);
        sb.append(", rightTopRadius=");
        sb.append(this.LIZIZ);
        sb.append(", leftBottomRadius=");
        sb.append(this.LIZJ);
        sb.append(", rightBottomRadius=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C0FTJ(Integer num, Integer num2, int i) {
        Integer num3;
        num = (i & 1) != 0 ? num : num;
        num2 = (i & 2) != 0 ? num : num2;
        if ((i & 4) != 0) {
            num3 = num;
        } else {
            num3 = null;
        }
        this(num, num2, num3, (i & 8) == 0 ? null : 0);
    }

    public C0FTJ(Integer num, Integer num2, Integer num3, Integer num4) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = num4;
    }
}
