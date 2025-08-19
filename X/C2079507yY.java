package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07yY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2079507yY {
    public final Aweme LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2079507yY)) {
            return false;
        }
        C2079507yY c2079507yY = (C2079507yY) obj;
        return Intrinsics.areEqual(this.LIZ, c2079507yY.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2079507yY.LIZIZ);
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        int iHashCode = (aweme == null ? 0 : aweme.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommonShareReportEvent(aweme=");
        sb.append(this.LIZ);
        sb.append(", channel=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2079507yY(Aweme aweme, String str) {
        this.LIZ = aweme;
        this.LIZIZ = str;
    }
}
