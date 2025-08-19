package X;

import com.bytedance.android.livesdk.message.model.IAnchorGuideInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PvL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C664600PvL {
    public final int LIZ;
    public final IAnchorGuideInfo LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C664600PvL)) {
            return false;
        }
        C664600PvL c664600PvL = (C664600PvL) obj;
        return this.LIZ == c664600PvL.LIZ && Intrinsics.areEqual(this.LIZIZ, c664600PvL.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        IAnchorGuideInfo iAnchorGuideInfo = this.LIZIZ;
        return i + (iAnchorGuideInfo == null ? 0 : iAnchorGuideInfo.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("audienceLimit = ");
        sb.append(this.LIZ);
        sb.append(", anchorInfo = ");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public C664600PvL(int i, IAnchorGuideInfo iAnchorGuideInfo) {
        this.LIZ = i;
        this.LIZIZ = iAnchorGuideInfo;
    }
}
