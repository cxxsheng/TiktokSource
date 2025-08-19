package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.087G, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C087G {

    @SerializedName("channelWithBizcode")
    public final C087I[] LIZ;

    @SerializedName("enableRequestVersion")
    public final Boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C087G)) {
            return false;
        }
        C087G c087g = (C087G) obj;
        return Intrinsics.areEqual(this.LIZ, c087g.LIZ) && Intrinsics.areEqual(this.LIZIZ, c087g.LIZIZ);
    }

    public final int hashCode() {
        C087I[] c087iArr = this.LIZ;
        int iHashCode = (c087iArr == null ? 0 : Arrays.hashCode(c087iArr)) * 31;
        Boolean bool = this.LIZIZ;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnableGeckoRequestVersionEntity(channelWithBizcode=");
        sb.append(Arrays.toString(this.LIZ));
        sb.append(", enableRequestVersion=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C087I[] LIZ() {
        return this.LIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZIZ;
    }

    public C087G() {
        this(null, null);
    }

    public C087G(C087I[] c087iArr, Boolean bool) {
        this.LIZ = c087iArr;
        this.LIZIZ = bool;
    }
}
