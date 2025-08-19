package X;

import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.NearbyC2FeedPrerenderPoolManager;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bfA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C986250bfA {
    public int LIZ;
    public final C986290bfE LIZIZ;
    public final C986370bfM LIZJ;
    public NearbyC2FeedPrerenderPoolManager.State LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C986250bfA)) {
            return false;
        }
        C986250bfA c986250bfA = (C986250bfA) obj;
        return this.LIZ == c986250bfA.LIZ && Intrinsics.areEqual(this.LIZIZ, c986250bfA.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c986250bfA.LIZJ) && this.LIZLLL == c986250bfA.LIZLLL;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31;
        C986370bfM c986370bfM = this.LIZJ;
        return ((iHashCode + (c986370bfM == null ? 0 : c986370bfM.hashCode())) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RenderCard(position=");
        sb.append(this.LIZ);
        sb.append(", templateKey=");
        sb.append(this.LIZIZ);
        sb.append(", entity=");
        sb.append(this.LIZJ);
        sb.append(", state=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        if (this.LIZLLL == NearbyC2FeedPrerenderPoolManager.State.RENDERED) {
            return true;
        }
        return false;
    }

    public C986250bfA(C986290bfE templateKey, C986370bfM c986370bfM, NearbyC2FeedPrerenderPoolManager.State state) {
        Intrinsics.checkNotNullParameter(templateKey, "templateKey");
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZ = -1;
        this.LIZIZ = templateKey;
        this.LIZJ = c986370bfM;
        this.LIZLLL = state;
    }
}
