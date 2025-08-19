package X;

import android.graphics.RectF;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SZB, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SZB {
    public final int LIZ;
    public final String LIZIZ;
    public final RectF LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0SZB)) {
            return false;
        }
        C0SZB c0szb = (C0SZB) obj;
        return this.LIZ == c0szb.LIZ && Intrinsics.areEqual(this.LIZIZ, c0szb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0szb.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31;
        RectF rectF = this.LIZJ;
        return iHashCode + (rectF == null ? 0 : rectF.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MatchItemInfo(index=");
        sb.append(this.LIZ);
        sb.append(", stickerUuid=");
        sb.append(this.LIZIZ);
        sb.append(", bbx=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0SZB(int i, String stickerUuid) {
        Intrinsics.checkNotNullParameter(stickerUuid, "stickerUuid");
        this.LIZ = i;
        this.LIZIZ = stickerUuid;
        this.LIZJ = null;
    }
}
