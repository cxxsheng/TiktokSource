package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cat, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1022040cat {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("delay_duration")
    public final Long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1022040cat)) {
            return false;
        }
        C1022040cat c1022040cat = (C1022040cat) obj;
        return this.LIZ == c1022040cat.LIZ && Intrinsics.areEqual(this.LIZIZ, c1022040cat.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Long l = this.LIZIZ;
        return i + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MsgReachDelayShowBubbleConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", delayDuration=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C1022040cat() {
        this(false, null);
    }

    public C1022040cat(boolean z, Long l) {
        this.LIZ = z;
        this.LIZIZ = l;
    }
}
