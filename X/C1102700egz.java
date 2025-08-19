package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0egz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1102700egz {

    @SerializedName("collect_friend_like")
    public final C1102690egy LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1102700egz) && Intrinsics.areEqual(this.LIZ, ((C1102700egz) obj).LIZ);
    }

    public final int hashCode() {
        C1102690egy c1102690egy = this.LIZ;
        if (c1102690egy == null) {
            return 0;
        }
        return c1102690egy.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CollectFriendLikeData(collectFriendLike=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1102690egy LIZ() {
        return this.LIZ;
    }

    public C1102700egz() {
        this(null);
    }

    public C1102700egz(C1102690egy c1102690egy) {
        this.LIZ = c1102690egy;
    }
}
