package X;

import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oHy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1471590oHy {
    public final ShelfCardInfo LIZ;
    public final int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1471590oHy)) {
            return false;
        }
        C1471590oHy c1471590oHy = (C1471590oHy) obj;
        return Intrinsics.areEqual(this.LIZ, c1471590oHy.LIZ) && this.LIZIZ == c1471590oHy.LIZIZ;
    }

    public final int hashCode() {
        ShelfCardInfo shelfCardInfo = this.LIZ;
        return ((shelfCardInfo == null ? 0 : shelfCardInfo.hashCode()) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditSellingPointEvent(shelfCardInfo=");
        sb.append(this.LIZ);
        sb.append(", position=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1471590oHy(ShelfCardInfo shelfCardInfo, int i) {
        this.LIZ = shelfCardInfo;
        this.LIZIZ = i;
    }
}
