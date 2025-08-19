package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05t1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1535605t1 {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("duration")
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1535605t1)) {
            return false;
        }
        C1535605t1 c1535605t1 = (C1535605t1) obj;
        return this.LIZ == c1535605t1.LIZ && Intrinsics.areEqual(this.LIZIZ, c1535605t1.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Integer num = this.LIZIZ;
        return i + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GamePromoteReservationConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", duration=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public C1535605t1() {
        this(1, null);
    }

    public C1535605t1(int i, Integer num) {
        this.LIZ = i;
        this.LIZIZ = num;
    }
}
