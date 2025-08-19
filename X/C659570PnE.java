package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PnE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C659570PnE {
    public final String LIZ;
    public final String LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("History(sourceID=");
        sb.append(this.LIZ);
        sb.append(", coverUrl=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof C659570PnE) && Intrinsics.areEqual(((C659570PnE) obj).LIZ, this.LIZ)) {
            return true;
        }
        return false;
    }

    public C659570PnE(String sourceID, String coverUrl) {
        Intrinsics.checkNotNullParameter(sourceID, "sourceID");
        Intrinsics.checkNotNullParameter(coverUrl, "coverUrl");
        this.LIZ = sourceID;
        this.LIZIZ = coverUrl;
    }
}
