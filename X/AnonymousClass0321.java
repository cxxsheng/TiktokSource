package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0321, reason: invalid class name */
/* loaded from: classes12.dex */
public final class AnonymousClass0321 {

    @SerializedName("pop_card_cache_wait_time")
    public long LIZ;

    @SerializedName("pop_card_cache_hit_action")
    public C0OUW LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass0321)) {
            return false;
        }
        AnonymousClass0321 anonymousClass0321 = (AnonymousClass0321) obj;
        return this.LIZ == anonymousClass0321.LIZ && Intrinsics.areEqual(this.LIZIZ, anonymousClass0321.LIZIZ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        C0OUW c0ouw = this.LIZIZ;
        return i + (c0ouw == null ? 0 : c0ouw.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PopCardAutoScheduleConfig(popcardCacheWaitTime=");
        sb.append(this.LIZ);
        sb.append(", popcardCacheHitAction=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0OUW LIZ() {
        return this.LIZIZ;
    }

    public final long LIZIZ() {
        return this.LIZ;
    }

    public AnonymousClass0321() {
        this(0L, null);
    }

    public AnonymousClass0321(long j, C0OUW c0ouw) {
        this.LIZ = j;
        this.LIZIZ = c0ouw;
    }
}
