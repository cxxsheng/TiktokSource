package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeCollectEventDispatcher;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EIG, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EIG {
    public final Aweme LIZ;
    public final boolean LIZIZ;
    public final IAwemeCollectEventDispatcher.CollectEventReason LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1EIG)) {
            return false;
        }
        C1EIG c1eig = (C1EIG) obj;
        return Intrinsics.areEqual(this.LIZ, c1eig.LIZ) && this.LIZIZ == c1eig.LIZIZ && this.LIZJ == c1eig.LIZJ;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        IAwemeCollectEventDispatcher.CollectEventReason collectEventReason = this.LIZJ;
        return iHashCode + (collectEventReason == null ? 0 : collectEventReason.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Event(aweme=");
        sb.append(this.LIZ);
        sb.append(", isCollect=");
        sb.append(this.LIZIZ);
        sb.append(", reason=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1EIG(IAwemeCollectEventDispatcher.CollectEventReason collectEventReason, Aweme aweme, boolean z) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ = aweme;
        this.LIZIZ = z;
        this.LIZJ = collectEventReason;
    }
}
