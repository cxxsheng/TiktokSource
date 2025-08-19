package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02zQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C810902zQ {

    @SerializedName("game_id")
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C810902zQ) && Intrinsics.areEqual(this.LIZ, ((C810902zQ) obj).LIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMGameInviteBody(gameId=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C810902zQ(String str) {
        this.LIZ = str;
    }
}
