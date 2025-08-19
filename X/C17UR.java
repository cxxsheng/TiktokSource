package X;

import com.bytedance.android.live.profit.lottery.LotteryAction;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17UR, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17UR extends LotteryAction {
    public final C21073517Ry LIZ;
    public final C21072517Ro LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17UR)) {
            return false;
        }
        C17UR c17ur = (C17UR) obj;
        return Intrinsics.areEqual(this.LIZ, c17ur.LIZ) && Intrinsics.areEqual(this.LIZIZ, c17ur.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C21072517Ro c21072517Ro = this.LIZIZ;
        return iHashCode + (c21072517Ro == null ? 0 : c21072517Ro.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Reject(rejectInfo=");
        sb.append(this.LIZ);
        sb.append(", info=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C17UR(C21072517Ro c21072517Ro, C21073517Ry rejectInfo) {
        Intrinsics.checkNotNullParameter(rejectInfo, "rejectInfo");
        this.LIZ = rejectInfo;
        this.LIZIZ = c21072517Ro;
    }
}
