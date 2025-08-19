package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0et8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1110230et8 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final HashMap<String, String> LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1110230et8)) {
            return false;
        }
        C1110230et8 c1110230et8 = (C1110230et8) obj;
        return Intrinsics.areEqual(this.LIZ, c1110230et8.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1110230et8.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1110230et8.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1110230et8.LIZLLL) && Intrinsics.areEqual(this.LJ, c1110230et8.LJ) && Intrinsics.areEqual(this.LJFF, c1110230et8.LJFF) && Intrinsics.areEqual(this.LJI, c1110230et8.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31;
        HashMap<String, String> map = this.LJI;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DesktopAppStrategyInfo(installType=");
        sb.append(this.LIZ);
        sb.append(", installName=");
        sb.append(this.LIZIZ);
        sb.append(", popType=");
        sb.append(this.LIZJ);
        sb.append(", guideMidType=");
        sb.append(this.LIZLLL);
        sb.append(", sceneName=");
        sb.append(this.LJ);
        sb.append(", enterFrom=");
        sb.append(this.LJFF);
        sb.append(", extraParams=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1110230et8(String installType, String installName, String popType, String guideMidType, String sceneName, String enterFrom, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(installType, "installType");
        Intrinsics.checkNotNullParameter(installName, "installName");
        Intrinsics.checkNotNullParameter(popType, "popType");
        Intrinsics.checkNotNullParameter(guideMidType, "guideMidType");
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = installType;
        this.LIZIZ = installName;
        this.LIZJ = popType;
        this.LIZLLL = guideMidType;
        this.LJ = sceneName;
        this.LJFF = enterFrom;
        this.LJI = map;
    }
}
