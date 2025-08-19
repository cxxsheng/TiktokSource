package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bKB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C973240bKB {
    public final String LIZ;
    public final TabRouteConfig LIZIZ;
    public final long LIZJ;
    public String LIZLLL;
    public String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C973240bKB)) {
            return false;
        }
        C973240bKB c973240bKB = (C973240bKB) obj;
        return Intrinsics.areEqual(this.LIZ, c973240bKB.LIZ) && Intrinsics.areEqual(this.LIZIZ, c973240bKB.LIZIZ) && this.LIZJ == c973240bKB.LIZJ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        TabRouteConfig tabRouteConfig = this.LIZIZ;
        int iHashCode2 = tabRouteConfig == null ? 0 : tabRouteConfig.hashCode();
        long j = this.LIZJ;
        return ((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ColdLandingTabInfo(tabId=");
        sb.append(this.LIZ);
        sb.append(", routeConfig=");
        sb.append(this.LIZIZ);
        sb.append(", durationMsSinceLaunch=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C973240bKB(String tabId, TabRouteConfig tabRouteConfig, long j) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        this.LIZ = tabId;
        this.LIZIZ = tabRouteConfig;
        this.LIZJ = j;
        this.LIZLLL = "";
        this.LJ = "";
    }
}
