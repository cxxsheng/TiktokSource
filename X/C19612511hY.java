package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11hY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19612511hY {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19612511hY)) {
            return false;
        }
        C19612511hY c19612511hY = (C19612511hY) obj;
        return Intrinsics.areEqual(this.LIZ, c19612511hY.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19612511hY.LIZIZ) && this.LIZJ == c19612511hY.LIZJ && Intrinsics.areEqual(this.LIZLLL, c19612511hY.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        Integer num = this.LIZLLL;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OrderTrackInfo(enterFrom=");
        sb.append(this.LIZ);
        sb.append(", gameAdType=");
        sb.append(this.LIZIZ);
        sb.append(", hasPlatformGift=");
        sb.append(this.LIZJ);
        sb.append(", giftNum=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19612511hY(String enterFrom, Integer num, String str, boolean z) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = enterFrom;
        this.LIZIZ = str;
        this.LIZJ = z;
        this.LIZLLL = num;
    }
}
