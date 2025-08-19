package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16BH, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16BH {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16BH)) {
            return false;
        }
        C16BH c16bh = (C16BH) obj;
        return Intrinsics.areEqual(this.LIZ, c16bh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c16bh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c16bh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c16bh.LIZLLL) && Intrinsics.areEqual(this.LJ, c16bh.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        String str = this.LJ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiRankUrlParam(cityCode=");
        sb.append(this.LIZ);
        sb.append(", rankCode=");
        sb.append(this.LIZIZ);
        sb.append(", canSwitch=");
        sb.append(this.LIZJ);
        sb.append(", previousPage=");
        sb.append(this.LIZLLL);
        sb.append(", url=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C16BH(String cityCode, String rankCode, String canSwitch, String previousPage, String str) {
        Intrinsics.checkNotNullParameter(cityCode, "cityCode");
        Intrinsics.checkNotNullParameter(rankCode, "rankCode");
        Intrinsics.checkNotNullParameter(canSwitch, "canSwitch");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        this.LIZ = cityCode;
        this.LIZIZ = rankCode;
        this.LIZJ = canSwitch;
        this.LIZLLL = previousPage;
        this.LJ = str;
    }
}
