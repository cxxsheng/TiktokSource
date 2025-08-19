package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07uT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2054207uT {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("badge_style")
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2054207uT)) {
            return false;
        }
        C2054207uT c2054207uT = (C2054207uT) obj;
        return this.LIZ == c2054207uT.LIZ && Intrinsics.areEqual(this.LIZIZ, c2054207uT.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Integer num = this.LIZIZ;
        return i + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BadgeAdapterBackgroundConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", badgeStyle=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C2054207uT() {
        this(false, null);
    }

    public C2054207uT(boolean z, Integer num) {
        this.LIZ = z;
        this.LIZIZ = num;
    }
}
