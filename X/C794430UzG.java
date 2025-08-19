package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UzG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C794430UzG<T, K> {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Map<T, K> LJ;
    public final String LJFF;
    public final boolean LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C794430UzG)) {
            return false;
        }
        C794430UzG c794430UzG = (C794430UzG) obj;
        return Intrinsics.areEqual(this.LIZ, c794430UzG.LIZ) && Intrinsics.areEqual(this.LIZIZ, c794430UzG.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c794430UzG.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c794430UzG.LIZLLL) && Intrinsics.areEqual(this.LJ, c794430UzG.LJ) && Intrinsics.areEqual(this.LJFF, c794430UzG.LJFF) && this.LJI == c794430UzG.LJI;
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        Map<T, K> map = this.LJ;
        return ((((iHashCode + (map == null ? 0 : map.hashCode())) * 31) + this.LJFF.hashCode()) * 31) + (this.LJI ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Params(mobile=");
        sb.append(this.LIZ);
        sb.append(", code=");
        sb.append(this.LIZIZ);
        sb.append(", captcha=");
        sb.append(this.LIZJ);
        sb.append(", ticket=");
        sb.append(this.LIZLLL);
        sb.append(", extendInfo=");
        sb.append(this.LJ);
        sb.append(", enterFrom=");
        sb.append(this.LJFF);
        sb.append(", isFromHighRiskPhoneToChangeMobile=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C794430UzG(String mobile, String code, String ticket, Map map) {
        Intrinsics.checkNotNullParameter(mobile, "mobile");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(ticket, "ticket");
        this.LIZ = mobile;
        this.LIZIZ = code;
        this.LIZJ = "";
        this.LIZLLL = ticket;
        this.LJ = map;
        this.LJFF = "";
        this.LJI = false;
    }
}
