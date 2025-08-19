package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.aweme.account.IMAccountVerifyType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v1Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1730410v1Q {
    public final IMAccountVerifyType LIZ;
    public final int LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1730410v1Q)) {
            return false;
        }
        C1730410v1Q c1730410v1Q = (C1730410v1Q) obj;
        return this.LIZ == c1730410v1Q.LIZ && this.LIZIZ == c1730410v1Q.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1730410v1Q.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMAccountVerifyInfo(verifyType=");
        sb.append(this.LIZ);
        sb.append(", icon=");
        sb.append(this.LIZIZ);
        sb.append(", verifyText=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1730410v1Q(IMAccountVerifyType verifyType, int i, String str) {
        Intrinsics.checkNotNullParameter(verifyType, "verifyType");
        this.LIZ = verifyType;
        this.LIZIZ = i;
        this.LIZJ = str;
    }
}
