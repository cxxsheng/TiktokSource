package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07j0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1983107j0 {
    public final Aweme LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1983107j0)) {
            return false;
        }
        C1983107j0 c1983107j0 = (C1983107j0) obj;
        return Intrinsics.areEqual(this.LIZ, c1983107j0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1983107j0.LIZIZ);
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        int iHashCode = (aweme == null ? 0 : aweme.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedFollowTriggerParam(aweme=");
        sb.append(this.LIZ);
        sb.append(", eventType=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1983107j0(Aweme aweme, String str) {
        this.LIZ = aweme;
        this.LIZIZ = str;
    }
}
