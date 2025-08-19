package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05t0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1535505t0 {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("duration")
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1535505t0)) {
            return false;
        }
        C1535505t0 c1535505t0 = (C1535505t0) obj;
        return this.LIZ == c1535505t0.LIZ && Intrinsics.areEqual(this.LIZIZ, c1535505t0.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Integer num = this.LIZIZ;
        return i + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GamePromotePropConfig(propIntroduceCardEnable=");
        sb.append(this.LIZ);
        sb.append(", duration=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public C1535505t0() {
        this(0, null);
    }

    public C1535505t0(int i, Integer num) {
        this.LIZ = i;
        this.LIZIZ = num;
    }
}
