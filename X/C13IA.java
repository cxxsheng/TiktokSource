package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandNotShowReason;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13IA, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13IA {
    public final String LIZ;
    public final String LIZIZ;
    public final TabLandNotShowReason LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13IA)) {
            return false;
        }
        C13IA c13ia = (C13IA) obj;
        return Intrinsics.areEqual(this.LIZ, c13ia.LIZ) && Intrinsics.areEqual(this.LIZIZ, c13ia.LIZIZ) && this.LIZJ == c13ia.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        TabLandNotShowReason tabLandNotShowReason = this.LIZJ;
        return iHashCode2 + (tabLandNotShowReason != null ? tabLandNotShowReason.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabLandGuideNotShowEvent(aid=");
        sb.append(this.LIZ);
        sb.append(", targetLandTabId=");
        sb.append(this.LIZIZ);
        sb.append(", reason=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C13IA(String str, String str2, TabLandNotShowReason tabLandNotShowReason) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = tabLandNotShowReason;
    }
}
