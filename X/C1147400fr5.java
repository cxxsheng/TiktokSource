package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fr5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1147400fr5 {
    public final String LIZ;
    public final String LIZIZ;
    public final Aweme LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1147400fr5)) {
            return false;
        }
        C1147400fr5 c1147400fr5 = (C1147400fr5) obj;
        return Intrinsics.areEqual(this.LIZ, c1147400fr5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1147400fr5.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1147400fr5.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Aweme aweme = this.LIZJ;
        return iHashCode2 + (aweme != null ? aweme.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareVideoEventData(enterFrom=");
        sb.append(this.LIZ);
        sb.append(", logPb=");
        sb.append(this.LIZIZ);
        sb.append(", aweme=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1147400fr5(Aweme aweme, String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = aweme;
    }
}
