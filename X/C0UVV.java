package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UVV, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UVV {
    public final Aweme LIZ;
    public final Integer LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UVV)) {
            return false;
        }
        C0UVV c0uvv = (C0UVV) obj;
        return Intrinsics.areEqual(this.LIZ, c0uvv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0uvv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0uvv.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RequestInsertAdParam(aweme=");
        sb.append(this.LIZ);
        sb.append(", blockType=");
        sb.append(this.LIZIZ);
        sb.append(", extraParams=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0UVV(Aweme aweme, Integer num, String str) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ = aweme;
        this.LIZIZ = num;
        this.LIZJ = str;
    }
}
