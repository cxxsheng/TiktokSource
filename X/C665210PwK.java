package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PwK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C665210PwK {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C665210PwK)) {
            return false;
        }
        C665210PwK c665210PwK = (C665210PwK) obj;
        return Intrinsics.areEqual(this.LIZ, c665210PwK.LIZ) && Intrinsics.areEqual(this.LIZIZ, c665210PwK.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c665210PwK.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{uid:");
        sb.append(this.LIZJ);
        sb.append(", webpUrl:{");
        sb.append(this.LIZIZ);
        sb.append("}}");
        return StringBuilderCache.release(sb);
    }

    public C665210PwK(String itemId, String webpUrl, String str) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(webpUrl, "webpUrl");
        this.LIZ = itemId;
        this.LIZIZ = webpUrl;
        this.LIZJ = str;
    }
}
