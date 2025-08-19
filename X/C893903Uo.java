package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Uo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C893903Uo {
    public final String LIZ;
    public final Aweme LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C893903Uo)) {
            return false;
        }
        C893903Uo c893903Uo = (C893903Uo) obj;
        return Intrinsics.areEqual(this.LIZ, c893903Uo.LIZ) && Intrinsics.areEqual(this.LIZIZ, c893903Uo.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Aweme aweme = this.LIZIZ;
        return iHashCode + (aweme != null ? aweme.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Params(sourceId=");
        sb.append(this.LIZ);
        sb.append(", aweme=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C893903Uo(String str, Aweme aweme) {
        this.LIZ = str;
        this.LIZIZ = aweme;
    }
}
