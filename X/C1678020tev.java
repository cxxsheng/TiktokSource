package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tev, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1678020tev {
    public final Context LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final C1678030tew LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1678020tev)) {
            return false;
        }
        C1678020tev c1678020tev = (C1678020tev) obj;
        return Intrinsics.areEqual(this.LIZ, c1678020tev.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1678020tev.LIZIZ) && this.LIZJ == c1678020tev.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1678020tev.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        C1678030tew c1678030tew = this.LIZLLL;
        return iHashCode + (c1678030tew == null ? 0 : c1678030tew.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StoryAidDetailLaunchParams(context=");
        sb.append(this.LIZ);
        sb.append(", aid=");
        sb.append(this.LIZIZ);
        sb.append(", backToFamiliar=");
        sb.append(this.LIZJ);
        sb.append(", mobParams=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1678020tev(Context context, String aid, boolean z, C1678030tew c1678030tew) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aid, "aid");
        this.LIZ = context;
        this.LIZIZ = aid;
        this.LIZJ = z;
        this.LIZLLL = c1678030tew;
    }
}
