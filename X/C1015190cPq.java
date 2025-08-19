package X;

import com.bytedance.ies.ugc.aweme.poi.toolkit.btm.btm_checker.interfaces.CheckReason;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cPq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1015190cPq {
    public final boolean LIZ;
    public final CheckReason LIZIZ;
    public final C1015170cPo LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1015190cPq)) {
            return false;
        }
        C1015190cPq c1015190cPq = (C1015190cPq) obj;
        return this.LIZ == c1015190cPq.LIZ && this.LIZIZ == c1015190cPq.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1015190cPq.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        CheckReason checkReason = this.LIZIZ;
        return ((i + (checkReason == null ? 0 : checkReason.hashCode())) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CheckResp(isPass=");
        sb.append(this.LIZ);
        sb.append(", reason=");
        sb.append(this.LIZIZ);
        sb.append(", req=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1015190cPq(boolean z, CheckReason checkReason, C1015170cPo req) {
        Intrinsics.checkNotNullParameter(req, "req");
        this.LIZ = z;
        this.LIZIZ = checkReason;
        this.LIZJ = req;
    }
}
