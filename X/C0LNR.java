package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LNR, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LNR {
    public final Aweme LIZ;
    public final C0LNJ LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0LNR)) {
            return false;
        }
        C0LNR c0lnr = (C0LNR) obj;
        return Intrinsics.areEqual(this.LIZ, c0lnr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0lnr.LIZIZ);
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        return ((aweme == null ? 0 : aweme.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreviewRecoRoomForEndLiveEvent(aweme=");
        sb.append(this.LIZ);
        sb.append(", fallbackEvent=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0LNR(Aweme aweme, C0LNJ fallbackEvent) {
        Intrinsics.checkNotNullParameter(fallbackEvent, "fallbackEvent");
        this.LIZ = aweme;
        this.LIZIZ = fallbackEvent;
    }
}
