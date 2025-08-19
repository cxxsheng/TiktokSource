package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tJi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1664870tJi {
    public final boolean LIZ;
    public final Aweme LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1664870tJi)) {
            return false;
        }
        C1664870tJi c1664870tJi = (C1664870tJi) obj;
        return this.LIZ == c1664870tJi.LIZ && Intrinsics.areEqual(this.LIZIZ, c1664870tJi.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1664870tJi.LIZJ);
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
        sb.append("PhotoColorParams(adapterBgColorByBitmap=");
        sb.append(this.LIZ);
        sb.append(", aweme=");
        sb.append(this.LIZIZ);
        sb.append(", eventType=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1664870tJi(boolean z, Aweme aweme, String str) {
        this.LIZ = z;
        this.LIZIZ = aweme;
        this.LIZJ = str;
    }
}
