package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Px, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20303814Px {
    public final int LIZ;
    public final int LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;
    public final Integer LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20303814Px)) {
            return false;
        }
        C20303814Px c20303814Px = (C20303814Px) obj;
        return this.LIZ == c20303814Px.LIZ && this.LIZIZ == c20303814Px.LIZIZ && Intrinsics.areEqual(this.LIZJ, c20303814Px.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20303814Px.LIZLLL) && Intrinsics.areEqual(this.LJ, c20303814Px.LJ);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        Integer num = this.LIZJ;
        int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJ;
        return iHashCode2 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FlexLineMeasureState(mainMeasureSpec=");
        sb.append(this.LIZ);
        sb.append(", crossMeasureSpec=");
        sb.append(this.LIZIZ);
        sb.append(", needsCalcAmount=");
        sb.append(this.LIZJ);
        sb.append(", fromIndex=");
        sb.append(this.LIZLLL);
        sb.append(", toIndex=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20303814Px(int i, int i2, Integer num, Integer num2, Integer num3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = num;
        this.LIZLLL = num2;
        this.LJ = num3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C20303814Px(int i, int i2, Integer num, Integer num2, int i3) {
        Integer num3;
        num = (i3 & 4) != 0 ? Integer.valueOf(UserPublishActiveness.INVALID_VALUE) : num;
        num2 = (i3 & 8) != 0 ? 0 : num2;
        if ((i3 & 16) != 0) {
            num3 = -1;
        } else {
            num3 = null;
        }
        this(i, i2, num, num2, num3);
    }
}
