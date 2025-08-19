package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.auth.bean.RequestCheckAction;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uew, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C781830Uew {
    public RequestCheckAction LIZ;
    public boolean LIZIZ;
    public String LIZJ;
    public Map<String, String> LIZLLL;
    public Map<String, String> LJ;

    public C781830Uew() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C781830Uew)) {
            return false;
        }
        C781830Uew c781830Uew = (C781830Uew) obj;
        return this.LIZ == c781830Uew.LIZ && this.LIZIZ == c781830Uew.LIZIZ && Intrinsics.areEqual(this.LIZJ, c781830Uew.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c781830Uew.LIZLLL) && Intrinsics.areEqual(this.LJ, c781830Uew.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, String> map = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, String> map2 = this.LJ;
        return iHashCode3 + (map2 != null ? map2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RequestCheckResult(action=");
        sb.append(this.LIZ);
        sb.append(", checkSuccess=");
        sb.append(this.LIZIZ);
        sb.append(", denyReason=");
        sb.append(this.LIZJ);
        sb.append(", trackingInfo=");
        sb.append(this.LIZLLL);
        sb.append(", trackingWarn=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C781830Uew(RequestCheckAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZ = action;
        this.LIZIZ = true;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
    }
}
