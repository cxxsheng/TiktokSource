package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UcG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C780170UcG {
    public final Aweme LIZ;
    public final String LIZIZ;
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C780170UcG)) {
            return false;
        }
        C780170UcG c780170UcG = (C780170UcG) obj;
        return Intrinsics.areEqual(this.LIZ, c780170UcG.LIZ) && Intrinsics.areEqual(this.LIZIZ, c780170UcG.LIZIZ) && this.LIZJ == c780170UcG.LIZJ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedDiggTriggerParam(aweme=");
        sb.append(this.LIZ);
        sb.append(", eventType=");
        sb.append(this.LIZIZ);
        sb.append(", diggType=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C780170UcG(String str, Aweme aweme, int i) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ = aweme;
        this.LIZIZ = str;
        this.LIZJ = i;
    }
}
