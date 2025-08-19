package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07yW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2079307yW {
    public final String LIZ;
    public final Boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2079307yW)) {
            return false;
        }
        C2079307yW c2079307yW = (C2079307yW) obj;
        return Intrinsics.areEqual(this.LIZ, c2079307yW.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2079307yW.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Boolean bool = this.LIZIZ;
        return iHashCode + (bool == null ? 0 : bool.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicCardListenLaterFeedBottomButtonUpdateEvent(awemeId=");
        sb.append(this.LIZ);
        sb.append(", hideBtn=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2079307yW(String awemeId, Boolean bool) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        this.LIZ = awemeId;
        this.LIZIZ = bool;
    }
}
