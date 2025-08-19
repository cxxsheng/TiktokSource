package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UUW, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UUW {
    public final Aweme LIZ;
    public final IPlayerManager LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UUW)) {
            return false;
        }
        C0UUW c0uuw = (C0UUW) obj;
        return Intrinsics.areEqual(this.LIZ, c0uuw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0uuw.LIZIZ);
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        int iHashCode = (aweme == null ? 0 : aweme.hashCode()) * 31;
        IPlayerManager iPlayerManager = this.LIZIZ;
        return iHashCode + (iPlayerManager != null ? iPlayerManager.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoClickPrerenderParams(aweme=");
        sb.append(this.LIZ);
        sb.append(", playerManager=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0UUW(Aweme aweme, IPlayerManager iPlayerManager) {
        this.LIZ = aweme;
        this.LIZIZ = iPlayerManager;
    }
}
