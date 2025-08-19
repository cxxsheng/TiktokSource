package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0atF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C956540atF {

    @SerializedName("game_id")
    public final long LIZ;

    @SerializedName("game_name")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C956540atF)) {
            return false;
        }
        C956540atF c956540atF = (C956540atF) obj;
        return this.LIZ == c956540atF.LIZ && Intrinsics.areEqual(this.LIZIZ, c956540atF.LIZIZ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InteractGameExtra(game_id=");
        sb.append(this.LIZ);
        sb.append(", game_name=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C956540atF(long j, String str) {
        this.LIZ = j;
        this.LIZIZ = str;
    }
}
