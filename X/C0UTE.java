package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.bizmodule.ugcfeed.data.JumpReqType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UTE, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UTE {
    public final JumpReqType LIZ;
    public final C0M2M LIZIZ;
    public final Aweme LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UTE)) {
            return false;
        }
        C0UTE c0ute = (C0UTE) obj;
        return this.LIZ == c0ute.LIZ && Intrinsics.areEqual(this.LIZIZ, c0ute.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0ute.LIZJ);
    }

    public final int hashCode() {
        JumpReqType jumpReqType = this.LIZ;
        int iHashCode = (jumpReqType == null ? 0 : jumpReqType.hashCode()) * 31;
        C0M2M c0m2m = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c0m2m == null ? 0 : c0m2m.hashCode())) * 31;
        Aweme aweme = this.LIZJ;
        return iHashCode2 + (aweme != null ? aweme.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyUgcDetailJumpReqBehavior(jumpReqType=");
        sb.append(this.LIZ);
        sb.append(", initiator=");
        sb.append(this.LIZIZ);
        sb.append(", curAweme=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0UTE() {
        this(JumpReqType.UNKNOWN, null, null);
    }

    public C0UTE(JumpReqType jumpReqType, C0M2M c0m2m, Aweme aweme) {
        this.LIZ = jumpReqType;
        this.LIZIZ = c0m2m;
        this.LIZJ = aweme;
    }
}
