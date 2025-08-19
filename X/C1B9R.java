package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B9R, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B9R implements InterfaceC534800KrT {
    public final Aweme LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1B9R)) {
            return false;
        }
        C1B9R c1b9r = (C1B9R) obj;
        return Intrinsics.areEqual(this.LIZ, c1b9r.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1b9r.LIZIZ);
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        return ((aweme == null ? 0 : aweme.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoverCompleteEvent(aweme=");
        sb.append(this.LIZ);
        sb.append(", cardType=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1B9R(Aweme aweme, String cardType) {
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        this.LIZ = aweme;
        this.LIZIZ = cardType;
    }
}
