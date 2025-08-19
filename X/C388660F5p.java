package X;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F5p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C388660F5p {
    public final AnonymousClass0974<String> LIZ;
    public final AnonymousClass0974<Boolean> LIZIZ;
    public final Pair<C388670F5q, C388670F5q> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C388660F5p)) {
            return false;
        }
        C388660F5p c388660F5p = (C388660F5p) obj;
        return Intrinsics.areEqual(this.LIZ, c388660F5p.LIZ) && Intrinsics.areEqual(this.LIZIZ, c388660F5p.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c388660F5p.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Pair<C388670F5q, C388670F5q> pair = this.LIZJ;
        return iHashCode + (pair == null ? 0 : pair.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SubcategoryItemData(subStatusTitleState=");
        sb.append(this.LIZ);
        sb.append(", showChannelState=");
        sb.append(this.LIZIZ);
        sb.append(", channelDataPair=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C388660F5p(ParcelableSnapshotMutableState subStatusTitleState, ParcelableSnapshotMutableState showChannelState, Pair pair) {
        Intrinsics.checkNotNullParameter(subStatusTitleState, "subStatusTitleState");
        Intrinsics.checkNotNullParameter(showChannelState, "showChannelState");
        this.LIZ = subStatusTitleState;
        this.LIZIZ = showChannelState;
        this.LIZJ = pair;
    }
}
