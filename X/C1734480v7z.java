package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.emoji.event.PanelHeightMode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v7z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1734480v7z {
    public final PanelHeightMode LIZ;
    public final Integer LIZIZ;
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1734480v7z)) {
            return false;
        }
        C1734480v7z c1734480v7z = (C1734480v7z) obj;
        return this.LIZ == c1734480v7z.LIZ && Intrinsics.areEqual(this.LIZIZ, c1734480v7z.LIZIZ) && this.LIZJ == c1734480v7z.LIZJ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Integer num = this.LIZIZ;
        return ((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EmojiPanelHeightChangeEvent(targetMode=");
        sb.append(this.LIZ);
        sb.append(", targetHeight=");
        sb.append(this.LIZIZ);
        sb.append(", needAnimation=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1734480v7z(PanelHeightMode targetMode, Integer num, boolean z) {
        Intrinsics.checkNotNullParameter(targetMode, "targetMode");
        this.LIZ = targetMode;
        this.LIZIZ = num;
        this.LIZJ = z;
    }
}
