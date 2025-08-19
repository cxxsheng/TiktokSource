package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xTU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1824690xTU {
    public static final /* synthetic */ int LJI = 0;
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final Throwable LJ;
    public final String LJFF;

    static {
        new C1827020xXF();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1824690xTU)) {
            return false;
        }
        C1824690xTU c1824690xTU = (C1824690xTU) obj;
        return this.LIZ == c1824690xTU.LIZ && Intrinsics.areEqual(this.LIZIZ, c1824690xTU.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1824690xTU.LIZJ) && this.LIZLLL == c1824690xTU.LIZLLL && Intrinsics.areEqual(this.LJ, c1824690xTU.LJ) && Intrinsics.areEqual(this.LJFF, c1824690xTU.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL) * 31;
        Throwable th = this.LJ;
        return ((iHashCode + (th == null ? 0 : th.hashCode())) * 31) + this.LJFF.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ErrorData(err_no=");
        sb.append(this.LIZ);
        sb.append(", message=");
        sb.append(this.LIZIZ);
        sb.append(", err_tips=");
        sb.append(this.LIZJ);
        sb.append(", httpStatusCode=");
        sb.append(this.LIZLLL);
        sb.append(", throwable=");
        sb.append(this.LJ);
        sb.append(", checkMsg=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1824690xTU(int i, String message, String err_tips, int i2, Throwable th, String checkMsg, int i3) {
        err_tips = (i3 & 4) != 0 ? "" : err_tips;
        i2 = (i3 & 8) != 0 ? CameraPositionSearchWaitTime.DEFAULT : i2;
        th = (i3 & 16) != 0 ? null : th;
        checkMsg = (i3 & 32) != 0 ? "" : checkMsg;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(err_tips, "err_tips");
        Intrinsics.checkNotNullParameter(checkMsg, "checkMsg");
        this.LIZ = i;
        this.LIZIZ = message;
        this.LIZJ = err_tips;
        this.LIZLLL = i2;
        this.LJ = th;
        this.LJFF = checkMsg;
    }
}
