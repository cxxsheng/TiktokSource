package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03AO, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03AO {
    public final String LIZ;
    public final Aweme LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C03AO)) {
            return false;
        }
        C03AO c03ao = (C03AO) obj;
        return Intrinsics.areEqual(this.LIZ, c03ao.LIZ) && Intrinsics.areEqual(this.LIZIZ, c03ao.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Aweme aweme = this.LIZIZ;
        return iHashCode + (aweme == null ? 0 : aweme.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveRefreshEvent(triggerReason=");
        sb.append(this.LIZ);
        sb.append(", replaceAweme=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C03AO(String triggerReason, Aweme aweme) {
        Intrinsics.checkNotNullParameter(triggerReason, "triggerReason");
        this.LIZ = triggerReason;
        this.LIZIZ = aweme;
    }
}
