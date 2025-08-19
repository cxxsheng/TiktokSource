package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BHC, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BHC {
    public final String LIZ;
    public final Function0<FeedItemList> LIZIZ;
    public final String LIZJ;
    public final C1BHE LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1BHC)) {
            return false;
        }
        C1BHC c1bhc = (C1BHC) obj;
        return Intrinsics.areEqual(this.LIZ, c1bhc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1bhc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1bhc.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1bhc.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        C1BHE c1bhe = this.LIZLLL;
        return iHashCode + (c1bhe == null ? 0 : c1bhe.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("C2PrefetchParams(eventType=");
        sb.append(this.LIZ);
        sb.append(", prefetchTask=");
        sb.append(this.LIZIZ);
        sb.append(", prefetchType=");
        sb.append(this.LIZJ);
        sb.append(", proxyChunkListener=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1BHC(Function0 prefetchTask, String prefetchType, C1BHE c1bhe) {
        Intrinsics.checkNotNullParameter(prefetchTask, "prefetchTask");
        Intrinsics.checkNotNullParameter(prefetchType, "prefetchType");
        this.LIZ = "homepage_square";
        this.LIZIZ = prefetchTask;
        this.LIZJ = prefetchType;
        this.LIZLLL = c1bhe;
    }
}
