package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.TabInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Aie, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2191251Aie {
    public final MDPageKey LIZ;
    public final TabInfo LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2191251Aie)) {
            return false;
        }
        C2191251Aie c2191251Aie = (C2191251Aie) obj;
        return Intrinsics.areEqual(this.LIZ, c2191251Aie.LIZ) && this.LIZIZ == c2191251Aie.LIZIZ && this.LIZJ == c2191251Aie.LIZJ && this.LIZLLL == c2191251Aie.LIZLLL && this.LJ == c2191251Aie.LJ && this.LJFF == c2191251Aie.LJFF;
    }

    public final int hashCode() {
        MDPageKey mDPageKey = this.LIZ;
        int iHashCode = (mDPageKey == null ? 0 : mDPageKey.hashCode()) * 31;
        TabInfo tabInfo = this.LIZIZ;
        return ((((((((iHashCode + (tabInfo != null ? tabInfo.hashCode() : 0)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Params(pageKey=");
        sb.append(this.LIZ);
        sb.append(", initTabInfo=");
        sb.append(this.LIZIZ);
        sb.append(", isLogin=");
        sb.append(this.LIZJ);
        sb.append(", isSelf=");
        sb.append(this.LIZLLL);
        sb.append(", useDefaultRepo=");
        sb.append(this.LJ);
        sb.append(", useMiniLuna=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C2191251Aie(MDPageKey mDPageKey, TabInfo tabInfo, boolean z, boolean z2, boolean z3) {
        this(mDPageKey, tabInfo, z, z2, z3, false);
    }

    public C2191251Aie(MDPageKey mDPageKey, TabInfo tabInfo, boolean z, boolean z2, boolean z3, boolean z4) {
        this.LIZ = mDPageKey;
        this.LIZIZ = tabInfo;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = z3;
        this.LJFF = z4;
    }
}
