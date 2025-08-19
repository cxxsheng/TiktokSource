package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pxp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C666140Pxp {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final User LIZLLL;
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C666140Pxp)) {
            return false;
        }
        C666140Pxp c666140Pxp = (C666140Pxp) obj;
        return this.LIZ == c666140Pxp.LIZ && this.LIZIZ == c666140Pxp.LIZIZ && Intrinsics.areEqual(this.LIZJ, c666140Pxp.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c666140Pxp.LIZLLL) && this.LJ == c666140Pxp.LJ;
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31;
        User user = this.LIZLLL;
        return ((iHashCode + (user == null ? 0 : user.hashCode())) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SeatClickExtraObject:{seatIndex=");
        sb.append(this.LIZ);
        sb.append(", clickType=");
        sb.append(this.LIZIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C666140Pxp(int i, int i2, String thxToUserId, User user, boolean z) {
        Intrinsics.checkNotNullParameter(thxToUserId, "thxToUserId");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = thxToUserId;
        this.LIZLLL = user;
        this.LJ = z;
    }
}
