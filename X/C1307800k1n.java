package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.teen.profile.awemelist.TeenAwemeListFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k1n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1307800k1n {
    public final Class<? extends TeenAwemeListFragment> LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Integer LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1307800k1n)) {
            return false;
        }
        C1307800k1n c1307800k1n = (C1307800k1n) obj;
        return Intrinsics.areEqual(this.LIZ, c1307800k1n.LIZ) && this.LIZIZ == c1307800k1n.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1307800k1n.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1307800k1n.LIZLLL) && Intrinsics.areEqual(this.LJ, c1307800k1n.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        Integer num = this.LJ;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenProfileTabConfig(tabFragmentClass=");
        sb.append(this.LIZ);
        sb.append(", tabType=");
        sb.append(this.LIZIZ);
        sb.append(", tabMobEnterFrom=");
        sb.append(this.LIZJ);
        sb.append(", tabName=");
        sb.append(this.LIZLLL);
        sb.append(", tabIcon=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1307800k1n(Class cls, int i, String str, String str2) {
        this(cls, i, str, str2, null);
    }

    public C1307800k1n(Class<? extends TeenAwemeListFragment> tabFragmentClass, int i, String tabMobEnterFrom, String tabName, Integer num) {
        Intrinsics.checkNotNullParameter(tabFragmentClass, "tabFragmentClass");
        Intrinsics.checkNotNullParameter(tabMobEnterFrom, "tabMobEnterFrom");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        this.LIZ = tabFragmentClass;
        this.LIZIZ = i;
        this.LIZJ = tabMobEnterFrom;
        this.LIZLLL = tabName;
        this.LJ = num;
    }
}
