package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Ia, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20792916Ia {
    public final Aweme LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20792916Ia)) {
            return false;
        }
        C20792916Ia c20792916Ia = (C20792916Ia) obj;
        return Intrinsics.areEqual(this.LIZ, c20792916Ia.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20792916Ia.LIZIZ) && this.LIZJ == c20792916Ia.LIZJ;
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        return ((((aweme == null ? 0 : aweme.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LvHighlightParam(aweme=");
        sb.append(this.LIZ);
        sb.append(", eventType=");
        sb.append(this.LIZIZ);
        sb.append(", isLandscape=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20792916Ia(Aweme aweme, String eventType, boolean z) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.LIZ = aweme;
        this.LIZIZ = eventType;
        this.LIZJ = z;
    }
}
