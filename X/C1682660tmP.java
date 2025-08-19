package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tmP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1682660tmP {
    public final boolean LIZ;
    public final Aweme LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1682660tmP)) {
            return false;
        }
        C1682660tmP c1682660tmP = (C1682660tmP) obj;
        return this.LIZ == c1682660tmP.LIZ && Intrinsics.areEqual(this.LIZIZ, c1682660tmP.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1682660tmP.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Aweme aweme = this.LIZIZ;
        int iHashCode = (i + (aweme == null ? 0 : aweme.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FloatPlayingInfo(isPlaying=");
        sb.append(this.LIZ);
        sb.append(", aweme=");
        sb.append(this.LIZIZ);
        sb.append(", reason=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1682660tmP(boolean z, Aweme aweme, String str) {
        this.LIZ = z;
        this.LIZIZ = aweme;
        this.LIZJ = str;
    }
}
