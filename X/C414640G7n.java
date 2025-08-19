package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G7n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C414640G7n {

    @SerializedName("item")
    public final Aweme LIZ;

    @SerializedName("unwatched")
    public boolean LIZIZ;

    public final void LIZJ() {
        this.LIZIZ = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C414640G7n)) {
            return false;
        }
        C414640G7n c414640G7n = (C414640G7n) obj;
        return Intrinsics.areEqual(this.LIZ, c414640G7n.LIZ) && this.LIZIZ == c414640G7n.LIZIZ;
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        return ((aweme == null ? 0 : aweme.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OftenWatchAwemeStruct(aweme=");
        sb.append(this.LIZ);
        sb.append(", unwatched=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Aweme LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public C414640G7n() {
        this(null, false);
    }

    public C414640G7n(Aweme aweme, boolean z) {
        this.LIZ = aweme;
        this.LIZIZ = z;
    }
}
