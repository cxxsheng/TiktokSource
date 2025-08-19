package X;

import com.bytedance.locallife.biz.btm.btm_checker.interfaces.CheckType;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cPd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1015060cPd {
    public final C1014730cP6 LIZ;
    public final CheckType LIZIZ;
    public final Map<String, Object> LIZJ;

    public C1015060cPd() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1015060cPd)) {
            return false;
        }
        C1015060cPd c1015060cPd = (C1015060cPd) obj;
        return Intrinsics.areEqual(this.LIZ, c1015060cPd.LIZ) && this.LIZIZ == c1015060cPd.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1015060cPd.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Map<String, Object> map = this.LIZJ;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CheckReq(trackModel=");
        sb.append(this.LIZ);
        sb.append(", checkType=");
        sb.append(this.LIZIZ);
        sb.append(", extra=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1015060cPd(C1014730cP6 trackModel, CheckType checkType) {
        Intrinsics.checkNotNullParameter(trackModel, "trackModel");
        Intrinsics.checkNotNullParameter(checkType, "checkType");
        this.LIZ = trackModel;
        this.LIZIZ = checkType;
        this.LIZJ = null;
    }
}
