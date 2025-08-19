package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.memories.MemoriesEntranceType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GFZ, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GFZ implements InterfaceC1389380m9N {
    public final MemoriesEntranceType LIZ;
    public final String LIZIZ;
    public final Aweme LIZJ;
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0GFZ)) {
            return false;
        }
        C0GFZ c0gfz = (C0GFZ) obj;
        return this.LIZ == c0gfz.LIZ && Intrinsics.areEqual(this.LIZIZ, c0gfz.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0gfz.LIZJ) && this.LIZLLL == c0gfz.LIZLLL;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Aweme aweme = this.LIZJ;
        return ((iHashCode + (aweme == null ? 0 : aweme.hashCode())) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecentDeleteEntranceData(type=");
        sb.append(this.LIZ);
        sb.append(", cover=");
        sb.append(this.LIZIZ);
        sb.append(", aweme=");
        sb.append(this.LIZJ);
        sb.append(", totalCount=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC1389380m9N
    public final MemoriesEntranceType getType() {
        return this.LIZ;
    }

    public /* synthetic */ C0GFZ(MemoriesEntranceType memoriesEntranceType) {
        this(memoriesEntranceType, "", null, 0);
    }

    public C0GFZ(MemoriesEntranceType type, String cover, Aweme aweme, int i) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(cover, "cover");
        this.LIZ = type;
        this.LIZIZ = cover;
        this.LIZJ = aweme;
        this.LIZLLL = i;
    }
}
