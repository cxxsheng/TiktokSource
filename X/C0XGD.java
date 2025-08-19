package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XGD, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XGD {
    public final Integer LIZ;
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0XGD)) {
            return false;
        }
        C0XGD c0xgd = (C0XGD) obj;
        return Intrinsics.areEqual(this.LIZ, c0xgd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0xgd.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SideBarEntranceBadgeInfo(badgeType=");
        sb.append(this.LIZ);
        sb.append(", badgeCount=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0XGD() {
        this(null, null);
    }

    public C0XGD(Integer num, Integer num2) {
        this.LIZ = num;
        this.LIZIZ = num2;
    }
}
