package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ube, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C779790Ube {

    @SerializedName("gecko_retry_times")
    public final int LIZ;

    @SerializedName("disable_fixed_height")
    public final Boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C779790Ube)) {
            return false;
        }
        C779790Ube c779790Ube = (C779790Ube) obj;
        return this.LIZ == c779790Ube.LIZ && Intrinsics.areEqual(this.LIZIZ, c779790Ube.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Boolean bool = this.LIZIZ;
        return i + (bool == null ? 0 : bool.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DCardLynxSettings(geckoRetryTimes=");
        sb.append(this.LIZ);
        sb.append(", disableFixedHeight=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C779790Ube() {
        this(0, Boolean.FALSE);
    }

    public C779790Ube(int i, Boolean bool) {
        this.LIZ = i;
        this.LIZIZ = bool;
    }
}
