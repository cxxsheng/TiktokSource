package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.activitytab.data.ActivityTabBarConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EwI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2301631EwI {
    public final boolean LIZ;
    public final String LIZIZ;
    public final ActivityTabBarConfig.ActivityTabBarUiRes LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2301631EwI)) {
            return false;
        }
        C2301631EwI c2301631EwI = (C2301631EwI) obj;
        return this.LIZ == c2301631EwI.LIZ && Intrinsics.areEqual(this.LIZIZ, c2301631EwI.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2301631EwI.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = (((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ.hashCode()) * 31;
        ActivityTabBarConfig.ActivityTabBarUiRes activityTabBarUiRes = this.LIZJ;
        return iHashCode + (activityTabBarUiRes == null ? 0 : activityTabBarUiRes.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActivityTopicTabBarResource(isShowUiStyle=");
        sb.append(this.LIZ);
        sb.append(", tabName=");
        sb.append(this.LIZIZ);
        sb.append(", activityBarConfig=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2301631EwI(boolean z, String tabName, ActivityTabBarConfig.ActivityTabBarUiRes activityTabBarUiRes) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        this.LIZ = z;
        this.LIZIZ = tabName;
        this.LIZJ = activityTabBarUiRes;
    }
}
