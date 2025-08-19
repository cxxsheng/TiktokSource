package X;

import com.bytedance.ies.ugc.aweme.poi.toolkit.btm.btm_checker.interfaces.CheckType;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cPo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1015170cPo {
    public final C1002320c55 LIZ;
    public final CheckType LIZIZ;
    public final Map<String, Object> LIZJ;

    public C1015170cPo() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1015170cPo)) {
            return false;
        }
        C1015170cPo c1015170cPo = (C1015170cPo) obj;
        return Intrinsics.areEqual(this.LIZ, c1015170cPo.LIZ) && this.LIZIZ == c1015170cPo.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1015170cPo.LIZJ);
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

    public C1015170cPo(C1002320c55 trackModel, CheckType checkType) {
        Intrinsics.checkNotNullParameter(trackModel, "trackModel");
        Intrinsics.checkNotNullParameter(checkType, "checkType");
        this.LIZ = trackModel;
        this.LIZIZ = checkType;
        this.LIZJ = null;
    }
}
