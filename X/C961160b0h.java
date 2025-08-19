package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b0h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961160b0h {
    public final Integer LIZ;
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C961160b0h)) {
            return false;
        }
        C961160b0h c961160b0h = (C961160b0h) obj;
        return Intrinsics.areEqual(this.LIZ, c961160b0h.LIZ) && Intrinsics.areEqual(this.LIZIZ, c961160b0h.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SideBarEntranceBadgeInfoStub(badgeType=");
        sb.append(this.LIZ);
        sb.append(", badgeCount=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C961160b0h() {
        this(null, null);
    }

    public C961160b0h(Integer num, Integer num2) {
        this.LIZ = num;
        this.LIZIZ = num2;
    }
}
