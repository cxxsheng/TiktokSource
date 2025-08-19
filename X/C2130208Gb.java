package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Gb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2130208Gb {
    public final boolean LIZ;
    public final Aweme LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2130208Gb)) {
            return false;
        }
        C2130208Gb c2130208Gb = (C2130208Gb) obj;
        return this.LIZ == c2130208Gb.LIZ && Intrinsics.areEqual(this.LIZIZ, c2130208Gb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2130208Gb.LIZJ);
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
        sb.append("AwemeDataState(loadSuccess=");
        sb.append(this.LIZ);
        sb.append(", aweme=");
        sb.append(this.LIZIZ);
        sb.append(", errorMsg=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2130208Gb(boolean z, Aweme aweme, String str) {
        this.LIZ = z;
        this.LIZIZ = aweme;
        this.LIZJ = str;
    }
}
