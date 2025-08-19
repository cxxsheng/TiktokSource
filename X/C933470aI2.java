package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.xtab.newtab.response.LiveTabFeedChannelResponse;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aI2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C933470aI2 {
    public final LiveTabFeedChannelResponse LIZ;
    public final C933520aI7 LIZIZ;
    public final C0M4N LIZJ;
    public Function3<? super LiveTabFeedChannelResponse, ? super C933520aI7, ? super C0M4N, Unit> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C933470aI2)) {
            return false;
        }
        C933470aI2 c933470aI2 = (C933470aI2) obj;
        return Intrinsics.areEqual(this.LIZ, c933470aI2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c933470aI2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c933470aI2.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C933520aI7 c933520aI7 = this.LIZIZ;
        return ((iHashCode + (c933520aI7 == null ? 0 : c933520aI7.hashCode())) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveTabResponseCache(response=");
        sb.append(this.LIZ);
        sb.append(", action=");
        sb.append(this.LIZIZ);
        sb.append(", dispatcher=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C933470aI2(LiveTabFeedChannelResponse response, C933520aI7 c933520aI7, C0M4N dispatcher) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.LIZ = response;
        this.LIZIZ = c933520aI7;
        this.LIZJ = dispatcher;
    }
}
