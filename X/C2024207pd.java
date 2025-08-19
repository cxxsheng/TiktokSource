package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07pd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2024207pd {
    public final Aweme LIZ;
    public final int LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2024207pd)) {
            return false;
        }
        C2024207pd c2024207pd = (C2024207pd) obj;
        return Intrinsics.areEqual(this.LIZ, c2024207pd.LIZ) && this.LIZIZ == c2024207pd.LIZIZ && Intrinsics.areEqual(this.LIZJ, c2024207pd.LIZJ);
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        return ((((aweme == null ? 0 : aweme.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayletCenterChangeCinemaEvent(aweme=");
        sb.append(this.LIZ);
        sb.append(", hashCode=");
        sb.append(this.LIZIZ);
        sb.append(", eventType=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2024207pd(String eventType, Aweme aweme, int i) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.LIZ = aweme;
        this.LIZIZ = i;
        this.LIZJ = eventType;
    }
}
