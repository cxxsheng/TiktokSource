package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.miniluna.idl.media.FeedRelatedItem;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zvb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919000zvb {
    public final boolean LIZ;
    public final List<FeedRelatedItem> LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1919000zvb)) {
            return false;
        }
        C1919000zvb c1919000zvb = (C1919000zvb) obj;
        return this.LIZ == c1919000zvb.LIZ && Intrinsics.areEqual(this.LIZIZ, c1919000zvb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1919000zvb.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = (((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecContext(needReportFeed=");
        sb.append(this.LIZ);
        sb.append(", feedRelatedItems=");
        sb.append(this.LIZIZ);
        sb.append(", feedRequestId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1919000zvb(List feedRelatedItems, String str) {
        Intrinsics.checkNotNullParameter(feedRelatedItems, "feedRelatedItems");
        this.LIZ = true;
        this.LIZIZ = feedRelatedItems;
        this.LIZJ = str;
    }
}
