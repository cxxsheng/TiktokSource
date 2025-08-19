package X;

import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.GrouponRedDotStruct;
import com.bytedance.locallife.aweme.groupon.container.impl.model.TabIconInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0baz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C983660baz {
    public final String LIZ;
    public final TabIconInfo LIZIZ;
    public final int LIZJ;
    public boolean LIZLLL;
    public final GrouponRedDotStruct LJ;
    public final C962920b3X LJFF;
    public final boolean LJI;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ItemInfo(title=");
        sb.append(this.LIZ);
        sb.append(", icon=");
        sb.append(this.LIZIZ);
        sb.append(", id=");
        sb.append(this.LIZJ);
        sb.append(", fixed=");
        sb.append(this.LIZLLL);
        sb.append(", redDotStruct=");
        sb.append(this.LJ);
        sb.append(", bottomBar=");
        sb.append(this.LJFF);
        sb.append(", isCacheTabData=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C983660baz)) {
            return false;
        }
        C983660baz c983660baz = (C983660baz) obj;
        if (this.LIZJ != c983660baz.LIZJ || !Intrinsics.areEqual(this.LIZ, c983660baz.LIZ)) {
            return false;
        }
        return true;
    }

    public C983660baz(String title, TabIconInfo tabIconInfo, int i, boolean z, GrouponRedDotStruct grouponRedDotStruct, C962920b3X c962920b3X, boolean z2) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZ = title;
        this.LIZIZ = tabIconInfo;
        this.LIZJ = i;
        this.LIZLLL = z;
        this.LJ = grouponRedDotStruct;
        this.LJFF = c962920b3X;
        this.LJI = z2;
    }
}
