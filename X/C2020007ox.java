package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07ox, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2020007ox {
    public final Aweme LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2020007ox)) {
            return false;
        }
        C2020007ox c2020007ox = (C2020007ox) obj;
        return Intrinsics.areEqual(this.LIZ, c2020007ox.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2020007ox.LIZIZ);
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        int iHashCode = (aweme == null ? 0 : aweme.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SetCurrentImagePositionEvent(aweme=");
        sb.append(this.LIZ);
        sb.append(", targetUri=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2020007ox() {
        this(null, null);
    }

    public C2020007ox(Aweme aweme, String str) {
        this.LIZ = aweme;
        this.LIZIZ = str;
    }
}
