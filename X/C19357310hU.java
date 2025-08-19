package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10hU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19357310hU implements InterfaceC19346010ff {
    public final int LIZ;
    public final Function0<C19357210hT> LIZIZ;
    public final String LIZJ;
    public final Integer LIZLLL;
    public final boolean LJ;

    public C19357310hU() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19357310hU)) {
            return false;
        }
        C19357310hU c19357310hU = (C19357310hU) obj;
        return this.LIZ == c19357310hU.LIZ && Intrinsics.areEqual(this.LIZIZ, c19357310hU.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19357310hU.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19357310hU.LIZLLL) && this.LJ == c19357310hU.LJ;
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        Integer num = this.LIZLLL;
        return ((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendMateNegativeConfig(scene=");
        sb.append(this.LIZ);
        sb.append(", mobParams=");
        sb.append(this.LIZIZ);
        sb.append(", channelId=");
        sb.append(this.LIZJ);
        sb.append(", recallType=");
        sb.append(this.LIZLLL);
        sb.append(", needToast=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19357310hU(int i, Function0 mobParams, String channelId, Integer num, int i2) {
        channelId = (i2 & 4) != 0 ? "" : channelId;
        num = (i2 & 8) != 0 ? -1 : num;
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        this.LIZ = i;
        this.LIZIZ = mobParams;
        this.LIZJ = channelId;
        this.LIZLLL = num;
        this.LJ = false;
    }
}
