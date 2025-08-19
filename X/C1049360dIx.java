package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dIx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1049360dIx {
    public final Aweme LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1049360dIx)) {
            return false;
        }
        C1049360dIx c1049360dIx = (C1049360dIx) obj;
        return Intrinsics.areEqual(this.LIZ, c1049360dIx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1049360dIx.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1049360dIx.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentPreloadParams(aweme=");
        sb.append(this.LIZ);
        sb.append(", insertCids=");
        sb.append(this.LIZIZ);
        sb.append(", eventType=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1049360dIx(Aweme aweme, String str, String eventType) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.LIZ = aweme;
        this.LIZIZ = str;
        this.LIZJ = eventType;
    }
}
