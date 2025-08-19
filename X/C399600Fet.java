package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fet, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C399600Fet {

    @SerializedName("aweme")
    public final Aweme LIZ;

    @SerializedName("create_time")
    public final long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C399600Fet)) {
            return false;
        }
        C399600Fet c399600Fet = (C399600Fet) obj;
        return Intrinsics.areEqual(this.LIZ, c399600Fet.LIZ) && this.LIZIZ == c399600Fet.LIZIZ;
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        int iHashCode = aweme == null ? 0 : aweme.hashCode();
        long j = this.LIZIZ;
        return (iHashCode * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DiggAggregateData(aweme=");
        sb.append(this.LIZ);
        sb.append(", createTime=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Aweme LIZ() {
        return this.LIZ;
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public C399600Fet(Aweme aweme, long j) {
        this.LIZ = aweme;
        this.LIZIZ = j;
    }
}
