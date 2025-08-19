package X;

import com.bytedance.android.live.profit.lottery.LotteryState;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Rx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21073417Rx extends LotteryState {
    public final C21073517Ry LIZ;
    public final C21072517Ro LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21073417Rx)) {
            return false;
        }
        C21073417Rx c21073417Rx = (C21073417Rx) obj;
        return Intrinsics.areEqual(this.LIZ, c21073417Rx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21073417Rx.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C21072517Ro c21072517Ro = this.LIZIZ;
        return iHashCode + (c21072517Ro == null ? 0 : c21072517Ro.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Rejected(rejectInfo=");
        sb.append(this.LIZ);
        sb.append(", info=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C21073417Rx(C21072517Ro c21072517Ro, C21073517Ry rejectInfo) {
        Intrinsics.checkNotNullParameter(rejectInfo, "rejectInfo");
        this.LIZ = rejectInfo;
        this.LIZIZ = c21072517Ro;
    }
}
