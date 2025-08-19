package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedDirectPlayCardInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tbz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1676200tbz {
    public final InterfaceC1659530tB6 LIZ;
    public final Aweme LIZIZ;
    public final FeedDirectPlayCardInfo LIZJ;
    public final C1676150tbu LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1676200tbz)) {
            return false;
        }
        C1676200tbz c1676200tbz = (C1676200tbz) obj;
        return Intrinsics.areEqual(this.LIZ, c1676200tbz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1676200tbz.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1676200tbz.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1676200tbz.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Aweme aweme = this.LIZIZ;
        return ((((iHashCode + (aweme == null ? 0 : aweme.hashCode())) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedDirectPlayContext(context=");
        sb.append(this.LIZ);
        sb.append(", aweme=");
        sb.append(this.LIZIZ);
        sb.append(", directPlayCardInfo=");
        sb.append(this.LIZJ);
        sb.append(", extra=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        if (this.LIZJ.getGameAdType() == 2) {
            return true;
        }
        return false;
    }

    public final boolean LIZIZ() {
        if (this.LIZLLL.LIZJ != null) {
            return true;
        }
        return false;
    }

    public C1676200tbz(InterfaceC1659530tB6 context, Aweme aweme, FeedDirectPlayCardInfo directPlayCardInfo) {
        C1676150tbu c1676150tbu = new C1676150tbu();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(directPlayCardInfo, "directPlayCardInfo");
        this.LIZ = context;
        this.LIZIZ = aweme;
        this.LIZJ = directPlayCardInfo;
        this.LIZLLL = c1676150tbu;
    }
}
