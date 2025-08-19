package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.homepage.tab.mob.HomepageGuideComponentMobHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XQD, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XQD {
    public static final /* synthetic */ int LJII = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final long LJFF;
    public final int LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0XQD)) {
            return false;
        }
        C0XQD c0xqd = (C0XQD) obj;
        return Intrinsics.areEqual(this.LIZ, c0xqd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0xqd.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0xqd.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0xqd.LIZLLL) && Intrinsics.areEqual(this.LJ, c0xqd.LJ) && this.LJFF == c0xqd.LJFF && this.LJI == c0xqd.LJI;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31;
        long j = this.LJFF;
        return ((iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31) + this.LJI;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HomePageBadgeHideMobParams(tabId=");
        sb.append(this.LIZ);
        sb.append(", bizId=");
        sb.append(this.LIZIZ);
        sb.append(", dotType=");
        sb.append(this.LIZJ);
        sb.append(", componentId=");
        sb.append(this.LIZLLL);
        sb.append(", actionType=");
        sb.append(this.LJ);
        sb.append(", duration=");
        sb.append(this.LJFF);
        sb.append(", downgradeType=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LIZ() {
        InterfaceC2306861FBh interfaceC2306861FBh = HomepageGuideComponentMobHelper.LIZ;
        String tabId = this.LIZ;
        String str = this.LIZIZ;
        String dotType = this.LIZJ;
        String componentId = this.LIZLLL;
        String actionType = this.LJ;
        long j = this.LJFF;
        int i = this.LJI;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(dotType, "dotType");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        HomepageGuideComponentMobHelper.LIZ.LJIIIIZZ(j, tabId, i, str, dotType, componentId, actionType);
    }

    public C0XQD(long j, String tabId, int i, String str, String dotType, String componentId, String actionType) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(dotType, "dotType");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        this.LIZ = tabId;
        this.LIZIZ = str;
        this.LIZJ = dotType;
        this.LIZLLL = componentId;
        this.LJ = actionType;
        this.LJFF = j;
        this.LJI = i;
    }
}
