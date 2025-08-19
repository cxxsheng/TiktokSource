package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zxS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1920150zxS {

    @SerializedName("last_coin")
    public final Integer LIZ;

    @SerializedName("next_round_second")
    public final int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1920150zxS)) {
            return false;
        }
        C1920150zxS c1920150zxS = (C1920150zxS) obj;
        return Intrinsics.areEqual(this.LIZ, c1920150zxS.LIZ) && this.LIZIZ == c1920150zxS.LIZIZ;
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        return ((num == null ? 0 : num.hashCode()) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DrawExtra(lastSendReward=");
        sb.append(this.LIZ);
        sb.append(", nextRoundTime=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C1920150zxS() {
        this(null, 0);
    }

    public C1920150zxS(Integer num, int i) {
        this.LIZ = num;
        this.LIZIZ = i;
    }
}
