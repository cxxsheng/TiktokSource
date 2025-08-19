package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DhS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C350230DhS {
    public final InterfaceC349950Dh0 LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C350230DhS)) {
            return false;
        }
        C350230DhS c350230DhS = (C350230DhS) obj;
        return Intrinsics.areEqual(this.LIZ, c350230DhS.LIZ) && this.LIZIZ == c350230DhS.LIZIZ && this.LIZJ == c350230DhS.LIZJ && Intrinsics.areEqual(this.LIZLLL, c350230DhS.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        Integer num = this.LIZLLL;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BuyNowRequestParams(req=");
        sb.append(this.LIZ);
        sb.append(", bTypeNew=");
        sb.append(this.LIZIZ);
        sb.append(", subBType=");
        sb.append(this.LIZJ);
        sb.append(", shape=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C350230DhS(InterfaceC349950Dh0 req, int i, int i2, Integer num) {
        Intrinsics.checkNotNullParameter(req, "req");
        this.LIZ = req;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = num;
    }
}
