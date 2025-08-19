package X;

import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0snG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1644750snG {
    public final long LIZ;
    public final IText LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1644750snG)) {
            return false;
        }
        C1644750snG c1644750snG = (C1644750snG) obj;
        return this.LIZ == c1644750snG.LIZ && Intrinsics.areEqual(this.LIZIZ, c1644750snG.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1644750snG.LIZJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int iHashCode = ((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SendGiftInfo(consumeDiamonds=");
        sb.append(this.LIZ);
        sb.append(", displayText=");
        sb.append(this.LIZIZ);
        sb.append(", logId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1644750snG(long j, IText displayText, String str) {
        Intrinsics.checkNotNullParameter(displayText, "displayText");
        this.LIZ = j;
        this.LIZIZ = displayText;
        this.LIZJ = str;
    }
}
