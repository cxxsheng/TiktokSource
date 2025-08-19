package X;

import com.bytedance.ies.argus.bean.TASMVerifyType;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UV0, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UV0 {
    public final TASMVerifyType LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final Integer LIZLLL;
    public final List<C1524660pfZ> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UV0)) {
            return false;
        }
        C0UV0 c0uv0 = (C0UV0) obj;
        return this.LIZ == c0uv0.LIZ && this.LIZIZ == c0uv0.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0uv0.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0uv0.LIZLLL) && Intrinsics.areEqual(this.LJ, c0uv0.LJ);
    }

    public final int hashCode() {
        TASMVerifyType tASMVerifyType = this.LIZ;
        int iHashCode = (((tASMVerifyType == null ? 0 : tASMVerifyType.hashCode()) * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        List<C1524660pfZ> list = this.LJ;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TASMEncryptInfo(type=");
        sb.append(this.LIZ);
        sb.append(", totalLength=");
        sb.append(this.LIZIZ);
        sb.append(", appId=");
        sb.append(this.LIZJ);
        sb.append(", signSuitesNumber=");
        sb.append(this.LIZLLL);
        sb.append(", signSuites=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0UV0(TASMVerifyType tASMVerifyType, int i, String str, Integer num, List<C1524660pfZ> list) {
        this.LIZ = tASMVerifyType;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = num;
        this.LJ = list;
    }
}
