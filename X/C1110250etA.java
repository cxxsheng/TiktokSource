package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0etA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1110250etA {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final HashMap<String, String> LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1110250etA)) {
            return false;
        }
        C1110250etA c1110250etA = (C1110250etA) obj;
        return Intrinsics.areEqual(this.LIZ, c1110250etA.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1110250etA.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1110250etA.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1110250etA.LIZLLL) && Intrinsics.areEqual(this.LJ, c1110250etA.LJ) && Intrinsics.areEqual(this.LJFF, c1110250etA.LJFF) && Intrinsics.areEqual(this.LJI, c1110250etA.LJI) && Intrinsics.areEqual(this.LJII, c1110250etA.LJII);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31;
        HashMap<String, String> map = this.LJII;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DesktopAppStrategyClickInfo(installType=");
        sb.append(this.LIZ);
        sb.append(", installName=");
        sb.append(this.LIZIZ);
        sb.append(", clickTarget=");
        sb.append(this.LIZJ);
        sb.append(", popType=");
        sb.append(this.LIZLLL);
        sb.append(", guideMidType=");
        sb.append(this.LJ);
        sb.append(", sceneName=");
        sb.append(this.LJFF);
        sb.append(", enterFrom=");
        sb.append(this.LJI);
        sb.append(", extraParams=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1110250etA(String installType, String installName, String clickTarget, String popType, String guideMidType, String sceneName, String enterFrom, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(installType, "installType");
        Intrinsics.checkNotNullParameter(installName, "installName");
        Intrinsics.checkNotNullParameter(clickTarget, "clickTarget");
        Intrinsics.checkNotNullParameter(popType, "popType");
        Intrinsics.checkNotNullParameter(guideMidType, "guideMidType");
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = installType;
        this.LIZIZ = installName;
        this.LIZJ = clickTarget;
        this.LIZLLL = popType;
        this.LJ = guideMidType;
        this.LJFF = sceneName;
        this.LJI = enterFrom;
        this.LJII = map;
    }
}
