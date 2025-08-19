package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eyO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1113490eyO {
    public final C19244810Ap LIZ;
    public final Long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1113490eyO)) {
            return false;
        }
        C1113490eyO c1113490eyO = (C1113490eyO) obj;
        return Intrinsics.areEqual(this.LIZ, c1113490eyO.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1113490eyO.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Long l = this.LIZIZ;
        return iHashCode + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoHistory(card=");
        sb.append(this.LIZ);
        sb.append(", playTime=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1113490eyO(C19244810Ap card, Long l) {
        Intrinsics.checkNotNullParameter(card, "card");
        this.LIZ = card;
        this.LIZIZ = l;
    }
}
