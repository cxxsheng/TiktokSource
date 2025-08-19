package X;

import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oHz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1471600oHz {
    public final int LIZ;
    public final ShelfCardInfo LIZIZ;
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1471600oHz)) {
            return false;
        }
        C1471600oHz c1471600oHz = (C1471600oHz) obj;
        return this.LIZ == c1471600oHz.LIZ && Intrinsics.areEqual(this.LIZIZ, c1471600oHz.LIZIZ) && this.LIZJ == c1471600oHz.LIZJ;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        ShelfCardInfo shelfCardInfo = this.LIZIZ;
        return ((i + (shelfCardInfo == null ? 0 : shelfCardInfo.hashCode())) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditCardEvent(type=");
        sb.append(this.LIZ);
        sb.append(", shelfCardInfo=");
        sb.append(this.LIZIZ);
        sb.append(", position=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1471600oHz(int i, ShelfCardInfo shelfCardInfo, int i2) {
        this.LIZ = i;
        this.LIZIZ = shelfCardInfo;
        this.LIZJ = i2;
    }
}
