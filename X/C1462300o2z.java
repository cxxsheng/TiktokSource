package X;

import com.bytedance.android.live.broadcastgame.api.model.InteractEntranceCell;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o2z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1462300o2z {
    public final boolean LIZ;
    public final InteractEntranceCell LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1462300o2z)) {
            return false;
        }
        C1462300o2z c1462300o2z = (C1462300o2z) obj;
        return this.LIZ == c1462300o2z.LIZ && Intrinsics.areEqual(this.LIZIZ, c1462300o2z.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        InteractEntranceCell interactEntranceCell = this.LIZIZ;
        return i + (interactEntranceCell == null ? 0 : interactEntranceCell.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenFeatureInjectGroupIconDataEvent(isAdd=");
        sb.append(this.LIZ);
        sb.append(", interactEntranceCell=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1462300o2z(boolean z, InteractEntranceCell interactEntranceCell) {
        this.LIZ = z;
        this.LIZIZ = interactEntranceCell;
    }
}
