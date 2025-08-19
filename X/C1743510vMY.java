package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vMY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1743510vMY {
    public final Integer LIZ;
    public final String LIZIZ;
    public final Emoji LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1743510vMY)) {
            return false;
        }
        C1743510vMY c1743510vMY = (C1743510vMY) obj;
        return Intrinsics.areEqual(this.LIZ, c1743510vMY.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1743510vMY.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1743510vMY.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (((num == null ? 0 : num.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        Emoji emoji = this.LIZJ;
        return iHashCode + (emoji != null ? emoji.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CollectEmojiResult(isNew=");
        sb.append(this.LIZ);
        sb.append(", status=");
        sb.append(this.LIZIZ);
        sb.append(", emoji=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1743510vMY(Integer num, String status, Emoji emoji) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.LIZ = num;
        this.LIZIZ = status;
        this.LIZJ = emoji;
    }
}
