package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.saas.depend.LogoutParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VPG, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VPG {
    public final LogoutParam LIZ;
    public final Object LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0VPG)) {
            return false;
        }
        C0VPG c0vpg = (C0VPG) obj;
        return Intrinsics.areEqual(this.LIZ, c0vpg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0vpg.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Object obj = this.LIZIZ;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CompositeLogoutParam(logoutParam=");
        sb.append(this.LIZ);
        sb.append(", bizParam=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0VPG(LogoutParam logoutParam, Object obj) {
        Intrinsics.checkNotNullParameter(logoutParam, "logoutParam");
        this.LIZ = logoutParam;
        this.LIZIZ = obj;
    }
}
